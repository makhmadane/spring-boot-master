package sn.master1.springboot.ressource;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sn.master1.springboot.dto.EmployeeRequest;
import sn.master1.springboot.dto.EmployeeResponse;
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
    public ResponseEntity<List<EmployeeResponse>> getAllEmployee(){
       return ResponseEntity.status(HttpStatus.ACCEPTED)
                .body(employeeImplPostgresService.getEmployees());

    }


}
