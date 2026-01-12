package com.reliaquest.api.service;

import com.reliaquest.api.model.Employee;
import com.reliaquest.api.model.response.EmployeeListClientResponse;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.doReturn;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceTest {

    @Spy
    @InjectMocks
    private EmployeeService employeeService;

    @Test
    void testGetEmployeesByNameSearchSuccess() {
        Employee emp1 = new Employee(); emp1.setName("Alice Smith");
        Employee emp2 = new Employee(); emp2.setName("Bob Jones");
        Employee emp3 = new Employee(); emp3.setName("Charlie Smith");

        List<Employee> mockData = List.of(emp1, emp2, emp3);
        EmployeeListClientResponse mockResponse = new EmployeeListClientResponse();
        mockResponse.setData(mockData);

        doReturn(mockData).when(employeeService).fetchEmployeesFromBackend();

        List<Employee> result = employeeService.getEmployeesByNameSearch("smith");

        assertEquals(2, result.size(), "Should find two employees with 'Smith'");
        assertTrue(result.stream().allMatch(e -> e.getName().contains("Smith")));
    }

    @Test
    void testGetEmployeesByNameSearchNoMatches() {
        Employee emp1 = new Employee(); emp1.setName(null);
        Employee emp2 = new Employee(); emp2.setName("Alice");
        List<Employee> mockData = List.of(emp1, emp2);

        doReturn(mockData).when(employeeService).fetchEmployeesFromBackend();

        List<Employee> result = employeeService.getEmployeesByNameSearch("Zack");

        assertTrue(result.isEmpty(), "Result should be empty if no match found");
        assertDoesNotThrow(() -> employeeService.getEmployeesByNameSearch("Alice"),
                "Null name in list should not throw NullPointerException");
    }
}
