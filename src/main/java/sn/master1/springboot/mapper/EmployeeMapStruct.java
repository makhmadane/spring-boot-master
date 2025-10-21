package sn.master1.springboot.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import sn.master1.springboot.dto.EmployeeRequest;
import sn.master1.springboot.dto.EmployeeResponse;
import sn.master1.springboot.entity.Employee;

import java.time.LocalDate;

@Mapper(componentModel = "spring")
public interface EmployeeMapStruct {

    @Mapping(target = "age" , expression = "java(calculAge(employee.getDateOfBirth()))")
    EmployeeResponse  toEmployeeResponse(Employee employee);

    @Mapping(source = "prenom" , target =  "firstName")
    @Mapping(source = "nom" , target =  "lastName")
    @Mapping(source = "dateNaissance" , target =  "dateOfBirth")
    Employee toEmployee(EmployeeRequest employeeRequest);

    default Integer calculAge(LocalDate birthDate) {
        return 2025 - birthDate.getYear();
    }

}
