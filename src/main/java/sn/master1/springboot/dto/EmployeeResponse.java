package sn.master1.springboot.dto;

import lombok.*;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class EmployeeResponse {

    private String firstName;

    private String lastName;

    private LocalDate dateOfBirth;

    private Integer age;
    private String email;

}