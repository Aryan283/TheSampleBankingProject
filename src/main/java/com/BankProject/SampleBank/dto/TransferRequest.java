package com.BankProject.SampleBank.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor

@Schema(
        name = "Transfer Request",
        description = "Request object for transferring funds between accounts"
)

public class TransferRequest {

    @NotBlank(message = "Source account number is required")

    @Schema(
            description = "Account number from which amount will be debited",
            example = "1029384756"
    )
    private String sourceAccountNumber;


    @NotBlank(message = "Destination account number is required")

    @Schema(
            description = "Account number to which amount will be credited",
            example = "5647382910"
    )
    private String destinationAccountNumber;


    @Positive(message = "Transfer amount must be greater than zero")

    @Schema(
            description = "Amount to transfer",
            example = "5000"
    )
    private BigDecimal amount;
}