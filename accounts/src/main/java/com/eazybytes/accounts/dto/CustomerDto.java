package com.eazybytes.accounts.dto;


import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.NonNull;

@Data
@Schema(
        name = "Customer",
        description = "Schema to hold customer and accounts information"
)
public class CustomerDto {

    @Schema(description = "Name of Customer", example = "Vasi")
    @NotEmpty(message = "Name cannot br null or empty")
    @Size(min = 5,max = 30,message = "Name should be greater than 5 ans less than 30")
    private String name;

    @Schema(description = "Email of Customer", example = "eaxybytes@gmail.com")
    @NotEmpty(message = "Email cannot be null or empty")
    @Email(message = "Email address should be a valid value")
    private String email;

    @Schema(description = "Mobile NUmber of Customer", example = "7688383838")
    @NotEmpty(message =  "Mobile number cannot be null or empty")
    @Pattern(regexp = "(^$|[0-9]{10})", message = "Mobile number must be 10 digits")
    private String mobileNumber;

    @Schema(description = "Account Details of Customer")
    private AccountsDto accountsDto;
}
