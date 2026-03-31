package ss4_day1.employees;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    private final List<Employee> employees = new ArrayList<>();
    private Long currentId = 1L;

    @GetMapping
    public List<Employee> getAll() {
        return employees;
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        return employees.stream()
                .filter(e -> e.getId().equals(id))
                .findFirst()
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(404).body("Employee not found"));
    }

    @PostMapping
    public Employee create(@RequestBody Employee employee) {
        employee.setId(currentId++);
        employees.add(employee);
        return employee;
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody Employee updatedEmployee) {
        for (Employee e : employees) {
            if (e.getId().equals(id)) {
                e.setName(updatedEmployee.getName());
                e.setDob(updatedEmployee.getDob());
                e.setGender(updatedEmployee.getGender());
                e.setSalary(updatedEmployee.getSalary());
                e.setPhone(updatedEmployee.getPhone());
                return ResponseEntity.ok(e);
            }
        }
        return ResponseEntity.status(404).body("Employee not found");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        boolean removed = employees.removeIf(e -> e.getId().equals(id));
        if (removed) {
            return ResponseEntity.ok("Deleted successfully");
        }
        return ResponseEntity.status(404).body("Employee not found");
    }
}
