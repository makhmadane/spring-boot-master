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

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v2/employees")
@Tag(name = "Employees", description = "Api de gestion des employees")
@Slf4j
public class EmployeeV2Controller {

    private final EmployeeImplPostgresService employeeImplPostgresService;



    @Operation(summary = "Recuperer un employee par son nom")
    @GetMapping(value = "/search")
    public ResponseEntity<PageResponse<EmployeeResponse>> searchEmployee(
            @RequestParam(required = false) String nom,
            @RequestParam(required = false) String prenom,
            @RequestParam(required = false) String email,
            Pageable pageable
    ){

        log.info("Start search employee by nom {}", nom);
        PageResponse<EmployeeResponse>  list = employeeImplPostgresService.searchEmployee(prenom, nom, pageable);
        log.info("Start search employee by nom {}", nom);
        return ResponseEntity.status(HttpStatus.ACCEPTED)
                .body(list);

    }



}
