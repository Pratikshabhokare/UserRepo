package com.UserRepo.user_management.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.CrossOrigin;

import com.UserRepo.user_management.Entity.Employee;
import com.UserRepo.user_management.Service.EmployeeService;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
public class EmployeeController {

	private final EmployeeService employeeService;

	@Autowired
	public EmployeeController(EmployeeService employeeService) {
		this.employeeService = employeeService;
	}

	@PostMapping("/employee/register")
	public Employee registerEmployee(@RequestBody Employee employee) {
		return employeeService.registerEmployee(employee);
	}

	@GetMapping("/employee/great")
	public String sayHello1() {
		return "Hello Pranav";
	}

	@GetMapping("/employee/getAll")
	public List<Employee> getAllEmployees() {
		return employeeService.getAllEmployees();
	}

	@GetMapping("/employee/saveEmp")
	public Employee saveEmployee(Employee employee) {
		return employeeService.saveEmployee(employee);
	}

	@GetMapping("/employee/updateEMp")
	public Employee updateEmployee(Long id, Employee employee) {
		return employeeService.updateEmployee(id, employee);
	}

	@GetMapping("/employee/findEmpById")
	public Employee findById(Long id) {
		return employeeService.getEmployeeById(id);
	}

	@GetMapping("/employee/deleteEmpById")
	public String deleteEmployee(Long id) {
		return employeeService.deleteEmployee(id);
	}

}
