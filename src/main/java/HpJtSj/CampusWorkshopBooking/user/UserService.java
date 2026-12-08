package HpJtSj.CampusWorkshopBooking.user;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserService {

    private final AppUserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(AppUserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public boolean emailExists(String email) {
        return userRepository.existsByEmailIgnoreCase(email.trim());
    }

    @Transactional
    public AppUser registerStudent(SignupForm form) {
        String trimmedEmail = form.getEmail().trim();
        if (emailExists(trimmedEmail)) {
            throw new IllegalArgumentException("This email is already registered.");
        }

        if (!form.getPassword().equals(form.getConfirmPassword())) {
            throw new IllegalArgumentException("Passwords do not match.");
        }

        String encodedPassword = passwordEncoder.encode(form.getPassword());
        AppUser student = new AppUser(
                form.getFullName().trim(),
                trimmedEmail,
                encodedPassword,
                Role.STUDENT
        );

        return userRepository.save(student);
    }
}
