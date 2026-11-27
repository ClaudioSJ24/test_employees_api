package com.invex.employees_api.controllers;

import com.invex.employees_api.models.dto.EmployeeDto;
import com.invex.employees_api.models.dto.Reply;
import com.invex.employees_api.services.EmployeeCommandService;
import jakarta.validation.Valid;
import org.jspecify.annotations.NonNull;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Duration;
import java.util.Map;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeCommandService employeeCommandService;

    public EmployeeController(EmployeeCommandService employeeCommandService) {
        this.employeeCommandService = employeeCommandService;
    }

    @PostMapping
    public ResponseEntity<?> createEmployee(@Valid @RequestBody EmployeeDto employeeDto){

        Reply<?> reply = this.employeeCommandService.sendCreateCommandAndAwait(employeeDto, Duration.ofSeconds(5));
        return getResponseEntity(reply);

    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateEmployee(@PathVariable Long id, @Valid @RequestBody EmployeeDto employeeDto){

        return getResponseEntity(this.employeeCommandService.sendUpdateCommandAndAwait(employeeDto, id, Duration.ofSeconds(5)));

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteEmployee(@PathVariable Long id){

        return getResponseEntity(this.employeeCommandService.sendDeleteCommandAndAwait(id, Duration.ofSeconds(5)));

    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getIdEmployee(@PathVariable Long id){

        return getResponseEntity(this.employeeCommandService.sendGetIdCommandAndAwait(id, Duration.ofSeconds(5)));

    }

    @GetMapping
     public  ResponseEntity<?> getAllEmployees(){

        return getResponseEntity(this.employeeCommandService.sendGetAllCommandAndAwait(Duration.ofSeconds(5)));

    }

    private static @NonNull ResponseEntity<?> getResponseEntity(Reply<?> reply) {
        if ( reply.status().isSuccess()) {
            return ResponseEntity.ok(reply.body());
        }
        return ResponseEntity.badRequest().body(Map.of("ERROR", reply.message()));
    }
}
