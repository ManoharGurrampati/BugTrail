<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>BugTrail - Home</title>
<style>
body {
	margin: 0;
	font-family: Arial, sans-serif;
	background: #ececec;
	color: #111;
}

header {
	background: #111;
	color: #fff;
	padding: 18px 30px;
	font-size: 30px;
	display: grid;
	grid-template-columns: 1fr auto 1fr;
	align-items: center;
	text-align: center;
}

header span {
	grid-column: 2;
}

header form {
	grid-column: 3;
	justify-self: end;
	margin: 0;
}

header button {
	padding: 8px 18px;
	background: #fff;
	color: #111;
	border: none;
	border-radius: 4px;
	font-size: 15px;
	cursor: pointer;
}

header button:hover {
	background: #ccc;
}

#banner {
	box-sizing: border-box;
	width: 90%;
	max-width: 900px;
	margin: 40px auto 20px auto;
	padding: 30px;
	background: #d9d9d9;
	border-radius: 8px;
}

#banner h2 {
	margin: 0 0 10px 0;
	font-size: 30px;
}

#banner p {
	margin: 0;
	font-size: 16px;
}

.btn {
	margin-top: 10px;
	display: inline-block;
	padding: 10px 18px;
	background: #111;
	color: #fff;
	text-decoration: none;
	border-radius: 4px;
}

.btn:hover {
	background: #444;
}

#content {
	box-sizing: border-box;
	width: 90%;
	max-width: 900px;
	margin: 0 auto 40px auto;
	padding: 30px;
	background: #fff;
	border: 1px solid #bbb;
	border-radius: 8px;
	font-size: 16px;
	line-height: 1.5;
}

@media ( max-width : 700px) {
	header {
		grid-template-columns: 1fr;
		gap: 10px;
	}
	header span, header form {
		grid-column: 1;
		justify-self: center;
	}
}

@media ( max-width : 480px) {
	header {
		padding: 14px 15px;
		font-size: 18px;
	}
	#banner {
		margin-top: 20px;
		padding: 20px;
	}
	#banner h2 {
		font-size: 24px;
	}
	#content {
		padding: 20px;
	}
}
</style>
</head>
<body>

	<header>
		<span>BugTrail - A mini Jira tool</span>
		<form action="${pageContext.request.contextPath}/logout" method="post">
			<button type="submit">Log out</button>
		</form>
	</header>

	<div id="banner">
		<h2>
			Welcome,
			<c:out value="${username}" />
		</h2>
		<p>
			Role:
			<c:out value="${role}" />
		</p>
		<c:if test="${role == 'ADMIN'}">
			<a class="btn"
				href="${pageContext.request.contextPath}/admin/users/create">Create
				user</a>
		</c:if>
		<c:if test="${role == 'MANAGER'}">
			<a class="btn"
				href="${pageContext.request.contextPath}/manager/create-project">Create
				Project</a>
			
				<a class="btn"
				href="${pageContext.request.contextPath}/manager/add-member">Add Member</a>
		</c:if>
		<c:if test="${role == 'TESTER'}">
			<a class="btn"
				href="${pageContext.request.contextPath}/tester/report-bug">Report Bug</a>
		</c:if>
		
		<a class="btn"
				href="${pageContext.request.contextPath}/bugs">Bug List</a>
	</div>

	<div id="content">You are logged in. Your projects and bugs will
		appear here.</div>

</body>
</html>