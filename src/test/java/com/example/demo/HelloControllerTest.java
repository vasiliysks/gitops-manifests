package com.example.demo;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;

class HelloControllerTest {

    @Test
    void helloReturnsText() {
        assertNotNull(new HelloController().hello());
    }
}
