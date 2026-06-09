package com.ijse.aad_75.controller;

import com.ijse.aad_75.constant.CommonResponse;
import com.ijse.aad_75.dto.StudentDTO;
import com.ijse.aad_75.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import static com.ijse.aad_75.constant.ResponseCode.OPERATION_SUCCESS;
import static com.ijse.aad_75.constant.ResponseMessage.SUCCESS;


@RestController
@RequestMapping(value = "v1/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    @PostMapping (produces = MediaType.APPLICATION_JSON_VALUE)
    public CommonResponse saveStudent(@RequestBody StudentDTO studentDTO) {
        studentService.saveStudent(studentDTO);
        return new CommonResponse(OPERATION_SUCCESS, SUCCESS);
    }

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public CommonResponse getAllStudents () {
        return new CommonResponse(OPERATION_SUCCESS, studentService.getAllStudents(), SUCCESS);
    }

    @GetMapping(value = "/{studentId}", produces = MediaType.APPLICATION_JSON_VALUE)
    public CommonResponse getStudentDetails (@PathVariable long studentId) {

        StudentDTO studentDetails = studentService.getStudentDetails(studentId);

        return new CommonResponse(OPERATION_SUCCESS, studentDetails, SUCCESS);
    }
}
