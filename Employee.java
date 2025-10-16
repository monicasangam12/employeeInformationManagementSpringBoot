package com.employee.info.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="employee")
public class Employee {

	@Column(name="id")
	@Id @GeneratedValue(strategy = GenerationType.AUTO)
	private int id;
	@Column(name="name")
	private String name;
	@Column(name="email")
	private String email;
	@Column(unique=true, name="username")
	private String username;
	@Column(name="password")
	private String password;
	@Column(name="salary")
	private float salary;
	@Column(name="position")
	private String position;
	@Column(name="rating")
	private float rating;
	
	public Employee() {
		
	}
	
	public Employee(int id, String name, String email, String position, String username, String password, float rating, float salary) {
		this.id = id;
		this.name = name;
		this.email = email;
		this.position = position;
		this.username = username;
		this.password  = password;
		this.rating = rating;
		this.salary = salary;
	}
	

	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public float getSalary() {
		return salary;
	}
	public void setSalary(float salary) {
		this.salary = salary;
	}

	public String getPosition() {
		return position;
	}	
	
	public void setPosition(String position) {
		this.position = position;
	}
	
	public float getRating() {
		return rating;
	}
	
	public void setRating(float rating) {
		this.rating = rating;
	}
	
	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", email=" + email + ", username=" + username + ", password="
				+ password + ", salary=" + salary + ", position=" + position + ", rating=" + rating + "]";
	}
}
