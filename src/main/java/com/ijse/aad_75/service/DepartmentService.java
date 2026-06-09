package com.ijse.aad_75.service;

import com.ijse.aad_75.dto.DepartmentDTO;
import com.ijse.aad_75.dto.request.UpdateDepartmentDTO;

import java.util.List;

public interface DepartmentService {

    void saveDepartment(DepartmentDTO departmentDTO);

    List<DepartmentDTO> getAllDepartment();

    DepartmentDTO getDepartmentDetails(long departmentId);

    void updateDepartment(DepartmentDTO departmentDTO);

    void updateDepartmentLocation(UpdateDepartmentDTO updateDepartmentDTO);

    // Filteration Use 'List<DepartmentDTO>'
    List<DepartmentDTO> getFilterDepartments(String department_Name, String department_Location);

    List<DepartmentDTO> getFilterLocationsOfDepartments(String department_Location);
}
