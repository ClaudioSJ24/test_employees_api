package com.invex.employees_api.models.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.invex.employees_api.models.enums.Gender;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record EmployeeDto(
        @NotBlank(message = "firstName is required")
        @Size(max = 50)
        String firstName,

        @Size(max = 50)
        String middleName,

        @NotBlank(message = "paternalSurname is required")
        @Size(max = 50)
        String paternalSurname,

        @NotBlank(message = "maternalSurname is required")
        @Size(max = 50)
        String maternalSurname,

        @NotNull(message = "gender is required")
        Gender gender,

        @NotNull(message = "dateOfBirth is required")
        @Past(message = "dateOfBirth must be a past date")
        @JsonFormat(pattern = "dd-MM-yyyy")
        LocalDate dateOfBirth,

        @NotBlank(message = "jobTitle is required")
        String jobTitle,

        Boolean active


) {
}
