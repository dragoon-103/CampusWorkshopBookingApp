package HpJtSj.CampusWorkshopBooking.booking;

import java.time.LocalDateTime;

//the DTO for the creation of a booking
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
