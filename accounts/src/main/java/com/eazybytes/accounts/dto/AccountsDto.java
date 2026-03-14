package com.eazybytes.accounts.dto;


import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
@Schema(
        name = "Accounts",
        description = "Schema to hold accounts information"
)
public class AccountsDto {

    @Schema(
            description = "Account Number of Bank account"
    )
    @NotEmpty(message = "Account number cannot be null or empty")
    @Pattern(regexp = "(^$|[0-9]{10})", message = "Account number must be 10 digits")
    private Long accountNumber;

    @Schema(
            description = "Account Type of Bank account",
            example = "CURRENT"
    )
    @NotEmpty(message = "AccountType cannot br null or empty")
    private String accountType;

    @Schema(
            description = "Branch Address of Bank account"
    )
    @NotEmpty(message ="Branch Address cannot be null or empty")
    private String branchAddress;
}
