package ss4_day3.service;

import ss4_day3.model.Employee;
import ss4_day3.dto.EmployeeSearchRequest;
import java.util.List;

public interface EmployeeService {
    List<Employee> search(EmployeeSearchRequest request);
    Employee getById(Long id);
    Employee create(Employee e);
    Employee update(Long id, Employee e);
    void delete(Long id);
}
