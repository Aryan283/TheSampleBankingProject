package com.BankProject.SampleBank.dto;

import io.swagger.v3.oas.annotations.media.Schema;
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
        name = "Account Information",
        description = "Contains customer account details"
)

public class AccountInfo {

    @Schema(
            description = "Account holder full name",
            example = "Aryan Sharma"
    )
    private String accountName;


    @Schema(
            description = "Current account balance",
            example = "15000"
    )
    private BigDecimal accountBalance;


    @Schema(
            description = "Unique account number",
            example = "1029384756"
    )
    private String accountNumber;
}