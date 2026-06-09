package com.ijse.aad_75.repository;

import com.ijse.aad_75.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
}
