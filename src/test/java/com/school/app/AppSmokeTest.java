package com.school.app;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

import org.junit.jupiter.api.Test;

class AppSmokeTest {

    @Test
    void main_runs_without_errors(){
        assertDoesNotThrow(() -> App.main(new String[]{}));
    }
}
