package com.UserRepo.user_management.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.UserRepo.user_management.Entity.Employee;

@Repository
public interface EmployeeRepo extends JpaRepository<Employee, Long> {

	 Employee findByEmail(String email);

	 boolean existsByEmail(String email);
}
