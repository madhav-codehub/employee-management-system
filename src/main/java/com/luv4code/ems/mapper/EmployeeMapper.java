package com.luv4code.ems.mapper;

import com.luv4code.ems.dto.EmployeeDTO;
import com.luv4code.ems.entity.Employee;

public class EmployeeMapper {
    public static EmployeeDTO toDTO(Employee employee){
        return EmployeeDTO.builder()
                .id(employee.getId())
                .name(employee.getName())
                .department(employee.getDepartment())
                .salary(employee.getSalary())
                .email(employee.getEmail())
                .build();
    }

    public static Employee fromDTO(EmployeeDTO request){
        return Employee.builder()
                .id(request.getId())
                .name(request.getName())
                .department(request.getDepartment())
                .salary(request.getSalary())
                .email(request.getEmail())
                .build();
    }
}
