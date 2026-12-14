package HpJtSj.CampusWorkshopBooking.workshop;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

//workshop request object - does not include id
public record WorkshopRequest(
        @NotBlank(message = "Title must not be blank")
        @Size(max = 100, message = "Must be at most 100 characters")
        String title,

        @NotBlank(message = "Category must not be blank")
        @Size(max = 40, message = "Must be at most 40 characters")
        String category,

        @NotBlank(message = "Presenter must not be blank")
        @Size(max = 100, message = "Must be at most 100 characters")
        String presenter,

        @Positive(message = "Duration must be greater than 0")
        int durationMinutes,

        @Positive(message = "Capacity must be greater than 0")
        int capacity,

        LocalDateTime startTime
) {}
