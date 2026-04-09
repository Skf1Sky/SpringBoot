package ss4_day3.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ss4_day3.dto.EmployeeSearchRequest;
import ss4_day3.model.Employee;
import ss4_day3.repository.IEmployeeRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {
    private final IEmployeeRepository employeeRepository;

    @Override
    public List<Employee> search(EmployeeSearchRequest request) {
        return employeeRepository.search(request);
    }

    @Override
    public Employee getById(Long id) {
        return employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));
    }

    @Override
    public Employee create(Employee e) {
        return employeeRepository.save(e);
    }

    @Override
    public Employee update(Long id, Employee e) {
        return employeeRepository.findById(id)
                .map(existing -> {
                    e.setId(id);
                    return employeeRepository.save(e);
                })
                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));
    }

    @Override
    public void delete(Long id) {
        employeeRepository.delete(id);
    }
}
