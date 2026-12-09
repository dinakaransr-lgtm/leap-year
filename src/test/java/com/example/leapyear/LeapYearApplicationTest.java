package com.example.leapyear;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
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
        check("", "Please enter a valid whole-number year.");
        check("2147483648", "Please enter a valid whole-number year.");
    }

    @Test
    void repeatsGreetingBeforeEachPrompt() throws Exception {
        var originalIn = System.in;
        var originalOut = System.out;
        var output = new ByteArrayOutputStream();
        try {
            System.setOut(new PrintStream(output, true, StandardCharsets.UTF_8));
            var runner = new LeapYearApplication().checkYear();
            System.setIn(new ByteArrayInputStream("2024".getBytes(StandardCharsets.UTF_8)));
            runner.run();
            System.setIn(new ByteArrayInputStream("2023".getBytes(StandardCharsets.UTF_8)));
            runner.run();
            String newline = System.lineSeparator();
            assertEquals("Hello World" + newline + "Enter a year: 2024 is a leap year." + newline
                    + "Hello World" + newline + "Enter a year: 2023 is not a leap year." + newline,
                    output.toString(StandardCharsets.UTF_8));
        } finally {
            System.setIn(originalIn);
            System.setOut(originalOut);
        }
    }

    @Test
    void printsGreetingAndPromptBeforeReadingInput() throws Exception {
        var originalIn = System.in;
        var originalOut = System.out;
        var output = new ByteArrayOutputStream();
        boolean[] inputRead = {false};
        try {
            System.setOut(new PrintStream(output, true, StandardCharsets.UTF_8));
            System.setIn(new ByteArrayInputStream("2024".getBytes(StandardCharsets.UTF_8)) {
                @Override
                public synchronized int read(byte[] bytes, int offset, int length) {
                    if (!inputRead[0]) {
                        assertEquals("Hello World" + System.lineSeparator() + "Enter a year: ",
                                output.toString(StandardCharsets.UTF_8));
                        inputRead[0] = true;
                    }
                    return super.read(bytes, offset, length);
                }
            });
            new LeapYearApplication().checkYear().run();
            assertTrue(inputRead[0]);
        } finally {
            System.setIn(originalIn);
            System.setOut(originalOut);
        }
    }

    private void check(String input, String expected) throws Exception {
        var originalIn = System.in;
        var originalOut = System.out;
        var output = new ByteArrayOutputStream();
        try {
            System.setIn(new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8)));
            System.setOut(new PrintStream(output, true, StandardCharsets.UTF_8));
            new LeapYearApplication().checkYear().run();
            assertEquals("Hello World" + System.lineSeparator() + "Enter a year: " + expected
                    + System.lineSeparator(), output.toString(StandardCharsets.UTF_8));
        } finally {
            System.setIn(originalIn);
            System.setOut(originalOut);
        }
    }
}
