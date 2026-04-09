package ss4_day5.repository.impl;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import org.springframework.stereotype.Repository;
import ss4_day5.dto.EmployeeSearchRequest;
import ss4_day5.model.Employee;
import ss4_day5.repository.ConnectionUtil;
import ss4_day5.repository.IEmployeeRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class EmployeeRepositoryImpl implements IEmployeeRepository {

    @Override
    public List<Employee> findAll() {
        try (Session session = ConnectionUtil.getSessionFactory().openSession()) {
            return session.createQuery("from Employee", Employee.class).list();
        }
    }

    @Override
    public Optional<Employee> findById(Long id) {
        // Requirement: Use Native SQL for findById
        try (Session session = ConnectionUtil.getSessionFactory().openSession()) {
            String sql = "SELECT * FROM employee WHERE id = :id";
            return session.createNativeQuery(sql, Employee.class)
                    .setParameter("id", id)
                    .uniqueResultOptional();
        }
    }

    @Override
    public Employee save(Employee employee) {
        Transaction transaction = null;
        try (Session session = ConnectionUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.saveOrUpdate(employee);
            transaction.commit();
            return employee;
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            throw e;
        }
    }

    @Override
    public void delete(Long id) {
        // Requirement: Use HQL for delete
        Transaction transaction = null;
        try (Session session = ConnectionUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.createQuery("delete from Employee where id = :id")
                    .setParameter("id", id)
                    .executeUpdate();
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            throw e;
        }
    }

    @Override
    public List<Employee> search(EmployeeSearchRequest request) {
        // Requirement: Use HQL for search
        try (Session session = ConnectionUtil.getSessionFactory().openSession()) {
            StringBuilder hql = new StringBuilder("from Employee e join fetch e.department d where 1=1 ");
            
            if (request.getName() != null && !request.getName().isEmpty()) {
                hql.append("and e.name like :name ");
            }
            if (request.getGender() != null && !request.getGender().isEmpty()) {
                hql.append("and e.gender = :gender ");
            }
            if (request.getDobFrom() != null) {
                hql.append("and e.dob >= :dobFrom ");
            }
            if (request.getDobTo() != null) {
                hql.append("and e.dob <= :dobTo ");
            }
            if (request.getMinSalary() != null) {
                hql.append("and e.salary >= :minSalary ");
            }
            if (request.getMaxSalary() != null) {
                hql.append("and e.salary <= :maxSalary ");
            }
            if (request.getPhone() != null && !request.getPhone().isEmpty()) {
                hql.append("and e.phone like :phone ");
            }
            if (request.getDepartmentId() != null) {
                hql.append("and d.id = :departmentId ");
            }

            Query<Employee> query = session.createQuery(hql.toString(), Employee.class);

            if (request.getName() != null && !request.getName().isEmpty()) {
                query.setParameter("name", "%" + request.getName() + "%");
            }
            if (request.getGender() != null && !request.getGender().isEmpty()) {
                query.setParameter("gender", request.getGender());
            }
            if (request.getDobFrom() != null) {
                query.setParameter("dobFrom", request.getDobFrom());
            }
            if (request.getDobTo() != null) {
                query.setParameter("dobTo", request.getDobTo());
            }
            if (request.getMinSalary() != null) {
                query.setParameter("minSalary", request.getMinSalary());
            }
            if (request.getMaxSalary() != null) {
                query.setParameter("maxSalary", request.getMaxSalary());
            }
            if (request.getPhone() != null && !request.getPhone().isEmpty()) {
                query.setParameter("phone", "%" + request.getPhone() + "%");
            }
            if (request.getDepartmentId() != null) {
                query.setParameter("departmentId", request.getDepartmentId());
            }

            return query.list();
        }
    }
}
