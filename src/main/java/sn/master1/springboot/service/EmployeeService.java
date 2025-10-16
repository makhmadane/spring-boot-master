package sn.master1.springboot.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import sn.master1.springboot.dto.EmployeeRequest;
import sn.master1.springboot.dto.EmployeeResponse;
import sn.master1.springboot.entity.Employee;
import sn.master1.springboot.exceptions.DuplicateResourceException;
import sn.master1.springboot.mapper.EmployeeMapper;
import sn.master1.springboot.repository.EmployeeRepository;

import java.util.*;

@Service
@RequiredArgsConstructor
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final EmployeeMapper employeeMapper;

    public List<EmployeeResponse> getEmployees() {
        List<Employee> employees = employeeRepository.findAll();
        List<EmployeeResponse> employeeResponses = new ArrayList<>();
        employees.forEach(employee -> {
            //Employee => EmployeeResponse
            employeeResponses.add(employeeMapper.toEmployeeResponse(employee));

        });
        return employeeResponses;
    }

    public EmployeeResponse saveEmployee(EmployeeRequest employeeRequest) {
            if(employeeRepository.existsByEmail(employeeRequest.getEmail())){
                throw new DuplicateResourceException("Cet email existe deja");
            }
            //EmployeeRequest => Employee
            Employee employee = employeeRepository.save(employeeMapper.toEmployee(employeeRequest));
            return employeeMapper.toEmployeeResponse(employee);

    }

    public Optional<Employee> getEmployee(Integer id) {
        return employeeRepository.findById(id);
    }
}
