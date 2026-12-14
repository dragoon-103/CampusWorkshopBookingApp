package HpJtSj.CampusWorkshopBooking.AppUser;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record AppUserRequest(
        @NotBlank(message = "Full Name must not be blank")
        @Size(max= 100, message = "Must be at most 100 characters")
        String fullName,

        @NotBlank(message = "Email must not be blank")
        @Size(max= 120, message = "Must be at most 40 characters")
        String email,

        @NotBlank(message = "Password must not be blank")
        @Size(max= 100, message = "Must be at most 100 characters")
        String passwordHash,

        @Positive(message = "Duration must be greater than 0")
        String role
) {}
