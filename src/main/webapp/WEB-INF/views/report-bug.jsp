<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Report Bug - BugTrail</title>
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
	max-width: 600px;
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

input, select, textarea {
	width: 100%;
	padding: 10px;
	margin-bottom: 16px;
	border: 1px solid #999;
	border-radius: 4px;
	font: inherit;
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
		<h2>Report Bug</h2>
		<p class="message">
			<span class="error"><c:out value="${error}" /></span> <span
				class="success"><c:out value="${successMessage}" /></span>
		</p>

		<form action="${pageContext.request.contextPath}/tester/report-bug"
			method="post">
			<label for="projectId">Project</label> <select id="projectId"
				name="projectId" required>
				<option value="">Select a project</option>
				<c:forEach var="p" items="${projects}">
					<option value="${p.projectId}"
						${p.projectId == param.projectId ? 'selected' : ''}>
						<c:out value="${p.projectName}" />
					</option>
				</c:forEach>
			</select> <label for="title">Title</label> <input type="text" id="title"
				name="title" maxlength="150" value="<c:out value='${param.title}'/>"
				required> <label for="desc">Description</label>
			<textarea id="desc" name="desc" maxlength="1000" rows="6" required><c:out
					value="${param.desc}" /></textarea>

			<label for="priority">Priority</label> <select id="priority"
				name="priority">
				<c:forTokens var="level" items="LOW,MEDIUM,HIGH,CRITICAL" delims=",">
					<option value="${level}"
						${level == param.priority ? 'selected' : ''}>${level}</option>
				</c:forTokens>
			</select>

			<button type="submit">Report Bug</button>
		</form>

		<a href="${pageContext.request.contextPath}/home">Back to home</a>
	</main>
</body>
</html>