package com.invex.employees_api.models.dto;

import com.invex.employees_api.models.enums.Gender;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record EmployeeDto(
        @NotBlank
        String firstName,
        String middleName,
        @NotBlank
        String paternalSurname,
        @NotBlank
        String maternalSurname,
        @NotNull(message = "Gender is mandatory")
        Gender gender,
        @NotBlank
        String dateOfBirth,
        @NotBlank
        String jobTitle,
        Boolean active
) {
}
