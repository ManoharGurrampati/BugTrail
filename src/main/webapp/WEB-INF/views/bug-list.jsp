<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Bugs - BugTrail</title>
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
	max-width: 900px;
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

.table-wrap {
	overflow-x: auto;
	margin-bottom: 16px;
}

table {
	width: 100%;
	border-collapse: collapse;
}

th, td {
	padding: 10px;
	border: 1px solid #bbb;
	text-align: left;
}

th {
	background: #111;
	color: #fff;
}

tr:nth-child(even) {
	background: #eee;
}

a {
	color: #111;
}

.error {
	color: #b00020;
	text-align: center;
}
</style>
</head>
<body>
	<header>BugTrail - A mini Jira tool</header>
	<main>
		<h2>Bugs</h2>
		<p class="error">
			<c:out value="${error}" />
		</p>

		<form action="${pageContext.request.contextPath}/bugs" method="get">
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
			<button type="submit">Show bugs</button>
		</form>

		<c:if test="${not empty selectedProjectId}">
			<c:choose>
				<c:when test="${empty bugs}">
					<p>No bugs reported in this project.</p>
				</c:when>
				<c:otherwise>
					<div class="table-wrap">
						<table>
							<tr>
								<th>ID</th>
								<th>Title</th>
								<th>Priority</th>
								<th>Status</th>
								<th>Assigned to</th>
							</tr>
							<c:forEach var="bug" items="${bugs}">
								<tr>
									<td><c:choose>
											<c:when test="${sessionRole == 'MANAGER'}">
												<a
													href="${pageContext.request.contextPath}/manager/assign-bug?bugId=${bug.bugId}">${bug.bugId}</a>
											</c:when>
											<c:otherwise>${bug.bugId}</c:otherwise>
										</c:choose></td>
									<td><c:out value="${bug.title}" /></td>
									<td>${bug.priority}</td>
									<td><c:choose>
											<c:when
												test="${sessionRole == 'DEVELOPER' || sessionRole == 'TESTER'}">
												<a
													href="${pageContext.request.contextPath}/bugs/update-status?bugId=${bug.bugId}">${bug.status}</a>
											</c:when>
											<c:otherwise>${bug.status}</c:otherwise>
										</c:choose></td>
									<td><c:out value="${bug.assignedTo}" default="Unassigned" /></td>
								</tr>
							</c:forEach>
						</table>
					</div>
				</c:otherwise>
			</c:choose>
		</c:if>

		<a href="${pageContext.request.contextPath}/home">Back to home</a>
	</main>
</body>
</html>