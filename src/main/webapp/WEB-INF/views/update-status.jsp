<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Update Status - BugTrail</title>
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

.error {
	color: #b00020;
	text-align: center;
}
</style>
</head>
<body>
	<header>BugTrail - A mini Jira tool</header>
	<main>
		<h2>Update Status</h2>
		<p class="error">
			<c:out value="${error}" />
		</p>

		<c:if test="${not empty bug}">
			<p>
				<strong>Bug:</strong>
				<c:out value="${bug.title}" />
			</p>
			<p>
				<strong>Current status:</strong> ${bug.status}
			</p>

			<c:choose>
				<c:when test="${empty statuses}">
					<p>You have no status change available for this bug.</p>
				</c:when>
				<c:otherwise>
					<form
						action="${pageContext.request.contextPath}/bugs/update-status"
						method="post">
						<input type="hidden" name="bugId" value="${bug.bugId}"> <label
							for="status">New status</label> <select id="status" name="status">
							<c:forEach var="s" items="${statuses}">
								<option>${s}</option>
							</c:forEach>
						</select>
						<button type="submit">Update</button>
					</form>
				</c:otherwise>
			</c:choose>
		</c:if>
		<a href="${pageContext.request.contextPath}/bugs">Back to bugs</a>
	</main>
</body>
</html>