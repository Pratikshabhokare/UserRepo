package com.UserRepo.user_management.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.UserRepo.user_management.Entity.Employee;
import com.UserRepo.user_management.Repository.EmployeeRepo;

@Service
public class EmployeeService {
	
	private final EmployeeRepo employeeRepository;

	// Constructor Injection
	public EmployeeService(EmployeeRepo employeeRepository) {
		this.employeeRepository = employeeRepository;
	}

	// 1. Save Employee
	public Employee saveEmployee(Employee employee) {
		return employeeRepository.save(employee);
	}

	// 2. Get All Employees
	public List<Employee> getAllEmployees() {
		return employeeRepository.findAll();
	}

	// 3. Get Employee By ID
	public Employee getEmployeeById(Long id) {
		return employeeRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Employee not found with ID: " + id));
	}

	// 4. Update Employee
	public Employee updateEmployee(Long id, Employee employee) {

		Employee existingEmployee = employeeRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Employee not found with ID: " + id));

		existingEmployee.setName(employee.getName());
		existingEmployee.setEmail(employee.getEmail());
		existingEmployee.setDepartment(employee.getDepartment());
		existingEmployee.setSalary(employee.getSalary());

		return employeeRepository.save(existingEmployee);
	}

	// 5. Delete Employee
	public String deleteEmployee(Long id) {

		Employee existingEmployee = employeeRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Employee not found with ID: " + id));

		employeeRepository.delete(existingEmployee);

		return "Employee deleted successfully";
	}
	
	public Employee registerEmployee(Employee employee) {

	    if (employeeRepository.existsByEmail(employee.getEmail())) {
	        throw new RuntimeException("Email already registered!");
	    }

	    // Password hashing will be added here
	    return employeeRepository.save(employee);
	}
}