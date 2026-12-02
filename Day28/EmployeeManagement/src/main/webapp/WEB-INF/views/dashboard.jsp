<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Dashboard | Employee Management</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<header class="topbar">
    <a class="brand" href="${pageContext.request.contextPath}/dashboard">Employee<span>Hub</span></a>
    <div class="top-actions">
        <span class="muted">Hello, ${sessionScope.loggedInUser}</span>
        <form action="${pageContext.request.contextPath}/logout" method="post">
            <button class="btn secondary" type="submit">Logout</button>
        </form>
    </div>
</header>
<div class="layout">
    <aside class="sidebar">
        <a class="active" href="${pageContext.request.contextPath}/dashboard">Dashboard</a>
        <a href="${pageContext.request.contextPath}/employees">Employee List</a>
        <a href="${pageContext.request.contextPath}/employees/add">Add Employee</a>
    </aside>
    <main class="content">
        <div class="page-heading">
            <div><p class="eyebrow">OVERVIEW</p><h1>Dashboard</h1><p class="muted">Here's what's happening in your organization.</p></div>
        </div>
        <section class="stats-grid">
            <div class="stat-card"><p class="muted">Total employees</p><div class="stat-number">${employeeCount}</div><p class="muted">Employees currently registered</p></div>
        </section>
        <section class="panel">
            <h2>Quick actions</h2>
            <p class="muted">Manage your employee records from one place.</p>
            <div class="actions">
                <a class="btn primary" href="${pageContext.request.contextPath}/employees">View employees</a>
                <a class="btn secondary" href="${pageContext.request.contextPath}/employees/add">Add employee</a>
            </div>
        </section>
    </main>
</div>
</body>
</html>
