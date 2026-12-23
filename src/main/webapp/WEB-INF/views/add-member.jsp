<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Add Member - BugTrail</title>
<style>
* {
	box-sizing: border-box;
}

body {
	margin: 0;
	font-family: Arial, sans-serif;
	background: #e5e5e5;
	color: #111;
}

header {
	background: #111;
	color: #fff;
	padding: 16px;
	text-align: center;
	font-size: 30px;
}

main {
	width: 90%;
	max-width: 500px;
	margin: 30px auto;
	padding: 24px;
	background: #fff;
	border: 1px solid #999;
	border-radius: 6px;
}

h2 {
	margin-top: 0;
	text-align: center;
}

label {
	display: block;
	margin-bottom: 6px;
	font-weight: bold;
}

select {
	width: 100%;
	padding: 10px;
	margin-bottom: 16px;
	border: 1px solid #999;
	border-radius: 4px;
	font-size: 16px;
}

button {
	width: 100%;
	padding: 12px;
	margin-bottom: 16px;
	background: #111;
	color: #fff;
	border: none;
	border-radius: 4px;
	font-size: 16px;
	cursor: pointer;
}

button:hover {
	background: #444;
}

a {
	color: #111;
}

.message {
	text-align: center;
}

.error {
	color: #b00020;
}

.success {
	color: #1b7f2a;
}
</style>
</head>
<body>
	<header>BugTrail - A mini Jira tool</header>

	<main>
		<h2>Add Member</h2>
		<p class="message">
			<span class="error"><c:out value="${error}" /></span> <span
				class="success"><c:out value="${successMessage}" /></span>
		</p>

		<form action="${pageContext.request.contextPath}/manager/add-member"
			method="get">
			<label for="projectId">Project</label> <select id="projectId"
				name="projectId" required>
				<option value="">Select a project</option>
				<c:forEach var="p" items="${projects}">
					<option value="${p.projectId}"
						${p.projectId == selectedProjectId ? 'selected' : ''}>
						<c:out value="${p.projectName}" />
					</option>
				</c:forEach>
			</select>
			<button type="submit">Show users</button>
		</form>

		<c:if test="${not empty selectedProjectId}">
			<c:choose>
				<c:when test="${empty users}">
					<p>No users left to add to this project.</p>
				</c:when>
				<c:otherwise>
					<form
						action="${pageContext.request.contextPath}/manager/add-member"
						method="post">
						<input type="hidden" name="projectId" value="${selectedProjectId}">
						<label for="username">User</label> <select id="username"
							name="username" required>
							<option value="">Select a user</option>
							<c:forEach var="u" items="${users}">
								<option value="<c:out value='${u.userName}'/>">
									<c:out value="${u.userName}" /> (${u.role})
								</option>
							</c:forEach>
						</select>
						<button type="submit">Add member</button>
					</form>
				</c:otherwise>
			</c:choose>
		</c:if>

		<a href="${pageContext.request.contextPath}/home">Back to home</a>
	</main>
</body>
</html>