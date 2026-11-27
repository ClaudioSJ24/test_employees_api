package com.invex.employees_api.services;

import com.invex.employees_api.models.dto.EmployeeDto;
import com.invex.employees_api.models.dto.Reply;

import java.time.Duration;

public interface EmployeeCommandService {

    Reply<?> sendCreateCommandAndAwait(EmployeeDto employeeDto, Duration duration);
    Reply<?> sendUpdateCommandAndAwait(EmployeeDto employeeDto, Long id, Duration duration);
    Reply<?> sendDeleteCommandAndAwait(Long id, Duration duration);
    Reply<?> sendGetIdCommandAndAwait(Long id, Duration duration);
    Reply<?> sendGetNameCommandAndAwait(String name, Duration duration);
    Reply<?> sendGetAllCommandAndAwait(Duration duration);
}
