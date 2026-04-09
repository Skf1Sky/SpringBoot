package ss4_day3.repository;

import org.springframework.stereotype.Repository;
import ss4_day3.dto.EmployeeSearchRequest;
import ss4_day3.model.Employee;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

@Repository
public class EmployeeRepositoryImpl implements IEmployeeRepository {
    private static final List<Employee> employees = new ArrayList<>();

    static {
        employees.add(Employee.builder()
                .id(1L)
                .name("Nguyễn Văn A")
                .dob(LocalDate.of(1990, 1, 1))
                .gender("Nam")
                .salary(1000)
                .phone("0987654321")
                .build());
        employees.add(Employee.builder()
                .id(2L)
                .name("Trần Thị B")
                .dob(LocalDate.of(1995, 5, 15))
                .gender("Nữ")
                .salary(1500)
                .phone("0123456789")
                .build());
    }

    @Override
    public List<Employee> findAll() {
        return new ArrayList<>(employees);
    }

    @Override
    public Optional<Employee> findById(Long id) {
        return employees.stream()
                .filter(e -> e.getId().equals(id))
                .findFirst();
    }

    @Override
    public Employee save(Employee employee) {
        if (employee.getId() == null) {
            long nextId = employees.stream()
                    .mapToLong(Employee::getId)
                    .max()
                    .orElse(0L) + 1;
            employee.setId(nextId);
            employees.add(employee);
        } else {
            findById(employee.getId()).ifPresent(existing -> {
                int index = employees.indexOf(existing);
                employees.set(index, employee);
            });
        }
        return employee;
    }

    @Override
    public void delete(Long id) {
        employees.removeIf(e -> e.getId().equals(id));
    }

    @Override
    public List<Employee> search(EmployeeSearchRequest request) {
        return employees.stream()
                .filter(e -> request.getName() == null || e.getName().toLowerCase().contains(request.getName().toLowerCase()))
                .filter(e -> request.getGender() == null || e.getGender().equalsIgnoreCase(request.getGender()))
                .filter(e -> request.getDobFrom() == null || !e.getDob().isBefore(request.getDobFrom()))
                .filter(e -> request.getDobTo() == null || !e.getDob().isAfter(request.getDobTo()))
                .filter(e -> request.getMinSalary() == null || e.getSalary() >= request.getMinSalary())
                .filter(e -> request.getMaxSalary() == null || e.getSalary() <= request.getMaxSalary())
                .filter(e -> request.getPhone() == null || e.getPhone().contains(request.getPhone()))
                .collect(Collectors.toList());
    }
}
