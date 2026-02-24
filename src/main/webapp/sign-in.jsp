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
	<jsp:setProperty name="employee" property="emailAddress" param="email"/>
	<jsp:setProperty name="employee" property="loginPassword" param="password"/>

<% 
	EmployeeService employeeService = EmployeeService.getInstance();
	boolean isSearchEmployeeSuccessful = employeeService.isSignInSuccessful(employee);
	if (isSearchEmployeeSuccessful) {
				
%>
				
		<span>Welcome <jsp:getProperty name="employee" property="firstName"/> <jsp:getProperty name="employee" property="lastName"/></span>
		<a href="change-password-form.html">Update Password</a>
		<a href="change-emailid-form.html">Update Email Id</a>
	
				
<%
	} else {
%>

		<span>Invalid Access</span>
<%
	}

%>
</body>
</html>