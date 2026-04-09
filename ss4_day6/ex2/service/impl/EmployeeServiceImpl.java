package ss4_day6.ex2.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ss4_day6.ex2.dto.EmployeeSearchRequest;
import ss4_day6.ex2.model.Employee;
import ss4_day6.ex2.repository.IEmployeeRepository;
import ss4_day6.ex2.service.EmployeeService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {
    private final IEmployeeRepository employeeRepository;

    @Override
    public List<Employee> getAll() {
        return employeeRepository.findAll();
    }

    @Override
    public Employee getById(Long id) {
        return employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));
    }

    @Override
    public Employee create(Employee employee) {
        return employeeRepository.save(employee);
    }

    @Override
    public Employee update(Long id, Employee employee) {
        return employeeRepository.findById(id)
                .map(existing -> {
                    employee.setId(id);
                    return employeeRepository.save(employee);
                })
                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));
    }

    @Override
    public void delete(Long id) {
        employeeRepository.deleteById(id);
    }

    @Override
    public List<Employee> search(EmployeeSearchRequest request) {
        return employeeRepository.search(
                request.getName(),
                request.getGender(),
                request.getDobFrom(),
                request.getDobTo(),
                request.getMinSalary(),
                request.getMaxSalary(),
                request.getPhone(),
                request.getDepartmentId()
        );
    }
}
