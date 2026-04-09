package ss4_day4.repository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import ss4_day4.dto.EmployeeSearchRequest;
import ss4_day4.model.Employee;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class EmployeeRepositoryImpl implements IEmployeeRepository {
    private final DBContext dbContext;

    @Override
    public List<Employee> findAll() {
        List<Employee> employees = new ArrayList<>();
        String sql = "SELECT * FROM employee";
        try (Connection conn = dbContext.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                employees.add(mapResultSetToEmployee(rs));
            }
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        return employees;
    }

    @Override
    public Optional<Employee> findById(Long id) {
        String sql = "SELECT * FROM employee WHERE id = ?";
        try (Connection conn = dbContext.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapResultSetToEmployee(rs));
                }
            }
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        return Optional.empty();
    }

    @Override
    public Employee save(Employee employee) {
        String sql;
        boolean isUpdate = employee.getId() != null;
        if (isUpdate) {
            sql = "UPDATE employee SET name = ?, dob = ?, gender = ?, salary = ?, phone = ?, department_id = ? WHERE id = ?";
        } else {
            sql = "INSERT INTO employee (name, dob, gender, salary, phone, department_id) VALUES (?, ?, ?, ?, ?, ?)";
        }

        try (Connection conn = dbContext.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, employee.getName());
            ps.setDate(2, Date.valueOf(employee.getDob()));
            ps.setString(3, employee.getGender());
            ps.setDouble(4, employee.getSalary());
            ps.setString(5, employee.getPhone());
            if (employee.getDepartmentId() != null) {
                ps.setLong(6, employee.getDepartmentId());
            } else {
                ps.setNull(6, Types.BIGINT);
            }

            if (isUpdate) {
                ps.setLong(7, employee.getId());
                ps.executeUpdate();
            } else {
                ps.executeUpdate();
                try (ResultSet generatedKeys = ps.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        employee.setId(generatedKeys.getLong(1));
                    }
                }
            }
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        return employee;
    }

    @Override
    public void delete(Long id) {
        String sql = "DELETE FROM employee WHERE id = ?";
        try (Connection conn = dbContext.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, id);
            ps.executeUpdate();
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Employee> search(EmployeeSearchRequest request) {
        List<Employee> employees = new ArrayList<>();
        StringBuilder sql = new StringBuilder("SELECT * FROM employee WHERE 1=1 ");
        List<Object> params = new ArrayList<>();

        if (request.getName() != null && !request.getName().isEmpty()) {
            sql.append("AND name LIKE ? ");
            params.add("%" + request.getName() + "%");
        }
        if (request.getGender() != null && !request.getGender().isEmpty()) {
            sql.append("AND gender = ? ");
            params.add(request.getGender());
        }
        if (request.getDobFrom() != null) {
            sql.append("AND dob >= ? ");
            params.add(Date.valueOf(request.getDobFrom()));
        }
        if (request.getDobTo() != null) {
            sql.append("AND dob <= ? ");
            params.add(Date.valueOf(request.getDobTo()));
        }
        if (request.getMinSalary() != null) {
            sql.append("AND salary >= ? ");
            params.add(request.getMinSalary());
        }
        if (request.getMaxSalary() != null) {
            sql.append("AND salary <= ? ");
            params.add(request.getMaxSalary());
        }
        if (request.getPhone() != null && !request.getPhone().isEmpty()) {
            sql.append("AND phone LIKE ? ");
            params.add("%" + request.getPhone() + "%");
        }
        if (request.getDepartmentId() != null) {
            sql.append("AND department_id = ? ");
            params.add(request.getDepartmentId());
        }

        try (Connection conn = dbContext.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql.toString())) {
            for (int i = 0; i < params.size(); i++) {
                ps.setObject(i + 1, params.get(i));
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    employees.add(mapResultSetToEmployee(rs));
                }
            }
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        return employees;
    }

    private Employee mapResultSetToEmployee(ResultSet rs) throws SQLException {
        return Employee.builder()
                .id(rs.getLong("id"))
                .name(rs.getString("name"))
                .dob(rs.getDate("dob").toLocalDate())
                .gender(rs.getString("gender"))
                .salary(rs.getDouble("salary"))
                .phone(rs.getString("phone"))
                .departmentId(rs.getObject("department_id", Long.class))
                .build();
    }
}
