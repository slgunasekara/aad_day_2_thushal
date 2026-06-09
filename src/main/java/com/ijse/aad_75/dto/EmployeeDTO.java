package com.ijse.aad_75.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeDTO {

    private long employeeId;
    private String firstName;
    private String lastName;
    private String address;
    private LocalDateTime joinedData;
}
