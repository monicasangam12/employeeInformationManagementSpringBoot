package com.employee.info.transition;

import com.employee.info.model.Employee;

@SuppressWarnings("hiding")
public interface EmployeeStateTransition<Employee> {
	
	public static final String Register = null;
	public static final String Employees = null;
	public static final String Login = null;
	public static final String AddEmployee = null;
	public static final String EditEmployee = null;
	public static final String DeleteEmployee = null;
	public static final String SearchEmployee = null;
	public static final String FilterEmployees = null;
	public static final String[] employeeActions = {
			Register,
			Login,
			Employees,
			AddEmployee,
			EditEmployee,
			DeleteEmployee,
			SearchEmployee,
			FilterEmployees
	};
	
	String [] getEmployeeActions();

	String getCurrentState();
	
	String getNextState();
	
	Employee getEmployeeByAction(String currentState);
	
	void retrieveEmployeeAction(String currentStateAction);
	
}
