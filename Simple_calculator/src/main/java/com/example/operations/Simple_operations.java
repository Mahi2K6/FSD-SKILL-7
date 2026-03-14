package com.example.operations;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class Simple_operations {
	// Addition
    @GetMapping("/add")
    public double add(@RequestParam double a, @RequestParam double b) {
        return a + b;
    }

    // Subtraction
    @GetMapping("/sub")
    public double subtract(@RequestParam double a, @RequestParam double b) {
        return a - b;
    }

    // Multiplication
    @GetMapping("/mul")
    public double multiply(@RequestParam double a, @RequestParam double b) {
        return a * b;
    }

    // Division
    @GetMapping("/div")
    public String divide(@RequestParam double a, @RequestParam double b) {

        if (b == 0) {
            return "Cannot divide by zero";
        }
        return "Result: " + (a / b);
    }

}
