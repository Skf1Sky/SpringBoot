package ss4_day2.ex3.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ss4_day2.ex3.exception.AppException;
import ss4_day2.ex3.exception.ErrorCode;
import ss4_day2.ex3.model.Department;
import ss4_day2.ex3.response.ApiResponse;
import ss4_day2.ex3.response.JsonResponse;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/departments")
public class DepartmentController {

    private final List<Department> departments = new ArrayList<>();
    private Long currentId = 1L;

    @GetMapping
    public ResponseEntity<ApiResponse<List<Department>>> getAll() {
        return JsonResponse.ok(departments);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Department>> getById(@PathVariable Long id) {
        Department department = departments.stream()
                .filter(d -> d.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new AppException(ErrorCode.DEPARTMENT_NOT_EXISTED));
        return JsonResponse.ok(department);
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Department>> create(@RequestBody Department department) {
        department.setId(currentId++);
        departments.add(department);
        return JsonResponse.created(department);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Department>> update(@PathVariable Long id, @RequestBody Department updatedDept) {
        for (Department d : departments) {
            if (d.getId().equals(id)) {
                d.setName(updatedDept.getName());
                return JsonResponse.ok(d);
            }
        }
        throw new AppException(ErrorCode.DEPARTMENT_NOT_EXISTED);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        boolean removed = departments.removeIf(d -> d.getId().equals(id));
        if (removed) {
            return JsonResponse.noContent();
        }
        throw new AppException(ErrorCode.DEPARTMENT_NOT_EXISTED);
    }
}
