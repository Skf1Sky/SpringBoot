package ss4_day2.ex2.model;

import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Employee {

    Long id;
    String name;
    LocalDate dob;
    Gender gender;
    double salary;
    String phone;
}