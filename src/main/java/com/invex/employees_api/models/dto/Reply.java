package com.invex.employees_api.models.dto;

import com.invex.employees_api.models.enums.ReplyStatus;

public record Reply<T>(
        ReplyStatus status,
        String message,
        T body
) {
}
