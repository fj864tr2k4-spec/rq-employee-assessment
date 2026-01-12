package com.reliaquest.api.model.response;

import com.reliaquest.api.model.Employee;
import java.util.List;
import lombok.Data;

@Data
public class EmployeeListClientResponse {
    private List<Employee> data;
    private String status;
}
