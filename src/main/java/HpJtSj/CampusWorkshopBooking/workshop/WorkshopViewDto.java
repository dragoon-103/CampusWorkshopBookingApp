package HpJtSj.CampusWorkshopBooking.workshop;

import java.time.LocalDateTime;

//workshop DTO
public record WorkshopViewDto(
        Long id,
        String title,
        String category,
        String presenter,
        int durationMinutes,
        int capacity,
        LocalDateTime startTime,
        int bookingCount,
        int seatsLeft,
        boolean isFull,
        boolean isStarted,
        boolean isBookedByCurrentStudent
) {
    public static WorkshopViewDto of(Workshop workshop, int bookingCount, boolean isBookedByCurrentStudent) {
        int seatsLeft = Math.max(0, workshop.getCapacity() - bookingCount);
        boolean isStarted = !workshop.getStartTime().isAfter(LocalDateTime.now());
        boolean isFull = seatsLeft <= 0;
        return new WorkshopViewDto(
                workshop.getId(),
                workshop.getTitle(),
                workshop.getCategory(),
                workshop.getPresenter(),
                workshop.getDurationMinutes(),
                workshop.getCapacity(),
                workshop.getStartTime(),
                bookingCount,
                seatsLeft,
                isFull,
                isStarted,
                isBookedByCurrentStudent
        );
    }
}
