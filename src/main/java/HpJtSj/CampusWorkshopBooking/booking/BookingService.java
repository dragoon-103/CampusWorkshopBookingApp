package HpJtSj.CampusWorkshopBooking.booking;

import HpJtSj.CampusWorkshopBooking.error.BookingException;
import HpJtSj.CampusWorkshopBooking.error.WorkshopNotFoundException;
import HpJtSj.CampusWorkshopBooking.user.AppUser;
import HpJtSj.CampusWorkshopBooking.user.AppUserRepository;
import HpJtSj.CampusWorkshopBooking.workshop.Workshop;
import HpJtSj.CampusWorkshopBooking.workshop.WorkshopRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class BookingService {

    private final BookingRepository bookingRepository;
    private final WorkshopRepository workshopRepository;
    private final AppUserRepository userRepository;

    public BookingService(BookingRepository bookingRepository,
                          WorkshopRepository workshopRepository,
                          AppUserRepository userRepository) {
        this.bookingRepository = bookingRepository;
        this.workshopRepository = workshopRepository;
        this.userRepository = userRepository;
    }

    public List<BookingDto> getStudentBookings(Long studentId) {
        return bookingRepository.findByStudentIdOrderByWorkshopStartTimeAsc(studentId)
                .stream()
                .map(BookingDto::from)
                .toList();
    }

    public List<RegistrationDto> getWorkshopRegistrations(Long workshopId) {
        return bookingRepository.findByWorkshopIdOrderByBookedAtAsc(workshopId)
                .stream()
                .map(RegistrationDto::from)
                .toList();
    }

    public int getBookingCount(Long workshopId) {
        return bookingRepository.countByWorkshopId(workshopId);
    }

    @Transactional
    public Booking bookWorkshop(Long workshopId, Long studentId) {
        
        Workshop workshop = workshopRepository.findById(workshopId)
                .orElseThrow(() -> new WorkshopNotFoundException("The workshop you requested does not exist."));

       
        if (!workshop.getStartTime().isAfter(LocalDateTime.now())) {
            throw new BookingException("Registration is closed. This workshop has already started.");
        }

       
        if (bookingRepository.existsByStudentIdAndWorkshopId(studentId, workshopId)) {
            throw new BookingException("You have already booked this workshop.");
        }

        
        int currentBookings = bookingRepository.countByWorkshopId(workshopId);
        if (currentBookings >= workshop.getCapacity()) {
            throw new BookingException("This workshop is full.");
        }

        
        AppUser student = userRepository.findById(studentId)
                .orElseThrow(() -> new IllegalArgumentException("Student account not found with id: " + studentId));

        Booking booking = new Booking(student, workshop, LocalDateTime.now());
        return bookingRepository.save(booking);
    }

    @Transactional
    public void cancelBooking(Long bookingId, Long studentId) {
       
        Booking booking = bookingRepository.findByIdAndStudentId(bookingId, studentId)
                .orElseThrow(() -> new BookingException("Booking not found or does not belong to you."));

        
        if (!booking.getWorkshop().getStartTime().isAfter(LocalDateTime.now())) {
            throw new BookingException("Cannot cancel booking. This workshop has already started.");
        }

        
        bookingRepository.delete(booking);
    }

    @Transactional
    public void removeBookingByAdmin(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new IllegalArgumentException("Booking not found with id: " + bookingId));
        bookingRepository.delete(booking);
    }
}
