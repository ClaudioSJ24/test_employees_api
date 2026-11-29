package com.invex.employees_api.controllers;

import com.invex.employees_api.models.dto.EmployeeDto;
import com.invex.employees_api.models.dto.EmployeeResponse;
import com.invex.employees_api.models.dto.Reply;
import com.invex.employees_api.services.EmployeeCommandService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.jspecify.annotations.NonNull;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Duration;
import java.util.Map;

@RestController
@RequestMapping("/api/employees")
@Tag(name = "Employees", description = "Operations for managing employees")
public class EmployeeController {

    private final EmployeeCommandService employeeCommandService;

    public EmployeeController(EmployeeCommandService employeeCommandService) {
        this.employeeCommandService = employeeCommandService;
    }

    @Operation(summary = "Create employee", description = "Send the registration command and wait up to 5 seconds for the response.")
    @ApiResponse(responseCode = "200", description = "Create employee",
            content = @Content(schema = @Schema(implementation = EmployeeResponse.class)))
    @ApiResponse(responseCode = "400", description = "Invalid data or unsuccessful command", content = @Content)
    @PostMapping
    public ResponseEntity<?> createEmployee(@Valid @RequestBody EmployeeDto employeeDto){

        Reply<?> reply = this.employeeCommandService.sendCreateCommandAndAwait(employeeDto, Duration.ofSeconds(5));
        return getResponseEntity(reply);

    }

    @Operation(summary = "Update employee", description = "Update an employee by their ID")
    @ApiResponse(responseCode = "200", description = "Update employee",
            content = @Content(schema = @Schema(implementation = EmployeeResponse.class)))
    @ApiResponse(responseCode = "400", description = "Invalid data or unsuccessful command", content = @Content)
    @PutMapping("/{id}")
    public ResponseEntity<?> updateEmployee(@PathVariable Long id, @Valid @RequestBody EmployeeDto employeeDto){

        return getResponseEntity(this.employeeCommandService.sendUpdateCommandAndAwait(employeeDto, id, Duration.ofSeconds(5)));

    }

    @Operation(summary = "Delete employee", description = "Delete an employee by their ID")
    @ApiResponse(responseCode = "200", description = "Delete employee")
    @ApiResponse(responseCode = "400", description = "Could not be deleted", content = @Content)
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteEmployee(@PathVariable Long id){

        return getResponseEntity(this.employeeCommandService.sendDeleteCommandAndAwait(id, Duration.ofSeconds(5)));

    }

    @Operation(summary = "Look up employee", description = "Retrieves an employee by their ID")
    @ApiResponse(responseCode = "200", description = "Employee found",
            content = @Content(schema = @Schema(implementation = EmployeeResponse.class)))
    @ApiResponse(responseCode = "400", description = "Unsuccessful query", content = @Content)
    @GetMapping("/{id}")
    public ResponseEntity<?> getIdEmployee(@PathVariable Long id){

        return getResponseEntity(this.employeeCommandService.sendGetIdCommandAndAwait(id, Duration.ofSeconds(5)));

    }

    @Operation(summary = "List employees", description = "Obtiene todos los empleados")
    @ApiResponse(responseCode = "200", description = "List of employees",
            content = @Content(array = @ArraySchema(schema = @Schema(implementation = EmployeeResponse.class))))
    @ApiResponse(responseCode = "400", description = "Unsuccessful query", content = @Content)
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
