package ss4_day5.service;

import ss4_day5.dto.EmployeeSearchRequest;
import ss4_day5.model.Employee;
import java.util.List;

public interface EmployeeService {
    List<Employee> getAll();
    Employee getById(Long id);
    Employee create(Employee employee);
    Employee update(Long id, Employee employee);
    void delete(Long id);
    List<Employee> search(EmployeeSearchRequest request);
}
