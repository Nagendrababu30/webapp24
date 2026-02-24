<%@page import="com.codegnan.javawebapp24022026.service.EmployeeService"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<jsp:useBean class="com.codegnan.javawebapp24022026.entity.Employee" id="employee" scope="session"/>
	<jsp:setProperty property="loginPassword" name="employee" param="newpassword"/>
	
<%
	EmployeeService employeeService = EmployeeService.getInstance();
	boolean isUpdateSuccessful = employeeService.isUpdatePasswordSuccessful(employee.getEmployeeId(), employee.getLoginPassword());
	
	if(isUpdateSuccessful) {
		session.invalidate();	
%>

	<a href="home-page.html">Sign in Again</a>
	
<%
	} else {
		
%>

	<span>Updation Failed. Please Try Again</span>
	<a href="change-password-form.html">Try Again</a>
	
<%
	}
%>
</body>
</html>