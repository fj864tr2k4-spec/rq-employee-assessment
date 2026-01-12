package com.reliaquest.api.controller;

import static com.reliaquest.api.constant.EmployeeConstants.EMPLOYEE_API_BASE_PATH;

import com.reliaquest.api.model.Employee;
import com.reliaquest.api.model.request.CreateEmployeeRequest;
import com.reliaquest.api.service.EmployeeService;
import jakarta.validation.Valid;
import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping(EMPLOYEE_API_BASE_PATH)
public class EmployeeControllerImpl implements IEmployeeController<Employee, CreateEmployeeRequest> {

    private final EmployeeService employeeService;

    @Autowired
    public EmployeeControllerImpl(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @Override
    public ResponseEntity<List<Employee>> getAllEmployees() {
        log.info("Request received: Get all employees");
        List<Employee> employees = employeeService.getAllEmployees();
        return ResponseEntity.ok(employees);
    }

    @Override
    public ResponseEntity<List<Employee>> getEmployeesByNameSearch(String searchString) {
        log.info("Request received: Search employees by name fragment [{}]", searchString);
        List<Employee> results = employeeService.getEmployeesByNameSearch(searchString);
        return ResponseEntity.ok(results);
    }

    @Override
    public ResponseEntity<Employee> getEmployeeById(String id) {
        log.info("Request received: Get employee by ID: {}", id);
        Employee employee = employeeService.getEmployeeById(id);
        return ResponseEntity.ok(employee);
    }

    @Override
    public ResponseEntity<Integer> getHighestSalaryOfEmployees() {
        log.info("Request received: Get highest salary value");
        Integer highestSalary = employeeService.getHighestSalaryOfEmployees();
        return ResponseEntity.ok(highestSalary);
    }

    @Override
    public ResponseEntity<List<String>> getTopTenHighestEarningEmployeeNames() {
        log.info("Request received: Get top ten highest earning employees");
        List<String> employees = employeeService.getTopTenHighestEarningEmployeeNames();
        return ResponseEntity.ok(employees);
    }

    @Override
    public ResponseEntity<Employee> createEmployee(@Valid @RequestBody CreateEmployeeRequest employee) {
        log.info("Request received: Create new employee [{}]", employee.getName());
        Employee createdEmployee = employeeService.createEmployee(employee);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdEmployee);
    }

    @Override
    public ResponseEntity<String> deleteEmployeeById(String id) {
        log.info("Request received: Delete employee by ID [{}]", id);
        String deletedName = employeeService.deleteEmployeeById(id);
        return ResponseEntity.ok(deletedName);
    }
}
