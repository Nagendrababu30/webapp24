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
	<jsp:useBean class="com.codegnan.javawebapp24022026.entity.Employee" id="employee" scope="session"></jsp:useBean>
	<jsp:setProperty property="emailAddress" name="employee" param="newemail"/>
	
<%
	EmployeeService employeeService = EmployeeService.getInstance();
	boolean isEmailIdUpdated = employeeService.isUpdateEmailSuccessful(employee.getEmployeeId(), employee.getEmailAddress());
	
	if(isEmailIdUpdated) {
		
%>

	<span>Updation Successful</span> <br>
	<a href="home-page.html">Sign Again</a>
	
<%
	} else {
		
%>

	<span>Updation Failed</span>
	
<%
	}
%>
	
</body>
</html>