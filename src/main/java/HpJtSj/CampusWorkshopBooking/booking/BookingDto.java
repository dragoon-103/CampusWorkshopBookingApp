package HpJtSj.CampusWorkshopBooking.booking;

import java.time.LocalDateTime;

//used to prevent direct changes to the database before evefrything is confirmed and set.
public record BookingDto(
        Long id,
        Long workshopId,
        String workshopTitle,
        LocalDateTime workshopStartTime,
        LocalDateTime bookedAt,
        boolean isStarted
) {
    public static BookingDto from(Booking booking) {
        boolean started = !booking.getWorkshop().getStartTime().isAfter(LocalDateTime.now());
        return new BookingDto(
                booking.getId(),
                booking.getWorkshop().getId(),
                booking.getWorkshop().getTitle(),
                booking.getWorkshop().getStartTime(),
                booking.getBookedAt(),
                started
        );
    }
}
