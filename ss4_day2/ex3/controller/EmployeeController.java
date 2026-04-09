package ss4_day2.ex3.controller;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ss4_day2.ex3.exception.AppException;
import ss4_day2.ex3.exception.ErrorCode;
import ss4_day2.ex3.model.Employee;
import ss4_day2.ex3.model.Gender;
import ss4_day2.ex3.response.ApiResponse;
import ss4_day2.ex3.response.JsonResponse;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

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

    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<Employee>>> search(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dobFrom,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dobTo,
            @RequestParam(required = false) String gender,
            @RequestParam(required = false) String salaryRange,
            @RequestParam(required = false) String phone,
            @RequestParam(required = false) Long departmentId
    ) {
        List<Employee> result = employees.stream()
                .filter(e -> name == null || e.getName().toLowerCase().contains(name.toLowerCase()))
                .filter(e -> dobFrom == null || !e.getDob().isBefore(dobFrom))
                .filter(e -> dobTo == null || !e.getDob().isAfter(dobTo))
                .filter(e -> gender == null || e.getGender().name().equalsIgnoreCase(gender))
                .filter(e -> phone == null || e.getPhone().contains(phone))
                .filter(e -> departmentId == null || (e.getDepartmentId() != null && e.getDepartmentId().equals(departmentId)))
                .filter(e -> {
                    if (salaryRange == null) return true;
                    double salary = e.getSalary();
                    switch (salaryRange) {
                        case "lt5": return salary < 5000000; // Assuming unit is VND or simpler unit 5
                        case "5-10": return salary >= 5000000 && salary <= 10000000;
                        case "10-20": return salary >= 10000000 && salary <= 20000000;
                        case "gt20": return salary > 20000000;
                        case "lt5_simple": return salary < 5; // Handle case where unit is literal 5
                        case "5-10_simple": return salary >= 5 && salary <= 10;
                        case "10-20_simple": return salary >= 10 && salary <= 20;
                        case "gt20_simple": return salary > 20;
                        default: return true;
                    }
                })
                .collect(Collectors.toList());
        
        return JsonResponse.ok(result);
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
                e.setDepartmentId(updatedEmployee.getDepartmentId());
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
