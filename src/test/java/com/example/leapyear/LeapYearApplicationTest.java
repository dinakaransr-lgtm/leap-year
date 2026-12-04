package com.example.leapyear;

import static org.junit.jupiter.api.Assertions.assertEquals;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;

class LeapYearApplicationTest {
    @Test
    void checksCenturyAndOrdinaryYearsAndRejectsInvalidInput() throws Exception {
        check("2000", "2000 is a leap year.");
        check("1900", "1900 is not a leap year.");
        check("2024", "2024 is a leap year.");
        check("2023", "2023 is not a leap year.");
        check("abc", "Please enter a valid whole-number year.");
    }

    private void check(String input, String expected) throws Exception {
        var originalIn = System.in;
        var originalOut = System.out;
        var output = new ByteArrayOutputStream();
        try {
            System.setIn(new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8)));
            System.setOut(new PrintStream(output, true, StandardCharsets.UTF_8));
            new LeapYearApplication().checkYear().run();
            assertEquals("Enter a year: " + expected + System.lineSeparator(), output.toString(StandardCharsets.UTF_8));
        } finally {
            System.setIn(originalIn);
            System.setOut(originalOut);
        }
    }
}
