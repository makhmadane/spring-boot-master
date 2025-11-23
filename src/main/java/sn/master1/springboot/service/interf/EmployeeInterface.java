package sn.master1.springboot.service.interf;

import org.springframework.data.domain.Page;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.web.multipart.MultipartFile;
import sn.master1.springboot.dto.EmployeeRequest;
import sn.master1.springboot.dto.EmployeeResponse;

import org.springframework.data.domain.Pageable;
import sn.master1.springboot.dto.PageResponse;

import java.util.List;

public interface EmployeeInterface {
     PageResponse<EmployeeResponse> getEmployees(Pageable pageable);
     EmployeeResponse saveEmployee(EmployeeRequest employeeRequest);
     EmployeeResponse getEmployee(Integer id);
     PageResponse<EmployeeResponse> searchEmployeeV2(Specification specification, Pageable pageable);
     PageResponse<EmployeeResponse> searchEmployee(String prenom, String nom, Pageable pageable);
     PageResponse<EmployeeResponse> searchEmployee(String prenom, String nom,  String email,Pageable pageable);
     EmployeeResponse saveEmployee(EmployeeRequest employeeRequest, MultipartFile[] images);
}
