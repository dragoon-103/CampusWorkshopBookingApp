package HpJtSj.CampusWorkshopBooking.workshop;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

//the class used to create workshops
@Entity
@Table(name = "workshop")
public class Workshop {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    @NotBlank
    @Size(max = 100)
    private String title;

    @Column(nullable = false, length = 40)
    @NotBlank
    @Size(max = 40)
    private String category;

    @Column(nullable = false, length = 100)
    @NotBlank
    @Size(max = 100)
    private String presenter;

    @Column(name = "duration_minutes", nullable = false)
    @Positive
    private int durationMinutes;

    @Column(nullable = false)
    @Positive
    private int capacity;

    @Column(name = "start_time", nullable = false)
    @NotNull
    private LocalDateTime startTime;

    public Workshop() {
    }

    //constructor
    public Workshop(Long id, String title, String category, String presenter, int durationMinutes, int capacity, LocalDateTime startTime) {
        this.id = id;
        this.title = title;
        this.category = category;
        this.presenter = presenter;
        this.durationMinutes = durationMinutes;
        this.capacity = capacity;
        this.startTime = startTime;
    }

    public Workshop(String title, String category, String presenter, int durationMinutes, int capacity, LocalDateTime startTime) {
        this.title = title;
        this.category = category;
        this.presenter = presenter;
        this.durationMinutes = durationMinutes;
        this.capacity = capacity;
        this.startTime = startTime;
    }

    //getters
    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getCategory() {
        return category;
    }

    public String getPresenter() {
        return presenter;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public int getCapacity() {
        return capacity;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    //setters
    public void setId(Long id) {
        this.id = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setPresenter(String presenter) {
        this.presenter = presenter;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    //change the details of the workshop (used by admin) - id cannot be changed
    public void changeDetails(String title, String category, String presenter, int durationMinutes, int capacity, LocalDateTime startTime) {
        this.title = title;
        this.category = category;
        this.presenter = presenter;
        this.durationMinutes = durationMinutes;
        this.capacity = capacity;
        this.startTime = startTime;
    }
}
