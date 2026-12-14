package HpJtSj.CampusWorkshopBooking.booking;

import HpJtSj.CampusWorkshopBooking.user.AppUser;
import HpJtSj.CampusWorkshopBooking.workshop.Workshop;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

@Entity
@Table(
    name = "booking",
    //Unique key for the foreign key database linking
    uniqueConstraints = {
        @UniqueConstraint(name = "uq_student_workshop", columnNames = {"student_id", "workshop_id"})
    }
)
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    //the foreign key setup term
    @JoinColumn(name = "student_id", nullable = false)
    @NotNull
    private AppUser student;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    //the foreign key setup term
    @JoinColumn(name = "workshop_id", nullable = false)
    @NotNull
    private Workshop workshop;

    @Column(name = "booked_at", nullable = false)
    @NotNull
    private LocalDateTime bookedAt;

    //blank constructor for initial empty object
    public Booking() {
    }

    //the full constructor for the data
    public Booking(Long id, AppUser student, Workshop workshop, LocalDateTime bookedAt) {
        this.id = id;
        this.student = student;
        this.workshop = workshop;
        this.bookedAt = bookedAt;
    }

    //contructor for the DTO
    public Booking(AppUser student, Workshop workshop, LocalDateTime bookedAt) {
        this.student = student;
        this.workshop = workshop;
        this.bookedAt = bookedAt;
    }

    //getters
    public Long getId() {
        return id;
    }
    public AppUser getStudent() {
        return student;
    }
    public Workshop getWorkshop() {
        return workshop;
    }
    public LocalDateTime getBookedAt() {
        return bookedAt;
    }

    //setters
    public void setId(Long id) {
        this.id = id;
    }
    public void setStudent(AppUser student) {
        this.student = student;
    }
    public void setWorkshop(Workshop workshop) {
        this.workshop = workshop;
    }
    public void setBookedAt(LocalDateTime bookedAt) {
        this.bookedAt = bookedAt;
    }
}
