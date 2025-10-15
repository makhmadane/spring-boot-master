package sn.master1.springboot.dto;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeRequest {

    private String firstName;

    private String lastName;

    private LocalDate dateOfBirth;


}