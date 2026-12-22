<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Create Project - BugTrail</title>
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

input, textarea {
	width: 100%;
	padding: 10px;
	margin-bottom: 16px;
	border: 1px solid #999;
	border-radius: 4px;
	font-family: inherit;
	font-size: 16px;
}

textarea {
	resize: vertical;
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
		<h2>Create Project</h2>
		<p class="message">
			<span class="error"><c:out value="${error}" /></span> <span
				class="success"><c:out value="${successMessage}" /></span>
		</p>

		<form
			action="${pageContext.request.contextPath}/manager/create-project"
			method="post">
			<label for="projectName">Project name</label> <input type="text"
				id="projectName" name="projectName" maxlength="150"
				value="<c:out value='${param.projectName}'/>" required> <label
				for="projectDesc">Project description</label>
			<textarea id="projectDesc" name="projectDesc" maxlength="300"
				rows="4" required><c:out value="${param.projectDesc}" /></textarea>

			<button type="submit">Create Project</button>
		</form>

		<a href="${pageContext.request.contextPath}/home">Back to home</a>
	</main>
</body>
</html>