package sn.master1.springboot.service.interf;

import sn.master1.springboot.dto.EmployeeRequest;
import sn.master1.springboot.dto.EmployeeResponse;

import java.util.List;

public interface EmployeeInterface {
     List<EmployeeResponse> getEmployees();
     EmployeeResponse saveEmployee(EmployeeRequest employeeRequest);
     EmployeeResponse getEmployee(Integer id);
}
