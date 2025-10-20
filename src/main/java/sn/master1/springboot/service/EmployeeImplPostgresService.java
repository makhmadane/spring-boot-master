package sn.master1.springboot.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import sn.master1.springboot.dto.EmployeeRequest;
import sn.master1.springboot.dto.EmployeeResponse;
import sn.master1.springboot.entity.Employee;
import sn.master1.springboot.exceptions.DuplicateResourceException;
import sn.master1.springboot.exceptions.ResourceNotFoundException;
import sn.master1.springboot.mapper.EmployeeMapper;
import sn.master1.springboot.repository.EmployeeRepository;
import sn.master1.springboot.service.interf.EmployeeInterface;

import java.util.*;
@Service
@RequiredArgsConstructor
public class EmployeeImplPostgresService implements EmployeeInterface {

    private final EmployeeRepository employeeRepository;
    private final EmployeeMapper employeeMapper;

    @Override
    public List<EmployeeResponse> getEmployees() {
        List<Employee> employees = employeeRepository.findAll();
        List<EmployeeResponse> employeeResponses = new ArrayList<>();
        employees.forEach(employee -> {
            //Employee => EmployeeResponse
            employeeResponses.add(employeeMapper.toEmployeeResponse(employee));

        });
        return employeeResponses;
    }

    @Transactional
    @Override
    public EmployeeResponse saveEmployee(EmployeeRequest employeeRequest) {
            if(employeeRepository.existsByEmail(employeeRequest.getEmail())){
                throw new DuplicateResourceException("Cet email existe deja");
            }
            //EmployeeRequest => Employee
            Employee employee = employeeRepository.save(employeeMapper.toEmployee(employeeRequest));
            return employeeMapper.toEmployeeResponse(employee);

    }

    @Override
    public EmployeeResponse getEmployee(Integer id) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Employee non trouve"));

        return employeeMapper.toEmployeeResponse(employee);
    }
}
