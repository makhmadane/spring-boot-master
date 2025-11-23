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
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import sn.master1.springboot.dto.EmployeeRequest;
import sn.master1.springboot.dto.EmployeeResponse;
import sn.master1.springboot.dto.PageResponse;
import sn.master1.springboot.entity.Employee;
import sn.master1.springboot.repository.predicate.EmployeeSpecification;
import sn.master1.springboot.service.EmployeeImplPostgresService;

import java.time.LocalDate;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v3/employees")
@Tag(name = "Employees", description = "Api de gestion des employees")
@Slf4j
public class EmployeeV3Controller {

    private final EmployeeImplPostgresService employeeImplPostgresService;

    /**
     *
     * @param prenom
     * @param nom
     * @param email
     * @param dateNaissance
     * @param images
     * @return
     */
    @Operation(summary = "Sauvegarder un employee")
    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<EmployeeResponse>  saveEmployee(
            @RequestParam(value = "prenom",required = true) String prenom,
            @RequestParam(value = "nom", required = true) String nom,
            @RequestParam(value= "email",required = true) String email,
            @RequestParam(value = "dateNaissance",required = false) LocalDate dateNaissance,
            @RequestParam(value = "images", required = false) MultipartFile[] images) {
        log.info("Start save employee");
        EmployeeRequest employeeRequest = new EmployeeRequest(prenom,nom,email,dateNaissance);

        EmployeeResponse employeeResponse = employeeImplPostgresService.saveEmployee(employeeRequest, images);
        log.info("End save employee");
        return ResponseEntity.status(HttpStatus.CREATED)
               .body(employeeResponse);
    }



}
