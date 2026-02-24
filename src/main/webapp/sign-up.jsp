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
<% 
	EmployeeService employeeService = EmployeeService.getInstance();
%>
	<jsp:useBean class="com.codegnan.javawebapp24022026.entity.Employee" id="employee" scope="session"></jsp:useBean>
	<jsp:setProperty name="employee" property="employeeId" param="eid"/>
	<jsp:setProperty name="employee" property="firstName" param="fName"/>
	<jsp:setProperty name="employee" property="lastName" param="lName"/>
	<jsp:setProperty name="employee" property="dateOfJoining" param="dob"/>
	<jsp:setProperty name="employee" property="emailAddress" param="email"/>
	<jsp:setProperty name="employee" property="loginPassword" param="password"/>

<%
	boolean signUpSuccessful = employeeService.isSignUpSuccessful(employee);
	if (signUpSuccessful) {
%>
	<span>Welcome <jsp:getProperty property="firstName" name="employee"/> <jsp:getProperty property="lastName" name="employee"/></span>
				
<%
	} else {
%>

	<span>Sign Up Failed.Please Try Again After sometime</span>
	
<%
	}
%>

</body>
</html>