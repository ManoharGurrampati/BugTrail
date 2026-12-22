<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>BugTrail - A mini Jira tool</title>
<style>
* {
	box-sizing: border-box;
	margin: 0;
	padding: 0;
}

body {
	font-family: Arial, sans-serif;
	background: #e5e5e5;
	color: #111;
	line-height: 1.5;
}

nav {
	background: #111;
	color: #fff;
	padding: 14px 30px;
	display: flex;
	justify-content: space-between;
	align-items: center;
}

nav .brand {
	font-size: 24px;
	font-weight: bold;
}

.btn {
	display: inline-block;
	padding: 10px 22px;
	background: #fff;
	color: #111;
	text-decoration: none;
	border-radius: 4px;
	font-weight: bold;
}

.btn:hover {
	background: #ccc;
}

.btn.dark {
	background: #111;
	color: #fff;
}

.btn.dark:hover {
	background: #444;
}

.hero {
	display: flex;
	align-items: center;
	gap: 40px;
	flex-wrap: wrap;
	max-width: 1000px;
	margin: 0 auto;
	padding: 60px 30px;
}

.hero-text {
	flex: 3 1 340px;
}

.hero-text h1 {
	font-size: 42px;
	margin-bottom: 14px;
}

.hero-text p {
	font-size: 18px;
	color: #333;
	margin-bottom: 24px;
}

.hero-logo {
	flex: 2 1 220px;
	text-align: center;
}

.hero-logo img {
	max-width: 100%;
	height: auto;
	border-radius: 8px;
}

.features {
	background: #d6d6d6;
	padding: 50px 30px;
}

.features h2 {
	text-align: center;
	margin-bottom: 30px;
}

.cards {
	max-width: 1000px;
	margin: 0 auto;
	display: grid;
	gap: 20px;
	grid-template-columns: repeat(auto-fit, minmax(220px, 1fr));
}

.card {
	background: #fff;
	border: 1px solid #bbb;
	border-radius: 8px;
	padding: 22px;
}

.card h3 {
	margin-bottom: 8px;
}

.card p {
	color: #333;
}

.roles {
	max-width: 1000px;
	margin: 0 auto;
	padding: 50px 30px;
}

.roles h2 {
	text-align: center;
	margin-bottom: 24px;
}

.role-list {
	display: flex;
	flex-wrap: wrap;
	gap: 14px;
	justify-content: center;
}

.role {
	background: #fff;
	border: 1px solid #999;
	border-radius: 20px;
	padding: 8px 18px;
	font-weight: bold;
}

.cta {
	background: #111;
	color: #fff;
	text-align: center;
	padding: 40px 30px;
}

.cta h2 {
	margin-bottom: 16px;
}

footer {
	text-align: center;
	padding: 18px;
	color: #555;
	font-size: 14px;
}

@media ( max-width : 600px) {
	nav .brand {
		font-size: 18px;
	}
	.hero {
		padding: 30px 20px;
	}
	.hero-text h1 {
		font-size: 30px;
	}
}
</style>
</head>
<body>

	<nav>
		<span class="brand">BugTrail</span> <a class="btn"
			href="${pageContext.request.contextPath}/login">Login</a>
	</nav>

	<section class="hero">
		<div class="hero-text">
			<h1>Track every bug, from report to close.</h1>
			<p>BugTrail is a simple bug tracker for small teams. Report
				issues, assign them, follow their status and keep the whole team on
				the same page.</p>
			<a class="btn dark" href="${pageContext.request.contextPath}/login">Login
				to get started</a>
		</div>
		<div class="hero-logo">
			<img
				src="${pageContext.request.contextPath}/images/BugTrail_Logo.jpg"
				alt="BugTrail logo">
		</div>
	</section>

	<section class="features">
		<h2>What you can do</h2>
		<div class="cards">
			<div class="card">
				<h3>Report bugs</h3>
				<p>Log a bug with a title, description and priority in a few
					seconds.</p>
			</div>
			<div class="card">
				<h3>Follow the status</h3>
				<p>Every bug moves from Open to In Progress, Resolved and
					Closed, with a history.</p>
			</div>
			<div class="card">
				<h3>Work in projects</h3>
				<p>Managers set up projects and add members, so people see only
					their own work.</p>
			</div>
			<div class="card">
				<h3>Discuss with comments</h3>
				<p>Keep questions and fixes together with the bug they belong
					to.</p>
			</div>
		</div>
	</section>

	<section class="roles">
		<h2>Built for every role</h2>
		<div class="role-list">
			<span class="role">Admin</span> <span class="role">Manager</span> <span
				class="role">Developer</span> <span class="role">Tester</span>
		</div>
	</section>

	<section class="cta">
		<h2>Ready to track your first bug?</h2>
		<a class="btn" href="${pageContext.request.contextPath}/login">Login</a>
	</section>

	<footer>&copy; BugTrail, a mini Jira tool</footer>

</body>
</html>