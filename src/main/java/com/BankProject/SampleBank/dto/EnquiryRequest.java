package com.BankProject.SampleBank.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

@Schema(
        name = "Enquiry Request",
        description = "Request object for account enquiry operations"
)

public class EnquiryRequest {

    @NotBlank(message = "Account number is required")

    @Schema(
            description = "Customer account number",
            example = "1029384756"
    )
    private String accountNumber;

}