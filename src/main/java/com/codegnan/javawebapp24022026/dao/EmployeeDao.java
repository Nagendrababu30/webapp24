package com.codegnan.javawebapp24022026.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import com.codegnan.javawebapp24022026.entity.Employee;

public class EmployeeDao {
	private static EmployeeDao employeeDao;
	
	private EmployeeDao() {
		
	}
	
	public static EmployeeDao getInstance() {
		if(employeeDao == null) {
			employeeDao = new EmployeeDao();
		}
		
		return employeeDao;
	}
	
	public boolean insertValues(Employee employee) {
		boolean isInsertVakuesSucessful = false;
		
		Connection connection = null;
		PreparedStatement prpStatement = null;

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/java_communication", "root", "8179");
			String sqlQuery = "INSERT INTO employee_details VALUES(?, ?, ?, ?, ?, ?)";
			prpStatement = connection.prepareStatement(sqlQuery);

			prpStatement.setInt(1, employee.getEmployeeId());
			prpStatement.setString(2, employee.getFirstName());
			prpStatement.setString(3, employee.getLastName());
			prpStatement.setString(4, employee.getDateOfJoining());
			prpStatement.setString(5, employee.getEmailAddress());
			prpStatement.setString(6, employee.getLoginPassword());
			
			int noOfRowsAffected = prpStatement.executeUpdate();
			
			if (noOfRowsAffected != 0) {
				isInsertVakuesSucessful = true;
			}
		} catch (ClassNotFoundException cnfEx) {
			cnfEx.printStackTrace();
		} catch (SQLException sqlEx) {
			sqlEx.printStackTrace();
		} finally {
			try {
				if (prpStatement != null) {
					prpStatement.close();
				}

				if (connection != null) {
					connection.close();
				}
			} catch (SQLException sqlEx) {
				sqlEx.printStackTrace();
			}
		}
		
