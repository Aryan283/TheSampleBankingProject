package com.BankProject.SampleBank.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor

@Schema(
        name = "User Request",
        description = "Request object for creating a new bank user account"
)

public class UserRequest {

    @NotBlank(message = "First name is required")

    @Schema(
            description = "Customer first name",
            example = "Aryan"
    )
    private String firstName;


    @Schema(
            description = "Customer last name",
            example = "Sharma"
    )
    private String lastName;


    @Schema(
            description = "Other name if applicable",
            example = "Kumar"
    )
    private String otherName;


    @NotBlank(message = "Gender is required")

    @Schema(
            description = "Customer gender",
            example = "Male"
    )
    private String gender;


    @NotBlank(message = "Address is required")

    @Schema(
            description = "Customer residential address",
            example = "New Delhi, India"
    )
    private String address;


    @Schema(
            description = "Customer state of origin",
            example = "Delhi"
    )
    private String stateOfOrigin;


    @Email(message = "Invalid email format")
    @NotBlank(message = "Email is required")

    @Schema(
            description = "Customer email address",
            example = "aryan@example.com"
    )
    private String email;


    @Pattern(
            regexp = "^[0-9]{10}$",
            message = "Phone number must contain 10 digits"
    )

    @Schema(
            description = "Primary phone number",
            example = "9876543210"
    )
    private String phoneNumber;


    @Schema(
            description = "Alternative phone number",
            example = "9123456780"
    )
    private String alternativePhoneNumber;

}