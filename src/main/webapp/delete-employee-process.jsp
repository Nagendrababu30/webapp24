<%@page import="com.codegnan.javawebapp24022026.service.EmployeeService"%>
<%@page import="com.codegnan.javawebapp24022026.entity.Employee"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<jsp:useBean class="com.codegnan.javawebapp24022026.entity.Employee" id="employee"></jsp:useBean>
	<jsp:setProperty property="employeeId" name="employee" param="eid"/>
	
<%
	EmployeeService employeeService = EmployeeService.getInstance();
	boolean isDeleteEmployeeSuccessful = employeeService.isDeleteEmployeeSuccessful(employee.getEmployeeId());
	
	if(isDeleteEmployeeSuccessful) {

%>

	<span>Deletion Successful</span>
	<a href="employees-list.jsp">Employee List</a>
	
<%
	} else {
%>

	<span>Deletion Failed</span>
	<a href="delete-employee-form">Try Again</a>
	
<%
	}
%>

</body>
</html>