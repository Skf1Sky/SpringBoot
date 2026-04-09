package ss4_day6.ex1.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import ss4_day6.ex1.model.Employee;

import java.time.LocalDate;
import java.util.List;

public interface IEmployeeRepository extends JpaRepository<Employee, Long> {

    @Query("SELECT e FROM Employee e JOIN FETCH e.department d " +
           "WHERE (:name IS NULL OR e.name LIKE %:name%) " +
           "AND (:gender IS NULL OR e.gender = :gender) " +
           "AND (:dobFrom IS NULL OR e.dob >= :dobFrom) " +
           "AND (:dobTo IS NULL OR e.dob <= :dobTo) " +
           "AND (:minSalary IS NULL OR e.salary >= :minSalary) " +
           "AND (:maxSalary IS NULL OR e.salary <= :maxSalary) " +
           "AND (:phone IS NULL OR e.phone LIKE %:phone%) " +
           "AND (:departmentId IS NULL OR d.id = :departmentId)")
    List<Employee> search(
            @Param("name") String name,
            @Param("gender") String gender,
            @Param("dobFrom") LocalDate dobFrom,
            @Param("dobTo") LocalDate dobTo,
            @Param("minSalary") Double minSalary,
            @Param("maxSalary") Double maxSalary,
            @Param("phone") String phone,
            @Param("departmentId") Long departmentId
    );
}
