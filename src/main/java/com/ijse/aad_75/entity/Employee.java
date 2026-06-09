package com.ijse.aad_75.entity;

// Entity Class Should Be Encapsulated

import com.ijse.aad_75.enumeration.EmployeeStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity // HW - Search Other All Annotations Usages
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // HM - Every Enum Value Usages
    private long employeeId;

    private String firstName;
    private String lastName;
    private String address;

    private LocalDateTime joinedData; // Date is not use anymore, Because it is deprecated

    @Enumerated(EnumType.STRING)
    private EmployeeStatus employeeStatus;

}
