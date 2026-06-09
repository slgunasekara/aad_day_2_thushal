package com.ijse.aad_75.service.impl;

import com.ijse.aad_75.dto.DepartmentDTO;
import com.ijse.aad_75.dto.request.UpdateDepartmentDTO;
import com.ijse.aad_75.entity.Department;
import com.ijse.aad_75.repository.DepartmentRepository;
import com.ijse.aad_75.service.DepartmentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


@Service
@RequiredArgsConstructor
@Slf4j
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentRepository departmentRepository;

    @Override
    public void saveDepartment(DepartmentDTO departmentDTO) {
        try {
            log.info(" <=== Execute Save Department Method ==> ");

            Department department = new Department();

            department.setDepartment_Name(departmentDTO.getDepartment_Name());
            department.setDepartment_Location(departmentDTO.getDepartment_Location());

            departmentRepository.save(department);

        } catch (Exception e) {
            log.error(" <=== Error Occurred When Saving ==> ", e);
        }
    }

    @Override
    public List<DepartmentDTO> getAllDepartment() {
        List<DepartmentDTO> departmentDTOS = new ArrayList<>();

        try {
            log.info(" <=== Execute Get All Department Method ==> ");

            List<Department> departments = departmentRepository.findAll();

            for (Department department : departments) {
                DepartmentDTO departmentDTO = new DepartmentDTO();
                departmentDTO.setDepartment_Id(department.getDepartment_Id());
                departmentDTO.setDepartment_Name(department.getDepartment_Name());
                departmentDTO.setDepartment_Location(department.getDepartment_Location());

                departmentDTOS.add(departmentDTO);
            }

            log.info(" <=== Returning Department DTO's ==> ");

        } catch (Exception e) {
            log.error(" <=== Error Occurred When Getting All Department ==> ", e);
        }
        return departmentDTOS;
    }

    @Override
    public DepartmentDTO getDepartmentDetails(long departmentId) {
        log.info(" <=== Execute Get Department Details Method ==> ",departmentId);

        try {

            Optional<Department> byId = departmentRepository.findById(departmentId);

            if (byId.isEmpty())
                throw new RuntimeException("Sorry, Department Not Found!");

            Department department = byId.get();

            DepartmentDTO responseData = new DepartmentDTO(department.getDepartment_Id(), department.getDepartment_Name(),
                    department.getDepartment_Location());

            return responseData;

        } catch (Exception e) {
            log.error(" <=== Error Occurred When Getting Department Details ==> ", e);
            throw e;
        }
    }

    @Override
    public void updateDepartment(DepartmentDTO departmentDTO) {
        log.info(" <=== Execute Update Department Method ==> ");

        try {

            Optional<Department> optionalDepartment = departmentRepository.findById(departmentDTO.getDepartment_Id());

            if (optionalDepartment.isEmpty())
                throw new RuntimeException("Sorry, Department Not Found!");

            Department department = optionalDepartment.get();

            department.setDepartment_Name(departmentDTO.getDepartment_Name());
            department.setDepartment_Location(departmentDTO.getDepartment_Location());

            departmentRepository.save(department);

        } catch (Exception e) {
            log.error(" <=== Error Occurred When Updating ==> ", e);
            throw e;
        }
    }

    @Override
    public void updateDepartmentLocation(UpdateDepartmentDTO updateDepartmentDTO) {
        log.info(" <=== Execute Update Department Location Method ==> ");

        try {

            Optional<Department> departmentOptional = departmentRepository.findById(updateDepartmentDTO.getDepartment_Id());

            if (departmentOptional.isEmpty())
                throw new RuntimeException("Sorry, Department Not Found!");

            Department department = departmentOptional.get();

            department.setDepartment_Location(updateDepartmentDTO.getDepartment_Location());

            departmentRepository.save(department);

        } catch (Exception e) {
            log.error(" <=== Error Occurred When Updating ==> ", e);
            throw e;
        }
    }

    @Override
    public List<DepartmentDTO> getFilterDepartments(String department_Name, String department_Location) {
        log.info(" <=== Execute Get Filtered Department Method ==> ",department_Name);

        try {

            // When we use filtering =, We won't check front end for null value
            // Because this is not affect only for 'Department Name'
            // If we use to check this, then we won't get any result
            List<DepartmentDTO> departmentDTOS = new ArrayList<>();
            List<Department> departments = departmentRepository.filterDepartments(department_Name, department_Location);

            for (Department department : departments) {
                DepartmentDTO departmentDTO = new DepartmentDTO(
                        department.getDepartment_Id(),
                        department.getDepartment_Name(),
                        department.getDepartment_Location()
                );

                departmentDTOS.add(departmentDTO);

            }

            return departmentDTOS;

        } catch (Exception e) {
            log.error(" <=== Error Occurred When Getting Filtered Department ==> ", e);
            throw e;
        }
    }

    @Override
    public List<DepartmentDTO> getFilterLocationsOfDepartments(String department_Location) {
        log.info(" <=== Execute Get Filtered Department Location Method ==> ",department_Location);

        try {

            List<DepartmentDTO> departmentDTOS = new ArrayList<>();
            List<Department> departmentByDepartmentLocation = departmentRepository.findByDepartmentLocation(department_Location);

            for (Department department : departmentByDepartmentLocation) {
                DepartmentDTO departmentDTO = new DepartmentDTO(department.getDepartment_Id(),
                        department.getDepartment_Name(),
                        department.getDepartment_Location());

                departmentDTOS.add(departmentDTO);
            }

            return departmentDTOS;

        } catch (Exception e) {
            log.error(" <=== Error Occurred When Getting Filtered Department Location ==> ", e);
            throw e;
        }
    }
}
