package com.BankProject.SampleBank.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

@Schema(
        name = "Email Details",
        description = "Contains email information for sending notifications"
)

public class EmailDetails {

    @Email(message = "Invalid email format")
    @NotBlank(message = "Recipient email is required")

    @Schema(
            description = "Recipient email address",
            example = "aryan@example.com"
    )
    private String recipient;


    @NotBlank(message = "Message body cannot be empty")

    @Schema(
            description = "Email message content",
            example = "Your transaction was successful"
    )
    private String messageBody;


    @NotBlank(message = "Subject is required")

    @Schema(
            description = "Email subject",
            example = "Transaction Alert"
    )
    private String subject;


    @Schema(
            description = "Attachment path if any",
            example = "C:/documents/receipt.pdf"
    )
    private String attachment;
}