package com.luv4code.ems.service;

import com.luv4code.ems.dto.EmployeeDTO;
import com.luv4code.ems.entity.Employee;
import com.luv4code.ems.exception.EmployeeExistsException;
import com.luv4code.ems.exception.EmployeeNotFoundException;
import com.luv4code.ems.mapper.EmployeeMapper;
import com.luv4code.ems.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeDTO createNewEmployee(EmployeeDTO request) {
        if (employeeRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new EmployeeExistsException("Employee already exists with this email!!");
        }

        //convert employee dto to entity
        Employee newEmployee = EmployeeMapper.fromDTO(request);

        //save the employee into database
        Employee savedEmployee = employeeRepository.save(newEmployee);

        //again convert into entity to dto
        return EmployeeMapper.toDTO(savedEmployee);
    }

    public List<EmployeeDTO> getAllEmployees() {
        return employeeRepository.findAll()
                .stream()
                .map(EmployeeMapper::toDTO)
                .toList();
    }

    //get single employee
    public EmployeeDTO getEmployeeById(Long id) {
        Employee existingEmployee = employeeRepository.findById(id).orElseThrow(
                () -> new EmployeeNotFoundException("Employee not found with the given id: " + id)
        );

        //convert entity to dto
        return EmployeeMapper.toDTO(existingEmployee);
    }

    //update employee by id
    public EmployeeDTO updateEmployeeById(EmployeeDTO request, Long id) {
        Employee employee = employeeRepository.findById(id).orElseThrow(
                () -> new EmployeeNotFoundException("Employee not found with the given id: " + id)
        );

        employee.setName(request.getName());
        employee.setDepartment(request.getDepartment());
        employee.setEmail(request.getEmail());
        employee.setSalary(request.getSalary());

        //update employee into database
        Employee updatedEmployee = employeeRepository.save(employee);

        //convert this entity to dto
        return EmployeeMapper.toDTO(updatedEmployee);

    }

    //delete employee by id
    public void deleteEmployee(Long id) {
        Employee employee = employeeRepository.findById(id).orElseThrow(
                () -> new EmployeeNotFoundException("Employee not found with the given id: " + id)
        );
        employeeRepository.delete(employee);
    }

}
