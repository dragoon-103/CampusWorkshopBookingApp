package HpJtSj.CampusWorkshopBooking.AppUser;

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

@Entity
@Table(name = "app_user")
public class AppUser {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, name = "full_name")
    @Size(max = 100)
    private String fullName;

    @Column(nullable = false)
    @Size(max = 120)
    private String email;

    @Column(nullable = false, name = "password_hash")
    @Size(max = 100)
    private String passwordHash;

    @Column(nullable = false)
    @Size(max = 20)
    private String role;

    //blank constructor for initial empty object
    public AppUser() {
    }
    //constructor for all the data
    public AppUser(Long id, String fullName, String email, String passwordHash, String role){
        this.id = id;
    }
    //constructor, for the DTO
    public AppUser(String fullName, String email, String passwordHash, String Role){
        this.fullName = fullName;
        this.email = email;
        this.passwordHash = passwordHash;
        this.role = Role;
    }

    //getters
    public Long getId() { return id; }
    public String getFullName() {return fullName;}
    public String getEmail() {return email;}
    public String getPasswordHash() {return passwordHash;}
    public String getRole() {return role;}

    //setters
    public void setId() { this.id = id; }
    public void setFullName(String fullName) {this.fullName = fullName;}
    public void setEmail(String email) {this.email = email;}
    public void setPasswordHash(String passwordHash) {this.passwordHash = passwordHash;}
    public void setRole(String role) {this.role = role;}

    public void changeDetails(String fullName, String email, String passwordHash, String Role){
        this.fullName = fullName;
        this.email = email;
        this.passwordHash = passwordHash;
        this.role = Role;
    }
}
