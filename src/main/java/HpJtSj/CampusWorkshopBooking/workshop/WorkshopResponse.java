package HpJtSj.CampusWorkshopBooking.workshop;

import java.time.LocalDateTime;

//workshop response object - includes all fields and uses getters to retrieve the value
public record WorkshopResponse(
        Long id,
        String title,
        String category,
        String presenter,
        int durationMinutes,
        int capacity,
        LocalDateTime startTime
) {
    public static WorkshopResponse from(Workshop workshop) {
        return new WorkshopResponse(
                workshop.getId(),
                workshop.getTitle(),
                workshop.getCategory(),
                workshop.getPresenter(),
                workshop.getDurationMinutes(),
                workshop.getCapacity(),
                workshop.getStartTime()
        );
    }
}
