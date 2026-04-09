package ss4_day5.service;

import ss4_day5.model.Department;
import java.util.List;

public interface DepartmentService {
    List<Department> getAll();
    Department getById(Long id);
    Department create(Department department);
    Department update(Long id, Department department);
    void delete(Long id);
}
