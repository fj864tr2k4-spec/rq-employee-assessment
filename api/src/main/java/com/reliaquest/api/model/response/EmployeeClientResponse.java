package com.reliaquest.api.model.response;

import com.reliaquest.api.model.Employee;
import lombok.Data;

@Data
public class EmployeeClientResponse {
    private Employee data;
    private String status;
}
