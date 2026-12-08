package HpJtSj.CampusWorkshopBooking;

import HpJtSj.CampusWorkshopBooking.booking.Booking;
import HpJtSj.CampusWorkshopBooking.booking.BookingRepository;
import HpJtSj.CampusWorkshopBooking.booking.BookingService;
import HpJtSj.CampusWorkshopBooking.error.BookingException;
import HpJtSj.CampusWorkshopBooking.error.WorkshopNotFoundException;
import HpJtSj.CampusWorkshopBooking.user.AppUser;
import HpJtSj.CampusWorkshopBooking.user.AppUserRepository;
import HpJtSj.CampusWorkshopBooking.user.Role;
import HpJtSj.CampusWorkshopBooking.workshop.Workshop;
import HpJtSj.CampusWorkshopBooking.workshop.WorkshopRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BookingServiceTest {

    @Mock
    private BookingRepository bookingRepository;

    @Mock
    private WorkshopRepository workshopRepository;

    @Mock
    private AppUserRepository userRepository;

    @InjectMocks
    private BookingService bookingService;

    private AppUser student;
    private Workshop upcomingWorkshop;
    private Workshop pastWorkshop;

    @BeforeEach
    void setUp() {
        student = new AppUser(2L, "Emma Clarke", "emma.clarke@college.ca", "hash", Role.STUDENT);
        upcomingWorkshop = new Workshop(10L, "Java Advanced", "Programming", "Ruchita Shah", 90, 5, LocalDateTime.now().plusDays(5));
        pastWorkshop = new Workshop(11L, "Past Seminar", "Career", "John Doe", 60, 10, LocalDateTime.now().minusDays(2));
    }

    @Test
    @DisplayName("C7: Booking refuses if workshop does not exist (404 rule)")
    void bookWorkshop_notFound_throwsException() {
        when(workshopRepository.findById(999L)).thenReturn(Optional.empty());

        assertThrows(WorkshopNotFoundException.class, () ->
                bookingService.bookWorkshop(999L, student.getId()));
        verify(bookingRepository, never()).save(any());
    }

    @Test
    @DisplayName("C7 / C16: Booking refuses if workshop has already started")
    void bookWorkshop_alreadyStarted_refuses() {
        when(workshopRepository.findById(pastWorkshop.getId())).thenReturn(Optional.of(pastWorkshop));

        BookingException ex = assertThrows(BookingException.class, () ->
                bookingService.bookWorkshop(pastWorkshop.getId(), student.getId()));
        assertEquals("Registration is closed. This workshop has already started.", ex.getMessage());
        verify(bookingRepository, never()).save(any());
    }

    @Test
    @DisplayName("C7: Booking refuses if student already booked the workshop")
    void bookWorkshop_duplicateBooking_refuses() {
        when(workshopRepository.findById(upcomingWorkshop.getId())).thenReturn(Optional.of(upcomingWorkshop));
        when(bookingRepository.existsByStudentIdAndWorkshopId(student.getId(), upcomingWorkshop.getId())).thenReturn(true);

        BookingException ex = assertThrows(BookingException.class, () ->
                bookingService.bookWorkshop(upcomingWorkshop.getId(), student.getId()));
        assertEquals("You have already booked this workshop.", ex.getMessage());
        verify(bookingRepository, never()).save(any());
    }

    @Test
    @DisplayName("C7: Booking refuses if workshop is full")
    void bookWorkshop_workshopFull_refuses() {
        upcomingWorkshop.setCapacity(2);
        when(workshopRepository.findById(upcomingWorkshop.getId())).thenReturn(Optional.of(upcomingWorkshop));
        when(bookingRepository.existsByStudentIdAndWorkshopId(student.getId(), upcomingWorkshop.getId())).thenReturn(false);
        when(bookingRepository.countByWorkshopId(upcomingWorkshop.getId())).thenReturn(2);

        BookingException ex = assertThrows(BookingException.class, () ->
                bookingService.bookWorkshop(upcomingWorkshop.getId(), student.getId()));
        assertEquals("This workshop is full.", ex.getMessage());
        verify(bookingRepository, never()).save(any());
    }

    @Test
    @DisplayName("C7: Successful booking when all checks pass")
    void bookWorkshop_success() {
        when(workshopRepository.findById(upcomingWorkshop.getId())).thenReturn(Optional.of(upcomingWorkshop));
        when(bookingRepository.existsByStudentIdAndWorkshopId(student.getId(), upcomingWorkshop.getId())).thenReturn(false);
        when(bookingRepository.countByWorkshopId(upcomingWorkshop.getId())).thenReturn(1);
        when(userRepository.findById(student.getId())).thenReturn(Optional.of(student));
        when(bookingRepository.save(any(Booking.class))).thenAnswer(i -> i.getArgument(0));

        Booking saved = bookingService.bookWorkshop(upcomingWorkshop.getId(), student.getId());
        assertNotNull(saved);
        assertEquals(student, saved.getStudent());
        assertEquals(upcomingWorkshop, saved.getWorkshop());
        verify(bookingRepository, times(1)).save(any(Booking.class));
    }

    @Test
    @DisplayName("C15: Student cannot cancel another student's booking")
    void cancelBooking_notOwned_refuses() {
        when(bookingRepository.findByIdAndStudentId(1L, student.getId())).thenReturn(Optional.empty());

        BookingException ex = assertThrows(BookingException.class, () ->
                bookingService.cancelBooking(1L, student.getId()));
        assertEquals("Booking not found or does not belong to you.", ex.getMessage());
        verify(bookingRepository, never()).delete(any());
    }

    @Test
    @DisplayName("C16: Booking owner cannot cancel at or after workshop start time")
    void cancelBooking_pastWorkshop_refuses() {
        Booking booking = new Booking(1L, student, pastWorkshop, LocalDateTime.now().minusDays(5));
        when(bookingRepository.findByIdAndStudentId(1L, student.getId())).thenReturn(Optional.of(booking));

        BookingException ex = assertThrows(BookingException.class, () ->
                bookingService.cancelBooking(1L, student.getId()));
        assertEquals("Cannot cancel booking. This workshop has already started.", ex.getMessage());
        verify(bookingRepository, never()).delete(any());
    }

    @Test
    @DisplayName("C8: Successful cancellation deletes booking and restores seat")
    void cancelBooking_success() {
        Booking booking = new Booking(1L, student, upcomingWorkshop, LocalDateTime.now().minusDays(1));
        when(bookingRepository.findByIdAndStudentId(1L, student.getId())).thenReturn(Optional.of(booking));

        assertDoesNotThrow(() -> bookingService.cancelBooking(1L, student.getId()));
        verify(bookingRepository, times(1)).delete(booking);
    }
}
