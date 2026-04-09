package ss4_day6.ex2.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ss4_day6.ex2.model.Department;
import ss4_day6.ex2.repository.IDepartmentRepository;
import ss4_day6.ex2.service.DepartmentService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DepartmentServiceImpl implements DepartmentService {
    private final IDepartmentRepository departmentRepository;

    @Override
    public List<Department> getAll() {
        return departmentRepository.findAll();
    }

    @Override
    public Department getById(Long id) {
        return departmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Department not found with id: " + id));
    }

    @Override
    public Department create(Department department) {
        return departmentRepository.save(department);
    }

    @Override
    public Department update(Long id, Department department) {
        return departmentRepository.findById(id)
                .map(existing -> {
                    department.setId(id);
                    return departmentRepository.save(department);
                })
                .orElseThrow(() -> new RuntimeException("Department not found with id: " + id));
    }

    @Override
    public void delete(Long id) {
        departmentRepository.deleteById(id);
    }
}
