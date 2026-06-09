package com.ijse.aad_75.service.impl;

import com.ijse.aad_75.dto.StudentDTO;
import com.ijse.aad_75.entity.Student;
import com.ijse.aad_75.repository.StudentRepository;
import com.ijse.aad_75.service.StudentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;

    @Override
    public void saveStudent(StudentDTO studentDTO) {

        try {

            log.info("Saving student method run...!");

            if (studentDTO.getFirstName() == null || studentDTO.getLastName() == null ||
                    studentDTO.getEmail() == null || studentDTO.getAddress() == null ||
                    studentDTO.getPhone() == null)
                throw new Exception("All fields are mandatory!");

            Student student = new Student();

            student.setFirstName(studentDTO.getFirstName());
            student.setLastName(studentDTO.getLastName());
            student.setEmail(studentDTO.getEmail());
            student.setAddress(studentDTO.getAddress());
            student.setPhone(studentDTO.getPhone());

            studentRepository.save(student);

        } catch (Exception e) {
            log.error(" Error in StudentServiceImpl saveStudent ");
        }

    }

    @Override
    public List<StudentDTO> getAllStudents() {
        List <StudentDTO> studentDTOList = new ArrayList<>();
        try {

            log.info("Getting all students method run...");

            List<Student> studentList = studentRepository.findAll();

            for (Student student : studentList) {
                StudentDTO studentDTO = new StudentDTO();

                studentDTO.setStudentId(student.getStudentId());
                studentDTO.setFirstName(student.getFirstName());
                studentDTO.setLastName(student.getLastName());
                studentDTO.setEmail(student.getEmail());
                studentDTO.setAddress(student.getAddress());
                studentDTO.setPhone(student.getPhone());

                studentDTOList.add(studentDTO);
            }

            log.info("All students successfully retrieved!");

        } catch (Exception e) {
            log.error(" Error in StudentServiceImpl getAllStudents ");
        }
        return studentDTOList;
    }

    @Override
    public StudentDTO getStudentDetails(long studentId) {
        try {
            log.info("Getting student details method run...");

            Optional<Student> optionalStudent = studentRepository.findById(studentId);

            if (optionalStudent.isEmpty())
                throw new RuntimeException("Sorry, Student Not Found!");

            Student student = optionalStudent.get();

            StudentDTO studentDTO = new StudentDTO(student.getStudentId(), student.getFirstName(),student.getLastName(),
                    student.getEmail(), student.getAddress(), student.getPhone());

            return studentDTO;

        } catch (Exception e) {
            log.error(" Error in StudentServiceImpl getStudentDetails ",e);
            throw e;
        }
    }
}
