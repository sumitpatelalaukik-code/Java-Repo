<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8"><meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Add Employee | Employee Management</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<header class="topbar"><a class="brand" href="${pageContext.request.contextPath}/dashboard">Employee<span>Hub</span></a>
<div class="top-actions"><span class="muted">Hello, ${sessionScope.loggedInUser}</span><form action="${pageContext.request.contextPath}/logout" method="post"><button class="btn secondary">Logout</button></form></div></header>
<div class="layout"><aside class="sidebar"><a href="${pageContext.request.contextPath}/dashboard">Dashboard</a><a href="${pageContext.request.contextPath}/employees">Employee List</a><a class="active" href="${pageContext.request.contextPath}/employees/add">Add Employee</a></aside>
<main class="content"><div class="page-heading"><div><p class="eyebrow">EMPLOYEE RECORDS</p><h1>Add employee</h1><p class="muted">Enter the employee's details below.</p></div></div>
<div class="panel form-panel">
<% if (request.getAttribute("error") != null) { %><div class="alert error"><%= request.getAttribute("error") %></div><% } %>
<form action="${pageContext.request.contextPath}/employees/add" method="post" class="employee-form">
<label>Full name</label><input type="text" name="name" required maxlength="100">
<label>Email</label><input type="email" name="email" required maxlength="120">
<label>Department</label><input type="text" name="department" required maxlength="80">
<label>Designation</label><input type="text" name="designation" required maxlength="100">
<label>Salary</label><input type="number" name="salary" min="0" step="0.01" required>
<div class="actions"><button class="btn primary" type="submit">Save employee</button><a class="btn secondary" href="${pageContext.request.contextPath}/employees">Cancel</a></div>
</form></div></main></div></body></html>
