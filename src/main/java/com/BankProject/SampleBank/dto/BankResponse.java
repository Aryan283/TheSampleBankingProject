package com.BankProject.SampleBank.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor

@Schema(
        name = "Bank Response",
        description = "Standard response returned by banking APIs"
)

public class BankResponse {

    @Schema(
            description = "Response status code",
            example = "001"
    )
    private String responseCode;


    @Schema(
            description = "Response message",
            example = "Account created successfully"
    )
    private String responseMessage;


    @Schema(
            description = "Customer account details"
    )
    private AccountInfo accountInfo;
}