package HpJtSj.CampusWorkshopBooking.booking;

import java.time.LocalDateTime;

public record RegistrationDto(
        Long bookingId,
        String studentName,
        String studentEmail,
        LocalDateTime bookedAt
) {
    public static RegistrationDto from(Booking booking) {
        return new RegistrationDto(
                booking.getId(),
                booking.getStudent().getFullName(),
                booking.getStudent().getEmail(),
                booking.getBookedAt()
        );
    }
}
