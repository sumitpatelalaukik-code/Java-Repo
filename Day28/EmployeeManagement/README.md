**Java – JSP**

**1. JSP (JavaServer Pages)**

JSP is a server-side technology used to create dynamic web pages using HTML and Java.
- JSP stands for JavaServer Pages.
- It allows Java code and JSP tags to be used inside HTML pages.
- JSP is mainly used for the presentation layer (UI).
- JSP files have the .jsp extension.
- JSP runs on a Servlet Container such as Apache Tomcat.
Example: welcome.jsp
<html>
<body>
    <h2>Welcome to JSP!</h2>

    <%
        String name = "Sumit";
    %>

    <h3>Hello, <%= name %></h3>
</body>
</html>

Output: Hello, Sumit


**2. JSP Lifecycle**

The JSP lifecycle describes how a JSP page is converted and executed by the web server.
Main steps:
1. Translation: JSP page is converted into a Servlet Java source file.
2. Compilation: Generated Java source is compiled into a .class file.
3. Class Loading: Servlet class is loaded into memory.
4. Instantiation: Servlet object is created.
5. Initialization (jspInit()): Called once to initialize the JSP.
6. Request Processing (_jspService()): Called for every request to generate the response.
7. Destruction (jspDestroy()): Called before the JSP Servlet is removed.
Lifecycle order:

JSP → Servlet → Compilation → Loading → Initialization → Request Processing → Destruction


**3. JSP vs Servlet**

Both JSP and Servlet are Java technologies used to develop dynamic web applications.
JSP	Servlet
HTML-centric	Java-centric
Mainly used for presentation	Mainly used for request processing
Easier to write HTML	HTML is generated using Java code
File extension .jsp	Java class .java
Automatically translated into a Servlet	Written directly as a Java class
Supports JSP tags and EL	Uses Java methods and APIs

Example:
- JSP: Displays a login form or dashboard.
- Servlet: Processes login details and communicates with the database.
In real projects: Servlet handles business/request processing, while JSP displays the result to the user.


**4. JSTL (JSP Standard Tag Library)**

JSTL is a collection of standard tags that simplifies JSP development by reducing Java scriptlet code.
It provides tags for common tasks like conditions, loops, formatting and database operations.

Common JSTL tag libraries:
Library	Purpose	Prefix
Core	Conditions, loops, variables	c
Formatting	Date, number, internationalization	fmt
Functions	String operations	fn
SQL	Database-related operations	sql
XML	XML processing	x

Example – Core JSTL:
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<c:set var="name" value="Sumit"/>

<h2>Hello, <c:out value="${name}"/></h2>

<c:if test="${10 > 5}">
    <p>Condition is true</p>
</c:if>

Common JSTL tags:
- <c:out> – Displays a value.
- <c:set> – Creates or sets a variable.
- <c:if> – Executes content when a condition is true.
- <c:choose> – Provides multiple conditions.
- <c:forEach> – Loops through items.
- <c:remove> – Removes a variable.
Note: In modern Jakarta-based projects, JSTL dependencies must be added separately. The example above uses the Jakarta Tags 3.0 core URI.


**5. Expression Language (EL)**

Expression Language (EL) is used in JSP to access and display data without writing Java scriptlet code.
- Uses ${} syntax.
- Makes JSP pages cleaner and easier to understand.
- Can access request, session and application attributes.
- Works with JavaBean properties, collections and implicit objects.
Example:
<h2>Welcome ${username}</h2>

If the request contains an attribute:
request.setAttribute("username", "Sumit");

JSP displays:
Welcome Sumit

Important EL Implicit Objects
Object	Purpose
param	Accesses request parameters
paramValues	Accesses multiple parameter values
requestScope	Accesses request attributes
sessionScope	Accesses session attributes
applicationScope	Accesses application attributes
cookie	Accesses cookies
header	Accesses request headers
pageContext	Accesses JSP page context

Example:
<p>Name: ${param.name}</p>

<p>Username: ${sessionScope.username}</p>