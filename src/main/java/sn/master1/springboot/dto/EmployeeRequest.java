package sn.master1.springboot.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class EmployeeRequest {

    @NotNull(message = "Prenom est obligatoire")
    private String prenom;
    @NotNull(message = "Nom est obligatoire")
    private String nom;

    @Email(message = "tu dois respecter le format email")
    @NotBlank(message = "Email est obligatoire et ne doit pas etre null")
    private String email;

    private LocalDate dateNaissance;


}