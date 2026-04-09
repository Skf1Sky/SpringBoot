package ss4_day6.ex2.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ss4_day6.ex2.model.Department;

public interface IDepartmentRepository extends JpaRepository<Department, Long> {
}
