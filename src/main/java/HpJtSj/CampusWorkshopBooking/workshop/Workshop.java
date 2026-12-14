package HpJtSj.CampusWorkshopBooking.workshop;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;
import java.util.Set;

@Entity
@Table(name = "workshop")
public class Workshop {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    @Size(max = 100)
    private String title;

    @Column(nullable = false)
    @Size(max = 40)
    private String category;

    @Column(nullable = false)
    @Size(max = 100)
    private String presenter;

    @Column(nullable = false)
    private int durationMinutes;

    @Column(nullable = false)
    private int capacity;

    @Column(name = "start_time", nullable = false)
    private LocalDateTime startTime;


    //blank constructor for initial empty object
    public Workshop() {
    }
    //constructor for all the data
    public Workshop(Long id, String title, String category, String presenter, int durationMinutes, int capacity, LocalDateTime startTime){
        this.id = id;
        this.title = title;
        this.category = category;
        this.presenter = presenter;
        this.durationMinutes = durationMinutes;
        this.capacity = capacity;
        this.startTime = startTime;
    }
    //constructor, for the DTO
    public Workshop(String title, String category, String presenter, int durationMinutes, int capacity, LocalDateTime startTime){
        this.title = title;
        this.category = category;
        this.presenter = presenter;
        this.durationMinutes = durationMinutes;
        this.capacity = capacity;
        this.startTime = startTime;
    }

    //getters
    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getCategory() { return category; }
    public String getPresenter() { return presenter; }
    public int getDurationMinutes() { return durationMinutes; }
    public int getCapacity() { return capacity; }
    public LocalDateTime getStartTime() { return startTime; }

    //setters
    public void setId() { this.id = id; }
    public void setTitle() { this.title = title; }
    public void setCategory() { this.category = category; }
    public void setPresenter() { this.presenter = presenter; }
    public void setDurationMinutes() { this.durationMinutes = durationMinutes; }
    public void setCapacity() { this.capacity = capacity; }
    public void setStartTime() { this.startTime = startTime; }

    public void changeDetails(String title, String category, String presenter, int durationMinutes, int capacity) {
        this.title = title;
        this.category = category;
        this.presenter = presenter;
        this.durationMinutes = durationMinutes;
        this.capacity = capacity;
    }
}