		return isInsertVakuesSucessful;
	}
	
	public boolean searchEmployee(Employee employee) {
		boolean isSearchEmployeeSuccessful = false;
		
		Connection connection = null;
		PreparedStatement prpStatement = null;
		ResultSet resultSet = null;

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/java_communication", "root", "8179");
			String sqlQuery = "SELECT * FROM employee_details WHERE email_address=? AND password=?";
			prpStatement = connection.prepareStatement(sqlQuery);

			prpStatement.setString(1, employee.getEmailAddress());
			prpStatement.setString(2, employee.getLoginPassword());
			
			resultSet = prpStatement.executeQuery();
			
			if (resultSet.next()) {
				isSearchEmployeeSuccessful = true;
				
				employee.setEmployeeId(resultSet.getInt(1));
				employee.setFirstName(resultSet.getString(2));
				employee.setLastName(resultSet.getString(3));
				employee.setDateOfJoining(resultSet.getString(4));
			}
		} catch (ClassNotFoundException cnfEx) {
			cnfEx.printStackTrace();
		} catch (SQLException sqlEx) {
			sqlEx.printStackTrace();
		} finally {
			try {
				if (prpStatement != null) {
					prpStatement.close();
				}

				if (connection != null) {
					connection.close();
				}
			} catch (SQLException sqlEx) {
				sqlEx.printStackTrace();
			}
		}
		
		return isSearchEmployeeSuccessful;
	}
	
	public ArrayList<Employee> selectAllEmployees() {
		ArrayList<Employee> arrayList = new ArrayList<>();
		
		Connection connection = null;
		PreparedStatement prpStatement = null;
		ResultSet resultSet = null;

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/java_communication", "root", "8179");
			String sqlQuery = "SELECT * FROM employee_details";
			prpStatement = connection.prepareStatement(sqlQuery);

			
			resultSet = prpStatement.executeQuery();
			
			while(resultSet.next()) {
				Employee employee = new Employee();
				employee.setEmployeeId(resultSet.getInt(1));
				employee.setFirstName(resultSet.getString(2));
				employee.setLastName(resultSet.getString(3));
				employee.setDateOfJoining(resultSet.getString(4));
				employee.setEmailAddress(resultSet.getString(5));
				employee.setLoginPassword(resultSet.getString(6));
				
				
				arrayList.add(employee);
			}
		} catch (ClassNotFoundException cnfEx) {
			cnfEx.printStackTrace();
		} catch (SQLException sqlEx) {
			sqlEx.printStackTrace();
		} finally {
			try {
				if (prpStatement != null) {
					prpStatement.close();
				}

				if (connection != null) {
					connection.close();
				}
			} catch (SQLException sqlEx) {
				sqlEx.printStackTrace();
			}
		}
		
		return arrayList;
	}
	
	public boolean updatePassword(int employeeId, String newPassword) {
		boolean isUpdatePasswordSuccessfull = false;
		
		Connection connection = null;
		PreparedStatement prpStatement = null;

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/java_communication", "root", "8179");
			String sqlQuery = "UPDATE employee_details SET password=? WHERE employee_id=?";
			prpStatement = connection.prepareStatement(sqlQuery);

			prpStatement.setString(1, newPassword);
			prpStatement.setInt(2, employeeId);
			
			int noOfRowsAffected = prpStatement.executeUpdate();
			
			if(noOfRowsAffected != 0) {
				isUpdatePasswordSuccessfull = true;
			}
			
		} catch (ClassNotFoundException cnfEx) {
			cnfEx.printStackTrace();
		} catch (SQLException sqlEx) {
			sqlEx.printStackTrace();
		} finally {
			try {
				if (prpStatement != null) {
					prpStatement.close();
				}

				if (connection != null) {
					connection.close();
				}
			} catch (SQLException sqlEx) {
				sqlEx.printStackTrace();
			}
		}
		
		return isUpdatePasswordSuccessfull;
	}
	
	public boolean updateEmailId(int employeeId, String newEmailId) {
		boolean isUpdateEmailIdSuccessfull = false;
		
		Connection connection = null;
		PreparedStatement prpStatement = null;

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/java_communication", "root", "8179");
			String sqlQuery = "UPDATE employee_details SET email_address=? WHERE employee_id=?";
			prpStatement = connection.prepareStatement(sqlQuery);

			prpStatement.setString(1, newEmailId);
			prpStatement.setInt(2, employeeId);
			
			int noOfRowsAffected = prpStatement.executeUpdate();
			
			if(noOfRowsAffected != 0) {
				isUpdateEmailIdSuccessfull = true;
			}
			
		} catch (ClassNotFoundException cnfEx) {
			cnfEx.printStackTrace();
		} catch (SQLException sqlEx) {
			sqlEx.printStackTrace();
		} finally {
			try {
				if (prpStatement != null) {
					prpStatement.close();
				}

				if (connection != null) {
					connection.close();
				}
			} catch (SQLException sqlEx) {
				sqlEx.printStackTrace();
			}
		}
		
		return isUpdateEmailIdSuccessfull;
	}
	
	public boolean deleteEmployee(int employeeId) {
		boolean isDeleteEmployeeSuccessfull = false;
		
		Connection connection = null;
		PreparedStatement prpStatement = null;

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/java_communication", "root", "8179");
			String sqlQuery = "DELETE FROM employee_details WHERE employee_id=?";
			prpStatement = connection.prepareStatement(sqlQuery);

			prpStatement.setInt(1, employeeId);
			
			int noOfRowsAffected = prpStatement.executeUpdate();
			
			if(noOfRowsAffected != 0) {
				isDeleteEmployeeSuccessfull = true;
			}
			
		} catch (ClassNotFoundException cnfEx) {
			cnfEx.printStackTrace();
		} catch (SQLException sqlEx) {
			sqlEx.printStackTrace();
		} finally {
			try {
				if (prpStatement != null) {
					prpStatement.close();
				}

				if (connection != null) {
					connection.close();
				}
			} catch (SQLException sqlEx) {
				sqlEx.printStackTrace();
			}
		}
		
		return isDeleteEmployeeSuccessfull;
	}
}
