package com.invex.employees_api.models.dto;

import com.invex.employees_api.models.enums.Gender;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record EmployeeDto(
        @NotBlank
        String firstName,
        String middleName,       // optional
        @NotBlank
        String paternalSurname,
        @NotBlank
        String maternalSurname,  // optional
        //Integer age,
        @NotNull(message = "Gender is mandatory")
        Gender gender,
        @NotBlank
        String dateOfBirth,      // dd-MM-yyyy
        @NotBlank
        String jobTitle
        //Instant entryDate,       // automatic when null
        //Boolean active
) {
}
