package HpJtSj.CampusWorkshopBooking.workshop;

import jakarta.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;
//the form used in the Views to validate the information of a workshop before sendinging out
public class WorkshopForm {

    private Long id;

    @NotBlank(message = "Title must not be blank.")
    @Size(max = 100, message = "Title must be at most 100 characters.")
    private String title;

    @NotBlank(message = "Category must not be blank.")
    @Size(max = 40, message = "Category must be at most 40 characters.")
    private String category;

    @NotBlank(message = "Presenter must not be blank.")
    @Size(max = 100, message = "Presenter must be at most 100 characters.")
    private String presenter;

    @NotNull(message = "Duration is required.")
    @Min(value = 15, message = "Duration must be between 15 and 480 minutes.")
    @Max(value = 480, message = "Duration must be between 15 and 480 minutes.")
    private Integer durationMinutes;

    @NotNull(message = "Capacity is required.")
    @Min(value = 1, message = "Capacity must be between 1 and 500 seats.")
    @Max(value = 500, message = "Capacity must be between 1 and 500 seats.")
    private Integer capacity;

    @NotNull(message = "Start time is required.")
    @DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm")
    private LocalDateTime startTime;

    public WorkshopForm() {
    }

    public WorkshopForm(Workshop workshop) {
        this.id = workshop.getId();
        this.title = workshop.getTitle();
        this.category = workshop.getCategory();
        this.presenter = workshop.getPresenter();
        this.durationMinutes = workshop.getDurationMinutes();
        this.capacity = workshop.getCapacity();
        this.startTime = workshop.getStartTime();
    }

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

    public Integer getDurationMinutes() {
        return durationMinutes;
    }

    public Integer getCapacity() {
        return capacity;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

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

    public void setDurationMinutes(Integer durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public void setCapacity(Integer capacity) {
        this.capacity = capacity;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }
}
