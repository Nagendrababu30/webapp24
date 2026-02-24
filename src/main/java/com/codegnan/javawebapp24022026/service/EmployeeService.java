package com.codegnan.javawebapp24022026.service;

import java.util.ArrayList;

import com.codegnan.javawebapp24022026.dao.EmployeeDao;
import com.codegnan.javawebapp24022026.entity.Employee;

public class EmployeeService {
	EmployeeDao employeeDao = EmployeeDao.getInstance();

	private static EmployeeService employeeService;

	private EmployeeService() {
		
	}

	public static EmployeeService getInstance() {
		if (employeeService == null) {
			employeeService = new EmployeeService();
		}

		return employeeService;
	}

	public boolean isSignUpSuccessful(Employee employee) {
		return employeeDao.insertValues(employee);
	}

	public boolean isSignInSuccessful(Employee employee) {
		return employeeDao.searchEmployee(employee);
	}

	public ArrayList<Employee> employeeList() {
		return employeeDao.selectAllEmployees();
	}

	public boolean isUpdatePasswordSuccessful(int employeeId, String newPassword) {
		return employeeDao.updatePassword(employeeId, newPassword);
	}

	public boolean isUpdateEmailSuccessful(int employeeId, String newEmailId) {
		return employeeDao.updateEmailId(employeeId, newEmailId);
	}

	public boolean isDeleteEmployeeSuccessful(int employeeId) {
		return employeeDao.deleteEmployee(employeeId);
	}
}
