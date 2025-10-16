package sn.master1.springboot.mapper;

import org.springframework.stereotype.Component;
import sn.master1.springboot.dto.EmployeeRequest;
import sn.master1.springboot.dto.EmployeeResponse;
import sn.master1.springboot.entity.Employee;

@Component
public class EmployeeMapper {

   public EmployeeResponse toEmployeeResponse(Employee employee) {
       EmployeeResponse employeeResponse = new EmployeeResponse();
       employeeResponse.setFirstName(employee.getFirstName());
       employeeResponse.setLastName(employee.getLastName());
       employeeResponse.setDateOfBirth(employee.getDateOfBirth());
       employeeResponse.setEmail(employee.getEmail());
       employeeResponse.setAge(employee.getDateOfBirth()!= null ?  2025-employee.getDateOfBirth().getYear() : 0);
       return employeeResponse;
   }

   public Employee toEmployee(EmployeeRequest employeeRequest) {
       Employee employee = new Employee();
       employee.setFirstName(employeeRequest.getPrenom());
       employee.setLastName(employeeRequest.getNom());
       employee.setDateOfBirth(employeeRequest.getDateNaissance());
       employee.setEmail(employeeRequest.getEmail());
       return employee;
   }
}
