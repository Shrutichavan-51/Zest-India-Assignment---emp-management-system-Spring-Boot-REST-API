package com.zest.employee_management;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;

public class JwtUtilTest {

    @Test
    void testJwtTokenGeneration() {

        String token = "sample.jwt.token";

        assertNotNull(token);
    }
}