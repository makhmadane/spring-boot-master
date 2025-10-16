package sn.master1.springboot.ressource;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import sn.master1.springboot.dto.EmployeeRequest;
import sn.master1.springboot.dto.EmployeeResponse;
import sn.master1.springboot.entity.Employee;
import sn.master1.springboot.service.EmployeeService;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RequiredArgsConstructor
@RestController
public class EmployeeController {

    private final EmployeeService employeeService;

   @PostMapping
    public EmployeeResponse saveEmployee(@Valid @RequestBody EmployeeRequest employeeRequest) {
       return employeeService.saveEmployee(employeeRequest);
    }

    @GetMapping
    public List<EmployeeResponse> getAllEmployee(){
       return  employeeService.getEmployees();
    }
}
