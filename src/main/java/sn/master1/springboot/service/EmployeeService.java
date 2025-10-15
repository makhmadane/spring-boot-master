package sn.master1.springboot.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import sn.master1.springboot.dto.EmployeeRequest;
import sn.master1.springboot.dto.EmployeeResponse;
import sn.master1.springboot.entity.Employee;
import sn.master1.springboot.repository.EmployeeRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public List<EmployeeResponse> getEmployees() {
        List<Employee> employees = employeeRepository.findAll();
        List<EmployeeResponse> employeeResponses = new ArrayList<>();
        employees.forEach(employee -> {
            EmployeeResponse employeeResponse = new EmployeeResponse();
            employeeResponse.setFirstName(employee.getFirstName());
            employeeResponse.setLastName(employee.getLastName());
            employeeResponse.setDateOfBirth(employee.getDateOfBirth());
            employeeResponse.setAge(2025-employee.getDateOfBirth().getYear());
            employeeResponses.add(employeeResponse);

        });
        return employeeResponses;
    }

    public EmployeeResponse saveEmployee(EmployeeRequest employeeRequest) {
        Employee employee = new Employee();
        employee.setFirstName(employeeRequest.getFirstName());
        employee.setLastName(employeeRequest.getLastName());
        employee.setDateOfBirth(employeeRequest.getDateOfBirth());
        employeeRepository.save(employee);

        EmployeeResponse employeeResponse = new EmployeeResponse();
        employeeResponse.setFirstName(employee.getFirstName());
        employeeResponse.setLastName(employee.getLastName());
        employeeResponse.setDateOfBirth(employee.getDateOfBirth());
        employeeResponse.setAge(2025-employee.getDateOfBirth().getYear());

        return employeeResponse;
    }

    public Optional<Employee> getEmployee(Integer id) {
        return employeeRepository.findById(id);
    }
}
