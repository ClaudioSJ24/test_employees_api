package com.invex.employees_api.models.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.invex.employees_api.models.enums.Gender;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record EmployeeResponse(

        Long id,
        String firstName,
        String middleName,
        String paternalSurname,
        String maternalSurname,
        Integer age,
        Gender gender,
        String dateOfBirth,
        String jobTitle,
        Boolean active


) {
}
