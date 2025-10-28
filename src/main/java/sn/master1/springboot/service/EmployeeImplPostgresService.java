package sn.master1.springboot.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import sn.master1.springboot.dto.EmployeeRequest;
import sn.master1.springboot.dto.EmployeeResponse;
import sn.master1.springboot.dto.PageResponse;
import sn.master1.springboot.entity.Employee;
import sn.master1.springboot.exceptions.DuplicateResourceException;
import sn.master1.springboot.exceptions.ResourceNotFoundException;
import sn.master1.springboot.mapper.EmployeeMapStruct;
import sn.master1.springboot.mapper.EmployeeMapper;
import sn.master1.springboot.repository.EmployeeRepository;
import sn.master1.springboot.service.interf.EmployeeInterface;


import java.util.*;
@Service
@RequiredArgsConstructor
@Slf4j
public class EmployeeImplPostgresService implements EmployeeInterface {

    private final EmployeeRepository employeeRepository;
    private final EmployeeMapStruct employeeMapStruct;

    @Override
    public PageResponse<EmployeeResponse> getEmployees(Pageable pageable) {
        Page<Employee> employees = employeeRepository.findAll(pageable);

        Page<EmployeeResponse> employeeResponses =  employees.map(
                employee -> employeeMapStruct.toEmployeeResponse(employee)
        );

        return PageResponse.of(employeeResponses);
    }

    @Transactional
    @Override
    public EmployeeResponse saveEmployee(EmployeeRequest employeeRequest) {
        log.info("Start save employee service");
            if(employeeRepository.existsByEmail(employeeRequest.getEmail())){
                log.error("Employee with email {} already exists", employeeRequest.getEmail());
                throw new DuplicateResourceException("Cet email existe deja");
            }
            //EmployeeRequest => Employee
            Employee employee = employeeRepository.save(employeeMapStruct.toEmployee(employeeRequest));
        log.info("End save employee service");
            return employeeMapStruct.toEmployeeResponse(employee);

    }

    @Override
    public EmployeeResponse getEmployee(Integer id) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Employee non trouve"));

        return employeeMapStruct.toEmployeeResponse(employee);
    }

    @Override
    public PageResponse<EmployeeResponse> searchEmployee(String prenom, String nom, Pageable pageable) {
        Page<Employee> employees =   employeeRepository.findByFirstNameAndLastName(prenom, nom, pageable);
        Page<EmployeeResponse> employeeResponses =  employees.map(
                employee -> employeeMapStruct.toEmployeeResponse(employee)
        );

        return PageResponse.of(employeeResponses);
    }

    @Override
    public PageResponse<EmployeeResponse> searchEmployee(String prenom, String nom, String email, Pageable pageable) {
        Page<Employee> employees =   employeeRepository.findByFirstNameAndLastNameAndEmail(prenom, nom, email, pageable);
        Page<EmployeeResponse> employeeResponses =  employees.map(
                employee -> employeeMapStruct.toEmployeeResponse(employee)
        );

        return PageResponse.of(employeeResponses);
    }

    @Override
    public PageResponse<EmployeeResponse> searchEmployeeV2(Specification specification, Pageable pageable) {
        Page<Employee> employees =   employeeRepository.findAll(specification,  pageable);
        Page<EmployeeResponse> employeeResponses =  employees.map(
                employee -> employeeMapStruct.toEmployeeResponse(employee)
        );

        return PageResponse.of(employeeResponses);
    }
}
