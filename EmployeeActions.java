package com.employee.info.transition;

import java.util.Arrays;
import java.util.List;

public enum EmployeeActions {

	id,
	name,
	Register,
	Login,
	Employees,
	Homepage,
	AddEmployee,
	EditEmployee,
	DeleteEmployee(id),
	SearchEmployeeByName(name),
	FilterEmployeeByPosition(name);
	
	
	private final List<EmployeeActions> transitions;
	
	EmployeeActions(EmployeeActions id){
		this.transitions = Arrays.asList(id);
	}

	EmployeeActions() {
		this.transitions = null;
	}

	public List<EmployeeActions> getTransitions(){
		return transitions;
	}
}

