package com.example.springbootmodule21.services;

import com.example.springbootmodule21.dto.EmployeeDTO;
import com.example.springbootmodule21.entities.EmployeeEntity;
import com.example.springbootmodule21.repositories.EmployeeRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class EmployeeService {

    private final ModelMapper modelMapper;
    private final EmployeeRepository employeeRepository;

    public EmployeeService(ModelMapper modelMapper, EmployeeRepository employeeRepository) {
        this.modelMapper = modelMapper;
        this.employeeRepository = employeeRepository;
    }

    public EmployeeDTO getEmployeeById(Long id) {
        EmployeeEntity employeeEntity = employeeRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Employee not found with id: " + id));

        return modelMapper.map(employeeEntity, EmployeeDTO.class);
    }

    public List<EmployeeDTO> getEmployees() {
        return employeeRepository.findAll()
                .stream()
                .map(entity -> modelMapper.map(entity, EmployeeDTO.class))
                .toList();
    }

    public EmployeeDTO createNewEmployee(EmployeeDTO inputEmployee) {
        EmployeeEntity entity = modelMapper.map(inputEmployee, EmployeeEntity.class);
        EmployeeEntity savedEmployee = employeeRepository.save(entity);
        return modelMapper.map(savedEmployee, EmployeeDTO.class);
    }

    public EmployeeDTO updateEmployeeById(Long employeeId,
                                          EmployeeDTO employeeDTO) {

        EmployeeEntity existingEmployee = employeeRepository.findById(employeeId)
                .orElseThrow(() ->
                        new RuntimeException("Employee not found with id: " + employeeId));

        existingEmployee.setName(employeeDTO.getName());
        existingEmployee.setAge(employeeDTO.getAge());
        existingEmployee.setEmail(employeeDTO.getEmail());

        EmployeeEntity saved = employeeRepository.save(existingEmployee);

        return modelMapper.map(saved, EmployeeDTO.class);
    }

    public EmployeeDTO updatePartialEmployeeById(Long employeeId,
                                                 Map<String, Object> updates) {

        EmployeeEntity employee = employeeRepository.findById(employeeId)
                .orElseThrow(() ->
                        new RuntimeException("Employee not found with id: " + employeeId));

        updates.forEach((key, value) -> {
            switch (key) {
                case "name":
                    employee.setName((String) value);
                    break;
                case "age":
                    employee.setAge((Integer) value);
                    break;
                case "email":
                    employee.setEmail((String) value);
                    break;
            }
        });

        EmployeeEntity saved = employeeRepository.save(employee);

        return modelMapper.map(saved, EmployeeDTO.class);
    }

    public boolean deleteEmployeeById(Long employeeId) {

        if (!employeeRepository.existsById(employeeId)) {
            return false;
        }

        employeeRepository.deleteById(employeeId);
        return true;
    }
}