package com.ijse.aad_75.constant;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CommonResponse {

    private int status; // API Data Success Or Not - (0 - Not Success, 1 - Success)
    private Object body; // Hold Response Data
    private String message;

    public CommonResponse(int status, String message) {
        this.status = status;
        this.message = message;
    }
}
