package com.reliaquest.api.service;

import com.reliaquest.api.model.Employee;
import com.reliaquest.api.model.request.CreateEmployeeRequest;
import com.reliaquest.api.model.response.EmployeeClientResponse;
import com.reliaquest.api.model.response.EmployeeListClientResponse;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpRequest;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.client.ClientHttpResponse;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.server.ResponseStatusException;

@Slf4j
@Service
public class EmployeeService {

    private final RestClient employeeClient;

    @Autowired
    public EmployeeService(RestClient employeeClient) {
        this.employeeClient = employeeClient;
    }

    public List<Employee> getAllEmployees() {
        log.info("Fetching all employees from backend");
        return fetchEmployeesFromBackend();
    }

    public List<Employee> getEmployeesByNameSearch(String searchString) {
        log.info("Fetching employees matching name fragment: {}", searchString);
        List<Employee> employees = fetchEmployeesFromBackend();

        return employees.stream()
                .filter(e -> e.getName() != null && e.getName().toLowerCase().contains(searchString.toLowerCase()))
                .toList();
    }

    public Employee getEmployeeById(String id) {
        log.info("Fetching employee by ID: {}", id);

        return Objects.requireNonNull(employeeClient
                        .get()
                        .uri("/{id}", id)
                        .retrieve()
                        .onStatus(HttpStatusCode::isError, (this::handleError))
                        .body(EmployeeClientResponse.class))
                .getData();
    }

    public Integer getHighestSalaryOfEmployees() {
        log.info("Fetching highest salary of employees from backend");
        List<Employee> employees = fetchEmployeesFromBackend();

        if (employees.isEmpty()) {
            return 0;
        }

        return employees.stream()
                .map(Employee::getSalary)
                .max(Integer::compareTo)
                .orElse(0);
    }

    public List<String> getTopTenHighestEarningEmployeeNames() {
        log.info("Fetching top ten highest earning employees from backend");
        List<Employee> employees = fetchEmployeesFromBackend();

        return employees.stream()
                .sorted((e1, e2) -> Integer.compare(e2.getSalary(), e1.getSalary()))
                .limit(10)
                .map(Employee::getName)
                .toList();
    }

    public Employee createEmployee(CreateEmployeeRequest employee) {
        log.info("Creating new employee: {}", employee.getName());

        return Objects.requireNonNull(employeeClient
                .post()
                .body(employee)
                .retrieve()
                .onStatus(HttpStatusCode::isError, (this::handleError))
                .body(EmployeeClientResponse.class)).getData();
    }

    public String deleteEmployeeById(String id) {
        log.info("Deleting employee by ID: {}", id);
        String name = getEmployeeById(id).getName();

        employeeClient
                .method(HttpMethod.DELETE)
                .body(Map.of("name", name))
                .retrieve()
                .onStatus(HttpStatusCode::isError, (this::handleError))
                .toBodilessEntity();

        return name;
    }

    List<Employee> fetchEmployeesFromBackend() {
        EmployeeListClientResponse response = employeeClient
                .get()
                .retrieve()
                .onStatus(HttpStatusCode::isError, (this::handleError))
                .body(EmployeeListClientResponse.class);

        if (response == null || response.getData() == null) {
            log.warn("Received null response or data from backend");
            return Collections.emptyList();
        }

        return response.getData();
    }

    private void handleError(HttpRequest request, ClientHttpResponse response) throws IOException {
        HttpStatusCode status = response.getStatusCode();

        if (status.is4xxClientError()) {
            log.warn("Backend CLIENT error: {} {}", status.value(), status);
            throw new ResponseStatusException(status, "Client error occurred while fetching employees");
        } else {
            log.error("Backend SERVER error: {} {}", status.value(), status);
            throw new ResponseStatusException(status, "Server error occurred while fetching employees");
        }
    }
}
