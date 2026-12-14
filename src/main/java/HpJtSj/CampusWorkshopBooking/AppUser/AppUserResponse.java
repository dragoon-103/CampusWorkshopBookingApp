package HpJtSj.CampusWorkshopBooking.AppUser;

public record AppUserResponse(Long id, String fullName, String email, String passwordHash, String role) {
    public static AppUserResponse from(AppUser user){
        return new AppUserResponse(
                user.getId(),
                user.getFullName(),
                user.getEmail(),
                user.getPasswordHash(),
                user.getRole()
        );
    }
}
