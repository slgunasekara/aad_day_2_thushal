package com.ijse.aad_75.service;

import com.ijse.aad_75.dto.EmployeeDTO;
import com.ijse.aad_75.dto.request.UpdateEmployeeAddress;

import java.util.List;

public interface EmployeeService {

    void saveEmployee(EmployeeDTO employeeDTO);

    List<EmployeeDTO> getAllEmployees();

    EmployeeDTO getEmployeeDetails(long employeeId);

    void updateEmployee(EmployeeDTO employeeDTO);

    void updateEmployeeAddress(UpdateEmployeeAddress updateEmployeeAddress);

    void updateEmployeeStatus(long employeeId);
}
