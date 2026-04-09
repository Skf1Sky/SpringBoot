package ss4_day6.ex1.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ss4_day6.ex1.model.Department;

public interface IDepartmentRepository extends JpaRepository<Department, Long> {
}
