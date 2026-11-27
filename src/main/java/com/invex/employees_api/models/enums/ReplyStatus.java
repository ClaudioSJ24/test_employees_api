package com.invex.employees_api.models.enums;

public enum ReplyStatus {
    SUCCESS,
    ERROR;

    public boolean isSuccess() {
       // return false; lo genero el ide
        return this == SUCCESS; // asi esta en el codigo
    }
}
