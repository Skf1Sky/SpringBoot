package ss4_day2.ex2.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ss4_day2.ex2.exception.AppException;
import ss4_day2.ex2.exception.ErrorCode;
import ss4_day2.ex2.model.Employee;
import ss4_day2.ex2.response.ApiResponse;
import ss4_day2.ex2.response.JsonResponse;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    private final List<Employee> employees = new ArrayList<>();
    private Long currentId = 1L;

    @GetMapping
    public ResponseEntity<ApiResponse<List<Employee>>> getAll() {
        return JsonResponse.ok(employees);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Employee>> getById(@PathVariable Long id) {
        Employee employee = employees.stream()
                .filter(e -> e.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new AppException(ErrorCode.EMPLOYEE_NOT_FOUND));
        return JsonResponse.ok(employee);
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Employee>> create(@RequestBody Employee employee) {
        employee.setId(currentId++);
        employees.add(employee);
        return JsonResponse.created(employee);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Employee>> update(@PathVariable Long id, @RequestBody Employee updatedEmployee) {
        for (Employee e : employees) {
            if (e.getId().equals(id)) {
                e.setName(updatedEmployee.getName());
                e.setDob(updatedEmployee.getDob());
                e.setGender(updatedEmployee.getGender());
                e.setSalary(updatedEmployee.getSalary());
                e.setPhone(updatedEmployee.getPhone());
                return JsonResponse.ok(e);
            }
        }
        throw new AppException(ErrorCode.EMPLOYEE_NOT_FOUND);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        boolean removed = employees.removeIf(e -> e.getId().equals(id));
        if (removed) {
            return JsonResponse.noContent();
        }
        throw new AppException(ErrorCode.EMPLOYEE_NOT_FOUND);
    }
}
