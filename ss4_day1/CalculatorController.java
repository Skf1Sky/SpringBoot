package ss4_day1;



import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CalculatorController {

    @GetMapping("/calculator")
    public ResponseEntity<?> calculate(
            @RequestParam String firstNumber,
            @RequestParam String secondNumber,
            @RequestParam String operator) {

        double a;
        double b;

        try {
            a = Double.parseDouble(firstNumber);
            b = Double.parseDouble(secondNumber);
        } catch (NumberFormatException e) {
            return ResponseEntity.badRequest().body("Invalid number format.");
        }

        switch (operator) {
            case "+":
                return ResponseEntity.ok(a + b);
            case "-":
                return ResponseEntity.ok(a - b);
            case "*":
                return ResponseEntity.ok(a * b);
            case "/":
                if (b == 0) {
                    return ResponseEntity.badRequest()
                            .body("Division by zero is not allowed.");
                }
                return ResponseEntity.ok(a / b);
            default:
                return ResponseEntity.badRequest()
                        .body("Invalid operator.");
        }
    }
}