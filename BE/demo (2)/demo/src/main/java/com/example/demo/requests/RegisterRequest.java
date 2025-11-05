package com.example.demo.requests;

import com.example.demo.models.enums.Gender;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import lombok.*;
import java.time.LocalDate;

@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class RegisterRequest{
    @NotEmpty(message = "Name is required")
    private String name;

    @NotEmpty(message = "Phone Number is required")
    private String phoneNumber;

    @Email
    @NotEmpty(message = "Email is required")
    private String email;

    @NotEmpty(message = "Gender is required")
    private Gender gender;

    @NotEmpty(message = "Password is required")
    private String password;

    @NotEmpty(message = "Confirmed password is required")
    private String confirmPassword;

    private String address;

    private String profilePhoto;

    private LocalDate dob;

}
