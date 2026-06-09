package com.ijse.aad_75.dto.request;

import lombok.Data;

@Data
public class UpdateEmployeeAddress {
    private long employeeId;
    private String address;
}
