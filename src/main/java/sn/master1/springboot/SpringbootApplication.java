package sn.master1.springboot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import sn.master1.springboot.entity.Employee;


@SpringBootApplication
public class SpringbootApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringbootApplication.class, args);
	}

	/*@Bean // spring execute moi cette fonction
	CommandLineRunner init(EmployeeRepository employeeRepository) {
		return args -> {
			employeeRepository.delete(employeeRepository.findById(52).get());
        };
	}*/

	Employee employee = Employee.builder().firstName("").lastName("").build();



}
