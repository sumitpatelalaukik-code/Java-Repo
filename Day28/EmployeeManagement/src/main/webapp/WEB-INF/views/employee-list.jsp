<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Employees | Employee Management</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<header class="topbar">
    <a class="brand" href="${pageContext.request.contextPath}/dashboard">Employee<span>Hub</span></a>
    <div class="top-actions">
        <span class="muted">Hello, ${sessionScope.loggedInUser}</span>
        <form action="${pageContext.request.contextPath}/logout" method="post"><button class="btn secondary" type="submit">Logout</button></form>
    </div>
</header>
<div class="layout">
    <aside class="sidebar">
        <a href="${pageContext.request.contextPath}/dashboard">Dashboard</a>
        <a class="active" href="${pageContext.request.contextPath}/employees">Employee List</a>
        <a href="${pageContext.request.contextPath}/employees/add">Add Employee</a>
    </aside>
    <main class="content">
        <div class="page-heading">
            <div><p class="eyebrow">PEOPLE</p><h1>Employees</h1><p class="muted">View and manage your employee records.</p></div>
            <a class="btn primary" href="${pageContext.request.contextPath}/employees/add">+ Add employee</a>
        </div>
        <c:if test="${param.message == 'added'}"><div class="alert success">Employee added successfully.</div></c:if>
        <c:if test="${param.message == 'updated'}"><div class="alert success">Employee updated successfully.</div></c:if>
        <c:if test="${param.message == 'deleted'}"><div class="alert success">Employee deleted successfully.</div></c:if>
        <div class="panel table-wrap">
            <table>
                <thead><tr><th>ID</th><th>Name</th><th>Email</th><th>Department</th><th>Designation</th><th>Salary</th><th>Actions</th></tr></thead>
                <tbody>
                <c:forEach var="employee" items="${employees}">
                    <tr>
                        <td>${employee.id}</td><td><strong><c:out value="${employee.name}"/></strong></td>
                        <td><c:out value="${employee.email}"/></td><td><c:out value="${employee.department}"/></td>
                        <td><c:out value="${employee.designation}"/></td><td>${employee.salary}</td>
                        <td class="row-actions">
                            <a class="btn small secondary" href="${pageContext.request.contextPath}/employees/edit?id=${employee.id}">Edit</a>
                            <form action="${pageContext.request.contextPath}/employees/delete" method="post" onsubmit="return confirm('Delete this employee?');">
                                <input type="hidden" name="id" value="${employee.id}">
                                <button class="btn small danger" type="submit">Delete</button>
                            </form>
                        </td>
                    </tr>
                </c:forEach>
                <c:if test="${empty employees}"><tr><td colspan="7" class="empty">No employees found. Add your first employee.</td></tr></c:if>
                </tbody>
            </table>
        </div>
    </main>
</div>
</body>
</html>
