package ss4_day6.ex1.model;

import lombok.*;
import lombok.experimental.FieldDefaults;

import javax.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "employee")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @Column(name = "name", nullable = false)
    String name;

    @Column(name = "dob")
    LocalDate dob;

    @Column(name = "gender")
    String gender;

    @Column(name = "salary")
    double salary;

    @Column(name = "phone")
    String phone;

    @ManyToOne
    @JoinColumn(name = "department_id")
    Department department;
}
