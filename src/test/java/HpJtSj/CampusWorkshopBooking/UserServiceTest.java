package HpJtSj.CampusWorkshopBooking;

import HpJtSj.CampusWorkshopBooking.user.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private AppUserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UserService userService;

    @Test
    @DisplayName("C1: Successful student registration assigns STUDENT role and hashed password")
    void registerStudent_success() {
        SignupForm form = new SignupForm("John Doe", "john.doe@college.ca", "secret123", "secret123");
        when(userRepository.existsByEmailIgnoreCase("john.doe@college.ca")).thenReturn(false);
        when(passwordEncoder.encode("secret123")).thenReturn("$2a$10$hashedPasswordValue");
        when(userRepository.save(any(AppUser.class))).thenAnswer(i -> i.getArgument(0));

        AppUser saved = userService.registerStudent(form);
        assertNotNull(saved);
        assertEquals("John Doe", saved.getFullName());
        assertEquals("john.doe@college.ca", saved.getEmail());
        assertEquals(Role.STUDENT, saved.getRole());
        assertEquals("$2a$10$hashedPasswordValue", saved.getPasswordHash());
    }

    @Test
    @DisplayName("C2: Registration refuses mismatched passwords")
    void registerStudent_passwordMismatch_refuses() {
        SignupForm form = new SignupForm("John Doe", "john.doe@college.ca", "secret123", "differentPassword");
        when(userRepository.existsByEmailIgnoreCase("john.doe@college.ca")).thenReturn(false);

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () ->
                userService.registerStudent(form));
        assertEquals("Passwords do not match.", ex.getMessage());
        verify(userRepository, never()).save(any());
    }

    @Test
    @DisplayName("C3: Registration refuses duplicate email ignoring capitalization")
    void registerStudent_duplicateEmail_refuses() {
        SignupForm form = new SignupForm("John Doe", "JOHN.DOE@COLLEGE.CA", "secret123", "secret123");
        when(userRepository.existsByEmailIgnoreCase("JOHN.DOE@COLLEGE.CA")).thenReturn(true);

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () ->
                userService.registerStudent(form));
        assertEquals("This email is already registered.", ex.getMessage());
        verify(userRepository, never()).save(any());
    }
}
