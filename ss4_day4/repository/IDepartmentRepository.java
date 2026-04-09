package ss4_day4.repository;

import ss4_day4.model.Department;
import java.util.List;
import java.util.Optional;

public interface IDepartmentRepository {
    List<Department> findAll();
    Optional<Department> findById(Long id);
    Department save(Department department);
    void delete(Long id);
}
