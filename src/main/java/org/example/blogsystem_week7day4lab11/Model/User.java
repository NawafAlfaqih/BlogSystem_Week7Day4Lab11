package org.example.blogsystem_week7day4lab11.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Date;

@Data
@AllArgsConstructor
@Entity
@NoArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "username cannot be blank.")
    @Size(min = 3, message = "username's length must be at least '3'.")
    @Column(columnDefinition = "varchar(20) not null unique")
    private String username;

    @NotBlank(message = "username cannot be blank.")
    @Size(min = 3, message = "password length must be at least '8'.")
    @Pattern(regexp = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=.,?!])(?=\\S+$).{8,20}$",
            message = "Password must contain at least one digit, one lowercase letter, " +
                    "one uppercase letter, one special character, and be 8-20 characters long.")
    @Column(columnDefinition = "varchar(20) not null")
    private String password;

    @NotBlank(message = "email cannot be blank.")
    @Email
    @Column(columnDefinition = "varchar(35) not null unique")
    private String email;

    @NotNull(message = "Registration date cannot be null")
    @PastOrPresent(message = "invalid date, must be in the past or present.")
    @Column(columnDefinition = "datetime not null")
    private LocalDateTime registrationDate;

}
