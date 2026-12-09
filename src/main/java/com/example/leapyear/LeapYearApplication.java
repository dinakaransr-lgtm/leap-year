package com.example.leapyear;

import java.time.Year;
import java.util.Scanner;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class LeapYearApplication {
    public static void main(String[] args) {
        SpringApplication.run(LeapYearApplication.class, args);
    }

    @Bean
    CommandLineRunner checkYear() {
        return args -> {
            Scanner scanner = new Scanner(System.in);
            System.out.println("Hello World");
            System.out.print("Enter a year: ");
            if (!scanner.hasNextInt()) {
                System.out.println("Please enter a valid whole-number year.");
                return;
            }
            int year = scanner.nextInt();
            System.out.println(year + (year % 400 == 0 || (year % 4 == 0 && year % 100 != 0) ? " is a leap year." : " is not a leap year."));
        };
    }
}
