package com.example.calculator;

import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "*")
public class CalculatorController {

    @GetMapping("/calculate")
    public String calculate(@RequestParam double num1,
                            @RequestParam double num2,
                            @RequestParam String op) {
        double result;
        switch (op) {
            case "add": result = num1 + num2; break;
            case "sub": result = num1 - num2; break;
            case "mul": result = num1 * num2; break;
            case "div":
                if (num2 == 0) return "Cannot divide by zero!";
                result = num1 / num2; break;
            default: return "Invalid operation";
        }
        return "Result: " + result;
    }
}
