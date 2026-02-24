package com.example.springbootmodule21.controllers;

import com.example.springbootmodule21.dto.EmployeeDTO;
import com.example.springbootmodule21.services.EmployeeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping("/{employeeId}")
    public EmployeeDTO getEmployeeById(@PathVariable Long employeeId) {
        return employeeService.getEmployeeById(employeeId);
    }

    @GetMapping
    public List<EmployeeDTO> getAllEmployees() {
        return employeeService.getEmployees();
    }

    @PostMapping
    public EmployeeDTO createNewEmployee(@RequestBody  EmployeeDTO inputEmployee) {
        return employeeService.createNewEmployee(inputEmployee);
    }

    @PutMapping("/{employeeId}")
    public EmployeeDTO updateEmployeeById(
            @PathVariable Long employeeId,
            @RequestBody EmployeeDTO employeeDTO) {

        return employeeService.updateEmployeeById(employeeId, employeeDTO);
    }

    @PatchMapping("/{employeeId}")
    public EmployeeDTO updatePartialEmployee(
            @PathVariable Long employeeId,
            @RequestBody Map<String, Object> updates) {

        return employeeService.updatePartialEmployeeById(employeeId, updates);
    }

    @DeleteMapping("/{employeeId}")
    public String deleteEmployee(@PathVariable Long employeeId) {

        boolean deleted = employeeService.deleteEmployeeById(employeeId);

        if (deleted) {
            return "Employee deleted successfully";
        } else {
            return "Employee not found";
        }
    }
}