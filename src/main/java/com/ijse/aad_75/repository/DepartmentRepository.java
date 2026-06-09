package com.ijse.aad_75.repository;

import com.ijse.aad_75.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface DepartmentRepository extends JpaRepository<Department, Long> {

    // We should asign parameters acording to the 'Like' condition
    @Query(value = "SELECT * FROM department WHERE (?1 IS NULL OR department_name LIKE %?1%) AND (?2 IS NULL OR department_location LIKE %?2%)", nativeQuery = true)
    List<Department> filterDepartments(String departmentName, String departmentLocation);

    @Query (value = "SELECT * FROM department WHERE department_location LIKE %?1%", nativeQuery = true)
    List<Department> findByDepartmentLocation(String department_Location);
}
