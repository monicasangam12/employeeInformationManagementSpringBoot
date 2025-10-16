package com.employee.info.controller;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.employee.info.model.Employee;
import com.employee.info.repository.EmployeeRepo;
import com.employee.info.transition.EmployeeStateTransition;

@RestController
@RequestMapping("/employee")
@CrossOrigin(origins = "http://localhost:4200")
public class EmployeeController {

	@Autowired
	private EmployeeRepo employeeRepo;
	
	@PostMapping("create")
	Employee create(@RequestBody Employee newUser) {
		return employeeRepo.save(newUser);
	}
	
	@GetMapping("findAll")
	List<Employee>findAll(){
		return employeeRepo.findAll();
	}
	
	@GetMapping("getById/{id}")
	Employee getUserById(@PathVariable Integer id) {
		return employeeRepo.findById(id).orElseThrow();
	}
	
	@PostMapping("verifyUsernameAndPassword/{username}")
	Boolean verifyUsernameAndPassword(@PathVariable String username, @RequestBody String password) {
		System.out.println("User username: " + username);
		System.out.println("User password: " + password);
		Employee employee = employeeRepo.findByUsername(username);
		System.out.println("Employee: " + employee);
		return employee != null && employee.getPassword().equals(password) ? true : false;
	}
	
	@GetMapping("search/{searchText}")
	String findBySearchText(@PathVariable String searchText) {
		System.out.println("Search Text: " + searchText);
		Employee employee = employeeRepo.findByUsername(searchText);
		System.out.println("Employee: " + employee);
		return employee != null ? employee.toString() : "No User Found";
	}
	
	@GetMapping("employeeStateTransition/{employeeAction}")
	EmployeeStateTransition<Employee> retrieveEmployeeStateFromTransition(EmployeeStateTransition<Employee> employeeActions) {
		System.out.printf("Employees current state is ", employeeActions);
		System.out.printf("Employee went from this current state to next state", employeeActions);
		return employeeActions;
	}
	
	@PutMapping("update")
	Optional<Employee> update(@RequestBody Employee newUser) {
		System.out.println("Update User with ID = " + newUser.getId() + "...");
		System.out.println("User Details: " + newUser);
		
		return employeeRepo.save(newUser) != null ? employeeRepo.findById(newUser.getId()) : Optional.empty();
	}
	
	@DeleteMapping("delete/{id}")
	Optional<Boolean> deleteUser(@PathVariable Integer id) {
		if(!employeeRepo.existsById(id)) {
			throw new UserNotFoundException(id);
		}
		employeeRepo.deleteById(id);
		return Optional.of(true);
	}
}
