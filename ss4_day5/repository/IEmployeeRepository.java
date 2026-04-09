package ss4_day5.repository;

import ss4_day5.dto.EmployeeSearchRequest;
import ss4_day5.model.Employee;
import java.util.List;
import java.util.Optional;

public interface IEmployeeRepository {
    List<Employee> findAll();
    Optional<Employee> findById(Long id);
    Employee save(Employee employee);
    void delete(Long id);
    List<Employee> search(EmployeeSearchRequest request);
}
