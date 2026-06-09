package com.ijse.aad_75.service.impl;

import com.ijse.aad_75.dto.EmployeeDTO;
import com.ijse.aad_75.dto.request.UpdateDepartmentDTO;
import com.ijse.aad_75.dto.request.UpdateEmployeeAddress;
import com.ijse.aad_75.entity.Employee;
import com.ijse.aad_75.enumeration.EmployeeStatus;
import com.ijse.aad_75.repository.EmployeeRepository;
import com.ijse.aad_75.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j // HW - Log4j2 - Logging (Best Practice)
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;

    @Override
    public void saveEmployee(EmployeeDTO employeeDTO) {
        try { // Best Practice - Try Catch Block

            log.info(" <=== Execute Save Employee Method ==> ");

            Employee employee = new Employee();
            employee.setFirstName(employeeDTO.getFirstName());
            employee.setLastName(employeeDTO.getLastName());
            employee.setAddress(employeeDTO.getAddress());
            employee.setJoinedData(LocalDateTime.now());

            employeeRepository.save(employee);

        }catch (Exception e) {
            log.error(" <=== Error Occurred When Saving ==> ", e);
        }

    }

    @Override
    public List<EmployeeDTO> getAllEmployees() {
        List<EmployeeDTO> employeeDTOS = new ArrayList<>();

        try {

            log.info(" <=== Execute Get All Employees Method ==> ");


            List<Employee> employees = employeeRepository.findAll();

            // fori to understand which index right now
            // foreach to understand each element, No need to know index(place)

            for (Employee employee : employees) {
                EmployeeDTO dto = new EmployeeDTO();

                dto.setEmployeeId(employee.getEmployeeId());
                dto.setFirstName(employee.getFirstName());
                dto.setLastName(employee.getLastName());
                dto.setAddress(employee.getAddress());
                dto.setJoinedData(employee.getJoinedData());

                employeeDTOS.add(dto);
            }

            log.info(" <=== Returning Employee DTO's ==> ");



        } catch (Exception e) {
            log.error(" <=== Error Occurred When Getting All Employees ==> ", e);
        }
        return employeeDTOS;
    }

    @Override
    public EmployeeDTO getEmployeeDetails(long employeeId) {
        log.info(" <=== Execute Get Employee Details Method ==> ",employeeId);

        try {

            Optional<Employee> byId = employeeRepository.findById(employeeId);

            if (byId.isEmpty())
                throw new RuntimeException("Sorry, Employee Not Found!");

            Employee employee = byId.get();

            EmployeeDTO responseData = new EmployeeDTO(employee.getEmployeeId(), employee.getFirstName(),
                    employee.getLastName(), employee.getAddress(), employee.getJoinedData());

            return responseData;

        } catch (Exception e) {
            log.error(" <=== Error Occurred When Getting Employee Details ==> ", e);
            throw e;
        }
    }

    @Override
    public void updateEmployee(EmployeeDTO employeeDTO) {
        log.info(" <=== Execute Update Employee Method ==> ");

        try {

            Optional<Employee> employeeOptional = employeeRepository.findById(employeeDTO.getEmployeeId());

            if (employeeOptional.isEmpty())
                throw new RuntimeException("Sorry, Employee Not Found!");

            Employee employee = employeeOptional.get();

            employee.setFirstName(employeeDTO.getFirstName());
            employee.setLastName(employeeDTO.getLastName());
            employee.setAddress(employeeDTO.getAddress());
            employee.setJoinedData(LocalDateTime.now());

            employeeRepository.save(employee);

        } catch (Exception e) {
            log.error(" <=== Error Occurred When Updating ==> ", e);
            throw e;
        }
    }

    @Override
    public void updateEmployeeAddress(UpdateEmployeeAddress updateEmployeeAddress) {
        log.info(" <=== Execute Update Employee Address Method ==> ");

        try {

            Optional<Employee> optionalEmployee = employeeRepository.findById(updateEmployeeAddress.getEmployeeId());

            if (optionalEmployee.isEmpty())
                throw new RuntimeException("Sorry, Employee Not Found!");

            Employee employee = optionalEmployee.get();

            employee.setAddress(updateEmployeeAddress.getAddress());

            employeeRepository.save(employee);

        } catch (Exception e) {
            log.error(" <=== Error Occurred When Updating ==> ", e);
            throw e;
        }

    }

    @Override
    public void updateEmployeeStatus(long employeeId) {
        log.info(" <=== Execute Update Employee Status Method ==> ",employeeId);

        try {
            Optional<Employee> optionalEmployee = employeeRepository.findById(employeeId);

            if (optionalEmployee.isEmpty())
                throw new RuntimeException("Sorry, Employee Not Found!");

            Employee employee = optionalEmployee.get();

            employee.setEmployeeStatus(EmployeeStatus.INACTIVE);

            employeeRepository.save(employee);

        } catch (Exception e) {
            log.error(" <=== Error Occurred When Updating ==> ", e);
            throw e;
        }
    }
}
