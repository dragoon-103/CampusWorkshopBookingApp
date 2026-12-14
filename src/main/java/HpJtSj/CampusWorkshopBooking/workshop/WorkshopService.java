package HpJtSj.CampusWorkshopBooking.workshop;

import HpJtSj.CampusWorkshopBooking.booking.BookingRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

//class includes all methods for altering workshop objects
@Service
@Transactional(readOnly = true)
public class WorkshopService {

    //create instances of workshop repository
    private final WorkshopRepository workshopRepository;
    private final BookingRepository bookingRepository;

    public WorkshopService(WorkshopRepository workshopRepository, BookingRepository bookingRepository) {
        this.workshopRepository = workshopRepository;
        this.bookingRepository = bookingRepository;
    }

   //get all workshops that are upcoming and booked by the user
    public List<WorkshopViewDto> getUpcomingWorkshops(Long studentId) {
        LocalDateTime now = LocalDateTime.now();
        List<Workshop> upcoming = workshopRepository.findByStartTimeAfterOrderByStartTimeAsc(now);
        return upcoming.stream().map(w -> {
            int bookings = bookingRepository.countByWorkshopId(w.getId());
            boolean isBooked = studentId != null && bookingRepository.existsByStudentIdAndWorkshopId(studentId, w.getId());
            return WorkshopViewDto.of(w, bookings, isBooked);
        }).toList();
    }

    //
    public List<WorkshopViewDto> getFilteredUpcomingWorkshops(String category, String presenter, String title, Long studentId) {
        LocalDateTime now = LocalDateTime.now();
        List<Workshop> list = workshopRepository.findFilteredUpcomingWorkshops(now, category, presenter, title);
        return list.stream().map(w -> {
            int bookings = bookingRepository.countByWorkshopId(w.getId());
            boolean isBooked = studentId != null && bookingRepository.existsByStudentIdAndWorkshopId(studentId, w.getId());
            return WorkshopViewDto.of(w, bookings, isBooked);
        }).toList();
    }

    //get details of workshops that are booked by the user
    public Optional<WorkshopViewDto> getWorkshopDetails(Long id, Long studentId) {
        return workshopRepository.findById(id).map(w -> {
            int bookings = bookingRepository.countByWorkshopId(w.getId());
            boolean isBooked = studentId != null && bookingRepository.existsByStudentIdAndWorkshopId(studentId, w.getId());
            return WorkshopViewDto.of(w, bookings, isBooked);
        });
    }

    //retrieve all categories
    public List<String> getCategories() {
        return workshopRepository.findDistinctCategories();
    }

    //retrieve all presenters
    public List<String> getPresenters() {
        return workshopRepository.findDistinctPresenters();
    }


    //Get all workshops for an admin view - not restricted to booked workshops
    public List<WorkshopViewDto> getAllWorkshopsForAdmin() {
        List<Workshop> all = workshopRepository.findAllByOrderByStartTimeAsc();
        return all.stream().map(w -> {
            int bookings = bookingRepository.countByWorkshopId(w.getId());
            return WorkshopViewDto.of(w, bookings, false);
        }).toList();
    }

    public Optional<Workshop> findEntityById(Long id) {
        return workshopRepository.findById(id);
    }

    //create a new workshop - uses workshopForm
    @Transactional
    public Workshop createWorkshop(WorkshopForm form) {
        if (!form.getStartTime().isAfter(LocalDateTime.now())) {
            throw new IllegalArgumentException("A new workshop must start in the future.");
        }
        //create new workshop using the fields entered in workshopForm
        Workshop workshop = new Workshop(
                form.getTitle().trim(),
                form.getCategory().trim(),
                form.getPresenter().trim(),
                form.getDurationMinutes(),
                form.getCapacity(),
                form.getStartTime()
        );
        return workshopRepository.save(workshop);
    }

    //update a workshop using its id - uses changeDetails from the workshop class
    @Transactional
    public Workshop updateWorkshop(Long id, WorkshopForm form) {
        Workshop workshop = workshopRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Workshop not found with id: " + id));

        int currentBookings = bookingRepository.countByWorkshopId(id);
        if (form.getCapacity() < currentBookings) {
            throw new IllegalArgumentException("Capacity cannot be lower than the " + currentBookings + " seats already booked.");
        }

        workshop.changeDetails(
                form.getTitle().trim(),
                form.getCategory().trim(),
                form.getPresenter().trim(),
                form.getDurationMinutes(),
                form.getCapacity(),
                form.getStartTime()
        );
        return workshopRepository.save(workshop);
    }

    //delete a workshop using its id
    @Transactional
    public void deleteWorkshop(Long id) {
        Workshop workshop = workshopRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Workshop not found with id: " + id));

        int currentBookings = bookingRepository.countByWorkshopId(id);
        if (currentBookings > 0) {
            throw new IllegalStateException("Workshop has bookings and cannot be deleted.");
        }

        workshopRepository.deleteById(id);
    }

  

    //filtering
    public List<WorkshopResponse> findAll() {
        return workshopRepository.findAll().stream()
                .map(WorkshopResponse::from)
                .toList();
    }

    public WorkshopResponse findById(long id) {
        return workshopRepository.findById(id)
                .map(WorkshopResponse::from)
                .orElse(null);
    }

    public List<WorkshopResponse> findByCategory(String category) {
        return workshopRepository.findByCategoryContainingIgnoreCaseOrderByIdAsc(category).stream()
                .map(WorkshopResponse::from)
                .toList();
    }

    public List<WorkshopResponse> findByTitle(String title) {
        return workshopRepository.findByTitleContainingIgnoreCaseOrderByIdAsc(title).stream()
                .map(WorkshopResponse::from)
                .toList();
    }

    public List<WorkshopResponse> findByPresenter(String presenter) {
        return workshopRepository.findByPresenterContainingIgnoreCaseOrderByIdAsc(presenter).stream()
                .map(WorkshopResponse::from)
                .toList();
    }


    @Transactional
    public WorkshopResponse add(WorkshopRequest request) {
        LocalDateTime start = request.startTime() != null ? request.startTime() : LocalDateTime.now().plusDays(30);
        Workshop workshop = new Workshop(request.title(), request.category(), request.presenter(), request.durationMinutes(), request.capacity(), start);
        return WorkshopResponse.from(workshopRepository.save(workshop));
    }

    @Transactional
    public WorkshopResponse update(long id, WorkshopRequest request) {
        Workshop workshop = workshopRepository.findById(id).orElse(null);
        if (workshop == null) {
            return null;
        }
        LocalDateTime start = request.startTime() != null ? request.startTime() : workshop.getStartTime();
        workshop.changeDetails(request.title(), request.category(), request.presenter(), request.durationMinutes(), request.capacity(), start);
        return WorkshopResponse.from(workshop);
    }

    @Transactional
    public boolean delete(long id) {
        Workshop workshop = workshopRepository.findById(id).orElse(null);
        if (workshop == null) {
            return false;
        }
        int count = bookingRepository.countByWorkshopId(id);
        if (count > 0) {
            return false;
        }
        workshopRepository.deleteById(id);
        return true;
    }
}
