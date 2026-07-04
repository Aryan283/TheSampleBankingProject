package com.BankProject.SampleBank.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor

@Schema(
        name = "Credit/Debit Request",
        description = "Request object for credit and debit account operations"
)

public class CreditDebitRequest {

    @NotBlank(message = "Account number is required")

    @Schema(
            description = "Customer account number",
            example = "1029384756"
    )
    private String accountNumber;


    @Positive(message = "Amount must be greater than zero")

    @Schema(
            description = "Transaction amount",
            example = "5000"
    )
    private BigDecimal amount;
}