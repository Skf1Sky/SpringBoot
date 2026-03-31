package ss4_day3.repository;

import ss4_day3.model.Employee;
import ss4_day3.dto.EmployeeSearchRequest;
import java.util.*;

public interface IEmployeeRepository {
    List<Employee> findAll();
    Optional<Employee> findById(Long id);
    Employee save(Employee employee);
    void delete(Long id);
    List<Employee> search(EmployeeSearchRequest request);
}
