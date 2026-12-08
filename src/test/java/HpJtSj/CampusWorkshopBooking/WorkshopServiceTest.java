package HpJtSj.CampusWorkshopBooking;

import HpJtSj.CampusWorkshopBooking.booking.BookingRepository;
import HpJtSj.CampusWorkshopBooking.workshop.Workshop;
import HpJtSj.CampusWorkshopBooking.workshop.WorkshopForm;
import HpJtSj.CampusWorkshopBooking.workshop.WorkshopRepository;
import HpJtSj.CampusWorkshopBooking.workshop.WorkshopService;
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
class WorkshopServiceTest {

    @Mock
    private WorkshopRepository workshopRepository;

    @Mock
    private BookingRepository bookingRepository;

    @InjectMocks
    private WorkshopService workshopService;

    private Workshop workshop;

    @BeforeEach
    void setUp() {
        workshop = new Workshop(1L, "Interview Prep", "Career", "James Wilson", 60, 10, LocalDateTime.now().plusDays(10));
    }

    @Test
    @DisplayName("C11: Admin creation refuses past start time")
    void createWorkshop_pastStartTime_refuses() {
        WorkshopForm form = new WorkshopForm();
        form.setTitle("Old Workshop");
        form.setCategory("Career");
        form.setPresenter("Speaker");
        form.setDurationMinutes(60);
        form.setCapacity(20);
        form.setStartTime(LocalDateTime.now().minusHours(2));

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () ->
                workshopService.createWorkshop(form));
        assertEquals("A new workshop must start in the future.", ex.getMessage());
        verify(workshopRepository, never()).save(any());
    }

    @Test
    @DisplayName("C10: Admin cannot reduce capacity below existing booking count")
    void updateWorkshop_capacityBelowBookings_refuses() {
        when(workshopRepository.findById(1L)).thenReturn(Optional.of(workshop));
        when(bookingRepository.countByWorkshopId(1L)).thenReturn(5);

        WorkshopForm form = new WorkshopForm(workshop);
        form.setCapacity(3); // Less than 5 bookings

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () ->
                workshopService.updateWorkshop(1L, form));
        assertTrue(ex.getMessage().contains("Capacity cannot be lower than the 5 seats already booked."));
    }

    @Test
    @DisplayName("C13: Admin deletion refuses when workshop has bookings")
    void deleteWorkshop_hasBookings_refuses() {
        when(workshopRepository.findById(1L)).thenReturn(Optional.of(workshop));
        when(bookingRepository.countByWorkshopId(1L)).thenReturn(2);

        IllegalStateException ex = assertThrows(IllegalStateException.class, () ->
                workshopService.deleteWorkshop(1L));
        assertEquals("Workshop has bookings and cannot be deleted.", ex.getMessage());
        verify(workshopRepository, never()).deleteById(any());
    }

    @Test
    @DisplayName("C13: Admin deletion succeeds when workshop has zero bookings")
    void deleteWorkshop_zeroBookings_succeeds() {
        when(workshopRepository.findById(1L)).thenReturn(Optional.of(workshop));
        when(bookingRepository.countByWorkshopId(1L)).thenReturn(0);

        assertDoesNotThrow(() -> workshopService.deleteWorkshop(1L));
        verify(workshopRepository, times(1)).deleteById(1L);
    }
}
