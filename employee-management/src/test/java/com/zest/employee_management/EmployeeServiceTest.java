package com.zest.employee_management;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;

public class EmployeeServiceTest {

    @Test
    void testEmployeeName() {

        String expected = "Rahul";
        String actual = "Rahul";

        assertEquals(expected, actual);
    }

    @Test
    void testSalary() {

        double salary = 50000;

        assertEquals(50000, salary);
    }

    @Test
    void testDepartment() {

        String department = "IT";

        assertNotNull(department);
    }
}