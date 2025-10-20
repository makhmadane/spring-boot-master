package sn.master1.springboot.ressource;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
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
public class EmployeeController {

    private final EmployeeImplPostgresService employeeImplPostgresService;

    /**
     *
      * @param employeeRequest
     * @return
     */
    @PostMapping
    public ResponseEntity<EmployeeResponse>  saveEmployee(@Valid @RequestBody EmployeeRequest employeeRequest) {
       return ResponseEntity.status(HttpStatus.CREATED)
               .body(employeeImplPostgresService.saveEmployee(employeeRequest));
    }

    /**
     *
     * @param id
     * @return
     */
    @GetMapping("/{id}")
    public ResponseEntity<EmployeeResponse> getByid(@PathVariable Integer id){
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(employeeImplPostgresService.getEmployee(id));

    }

    /**
     *
     * @return
     */
    @GetMapping
    public ResponseEntity<List<EmployeeResponse>> getAllEmployee(){
       return ResponseEntity.status(HttpStatus.ACCEPTED)
                .body(employeeImplPostgresService.getEmployees());

    }


}
