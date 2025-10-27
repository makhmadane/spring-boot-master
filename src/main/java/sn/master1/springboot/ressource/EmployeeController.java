package sn.master1.springboot.ressource;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sn.master1.springboot.dto.EmployeeRequest;
import sn.master1.springboot.dto.EmployeeResponse;
import sn.master1.springboot.dto.PageResponse;
import sn.master1.springboot.entity.Employee;
import sn.master1.springboot.repository.predicate.EmployeeSpecification;
import sn.master1.springboot.service.EmployeeImplPostgresService;
import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/employees")
@Tag(name = "Employees", description = "Api de gestion des employees")
@Slf4j
public class EmployeeController {

    private final EmployeeImplPostgresService employeeImplPostgresService;

    /**
     *
      * @param employeeRequest
     * @return
     */
    @Operation(summary = "Sauvegarder un employee")
    @PostMapping
    public ResponseEntity<EmployeeResponse>  saveEmployee(@Valid @RequestBody EmployeeRequest employeeRequest) {
        log.info("Start save employee");
        EmployeeResponse employeeResponse = employeeImplPostgresService.saveEmployee(employeeRequest);
        log.info("End save employee");
        return ResponseEntity.status(HttpStatus.CREATED)
               .body(employeeResponse);
    }

    /**
     *
     * @param id
     * @return
     */
    @Operation(summary = "Recuperer un employee")
    @GetMapping("/{id}")
    public ResponseEntity<EmployeeResponse> getByid(@PathVariable Integer id){
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(employeeImplPostgresService.getEmployee(id));

    }

    /**
     *
     * @return
     */
    @Operation(summary = "Recuperer tous les employees")
    @GetMapping
    public ResponseEntity<PageResponse<EmployeeResponse>> getAllEmployee(
            @RequestParam(defaultValue = "0") int page ,
            @RequestParam(defaultValue = "2") int size ,
            @RequestParam(defaultValue = "id") String sortBy ,
            @RequestParam(defaultValue = "ASC") String direction

    ){
        Pageable  pageable = PageRequest.of(page, size, Sort.Direction.valueOf(direction), sortBy);
        PageResponse<EmployeeResponse>  list = employeeImplPostgresService.getEmployees(pageable);


       return ResponseEntity.status(HttpStatus.ACCEPTED)
                .body(list);

    }


    @Operation(summary = "Recuperer un employee par son nom")
    @GetMapping(value = "/search")
    public ResponseEntity<PageResponse<EmployeeResponse>> searchEmployee(
            @RequestParam(required = false) String nom,
            @RequestParam(required = false) String prenom,
            Pageable pageable
    ){

        log.info("Start search employee by nom {}", nom);
        PageResponse<EmployeeResponse>  list = employeeImplPostgresService.searchEmployee(prenom, nom, pageable);
        log.info("Start search employee by nom {}", nom);
        return ResponseEntity.status(HttpStatus.ACCEPTED)
                .body(list);

    }


    @Operation(summary = "Recuperer un employee par son nom")
    @GetMapping(value = "/search/v2")
    public ResponseEntity<PageResponse<EmployeeResponse>> searchEmployeeV2(
            @RequestParam(required = false) String nom,
            @RequestParam(required = false) String prenom,
            @RequestParam(required = false) String email,
            Pageable pageable
    ){

        log.info("Start search employee by nom {}", nom);
        Specification<Employee> specification = Specification
                .where(EmployeeSpecification.hasFirstName(prenom))
                .and(EmployeeSpecification.hasListName(nom))
                .and(EmployeeSpecification.hasEmail(email));

        PageResponse<EmployeeResponse>  list = employeeImplPostgresService.searchEmployeeV2(specification, pageable);
        log.info("Start search employee by nom {}", nom);
        return ResponseEntity.status(HttpStatus.ACCEPTED)
                .body(list);

    }


}
