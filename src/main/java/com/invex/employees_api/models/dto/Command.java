package com.invex.employees_api.models.dto;

import com.invex.employees_api.models.enums.CommandType;

public record Command<T>(
        CommandType type,
        Long id,
        T body
) {

}
