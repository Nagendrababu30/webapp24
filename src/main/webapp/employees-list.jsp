<!DOCTYPE html>
<%@page import="com.codegnan.javawebapp24022026.service.EmployeeService"%>
<%@page import="com.codegnan.javawebapp24022026.entity.Employee"%>
<%@page import="java.util.ArrayList"%>

<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
			
	<table border="1px">
		<tr>
			<th>Id</th>
			<th>First Name</th>
			<th>Last Name</th>
			<th>Date Of Joining</th>
			<th>Email Address</th>
			<th>Password</th>
		</tr>
<%
	EmployeeService employeeService = EmployeeService.getInstance();
	ArrayList<Employee> arrayList = employeeService.employeeList();
	
	for(Employee employee: arrayList) {
		
%>
		<tr>
			<td> <%= employee.getEmployeeId() %> </td>
			<td> <%= employee.getFirstName() %> </td>
			<td> <%= employee.getLastName() %> </td>
			<td> <%= employee.getDateOfJoining() %> </td>
			<td> <%= employee.getEmailAddress() %> </td>
			<td> <%= employee.getLoginPassword() %> </td>
			<td> <a href="delete-employee-process.jsp?eid=<%= employee.getEmployeeId() %>">Delete</a> </td>
		</tr>

<%				
	}
%>
	</table>

</body>
</html>