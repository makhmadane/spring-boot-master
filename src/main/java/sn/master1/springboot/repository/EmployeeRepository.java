package sn.master1.springboot.repository;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;
import sn.master1.springboot.entity.Employee;

import java.util.List;

@Repository
public interface EmployeeRepository  extends JpaRepository<Employee, Integer> , JpaSpecificationExecutor<Employee> {

    List<Employee> findByEmail(String email);


    boolean existsByEmail(@Email(message = "tu dois respecter le format email") @NotBlank(message = "Email est obligatoire et ne doit pas etre null") String email);

    Page<Employee> findByFirstNameAndLastName(String firstName, String lastName, Pageable pageable);

    Page<Employee> findByFirstNameAndLastNameAndEmail(String firstName, String lastName, String email, Pageable pageable);
}
