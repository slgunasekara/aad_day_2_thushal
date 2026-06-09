package com.ijse.aad_75.controller;

import com.ijse.aad_75.constant.CommonResponse;
import com.ijse.aad_75.dto.DepartmentDTO;
import com.ijse.aad_75.dto.request.UpdateDepartmentDTO;
import com.ijse.aad_75.service.DepartmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.ijse.aad_75.constant.ResponseCode.OPERATION_SUCCESS;
import static com.ijse.aad_75.constant.ResponseMessage.SUCCESS;


@RestController
@RequestMapping(value = "/v1/departments")
@RequiredArgsConstructor
public class DepartmentController {

    private final DepartmentService departmentService;

    @PostMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public String saveDepartment(@RequestBody DepartmentDTO departmentDTO) {
        departmentService.saveDepartment(departmentDTO);
        return "Employee Has Been Saved Successfully...";
    }

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public List<DepartmentDTO> getAllDepartment(){
        return departmentService.getAllDepartment();
    }

    @GetMapping(value = "/{department_Id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public CommonResponse getAllDepartmentDetails (@PathVariable long department_Id) {
        DepartmentDTO departmentDetails = departmentService.getDepartmentDetails(department_Id);

        return new CommonResponse(OPERATION_SUCCESS,departmentDetails,SUCCESS);
    }

    @PutMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public CommonResponse updateDepartment(@RequestBody DepartmentDTO departmentDTO) {
        departmentService.updateDepartment(departmentDTO);
        return new CommonResponse(OPERATION_SUCCESS,SUCCESS);
    }

    @PatchMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public CommonResponse updateLocation(@RequestBody UpdateDepartmentDTO updateDepartmentDTO) {
        departmentService.updateDepartmentLocation(updateDepartmentDTO);
        return new CommonResponse(OPERATION_SUCCESS,SUCCESS);
    }

    // value - name of the parameter we use in the front end (Request Parameter) (Key)
    // required = false - if we don't want to check the null value
    // required = true - if we want to check the null value (default value)
    @GetMapping(value = "/filter",produces = MediaType.APPLICATION_JSON_VALUE)
    public CommonResponse filterDepartment(@RequestParam(value = "departmentName", required = false)
                                               String departmentName, @RequestParam(value = "departmentLocation",
            required = false) String departmentLocation) {
        List<DepartmentDTO> filterDepartments = departmentService.getFilterDepartments(departmentName, departmentLocation);
        return new CommonResponse(OPERATION_SUCCESS, filterDepartments, SUCCESS);
    }

    @GetMapping(value = "/filterLocation",produces = MediaType.APPLICATION_JSON_VALUE)
    public CommonResponse filterDepartmentLocation(@RequestParam(value = "departmentLocation", required = false) String departmentLocation) {
        List<DepartmentDTO> filterDepartments = departmentService.getFilterLocationsOfDepartments(departmentLocation);
        return new CommonResponse(OPERATION_SUCCESS, filterDepartments, SUCCESS);
    }
}
