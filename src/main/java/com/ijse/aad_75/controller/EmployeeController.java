package com.ijse.aad_75.controller;

import com.ijse.aad_75.constant.CommonResponse;
import com.ijse.aad_75.dto.EmployeeDTO;
import com.ijse.aad_75.dto.request.UpdateEmployeeAddress;
import com.ijse.aad_75.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.ijse.aad_75.constant.ResponseCode.OPERATION_SUCCESS;
import static com.ijse.aad_75.constant.ResponseMessage.SUCCESS;

@RestController // this class handles HTTP requests and returns data directly
@RequestMapping(value = "v1/employees")
@RequiredArgsConstructor // Constructor Injection Add Auto That Needed Classes
// IOC - Inversion of Control ()
// Request Methods - GET(Retrive), POST(Create Object Fully), PUT(To Update), DELETE, PATCH(Single Field Update)
public class EmployeeController {

    private final EmployeeService employeeService;

    @PostMapping(produces = MediaType.APPLICATION_JSON_VALUE) // HW - JSON Response - Returning JSON String
    public String saveEmployee(@RequestBody EmployeeDTO employeeDTO){ // RequestBody - automatically converts return values to JSON/XML
        employeeService.saveEmployee(employeeDTO);
        return "Employee Saved...!";
    }


    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public List<EmployeeDTO> getAllEmployees(){
        return employeeService.getAllEmployees();
    }

    // Path Variable (Unique ID should use to prevent ambiguity)
    // path variable annotation use to catch the unique id
    // opeartion success danna hethuwa
    @GetMapping(value = "/{employeeId}", produces = MediaType.APPLICATION_JSON_VALUE)
    public CommonResponse getEmployeeDetails(@PathVariable long employeeId){
        EmployeeDTO employeeDetails = employeeService.getEmployeeDetails(employeeId);

        return new CommonResponse (OPERATION_SUCCESS, employeeDetails, SUCCESS);
    }

    @PutMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public CommonResponse updateEmployee(@RequestBody EmployeeDTO employeeDTO){
        employeeService.updateEmployee(employeeDTO);
        return new CommonResponse (OPERATION_SUCCESS, SUCCESS);
    }

    @PatchMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public CommonResponse updateEmployeeAddress(@RequestBody UpdateEmployeeAddress updateEmployeeAddress){
        employeeService.updateEmployeeAddress(updateEmployeeAddress);
        return new CommonResponse (OPERATION_SUCCESS, SUCCESS);
    }

    @DeleteMapping(value = "/{employeeId}", produces = MediaType.APPLICATION_JSON_VALUE)
    public CommonResponse updateEmployeeStatus(@PathVariable long employeeId){
        employeeService.updateEmployeeStatus(employeeId);
        return new CommonResponse (OPERATION_SUCCESS, SUCCESS);
    }
}
