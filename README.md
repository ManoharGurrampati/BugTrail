# BugTrail

Role-based bug tracking web app (a mini Jira) built with Java, Servlets, JSP, JDBC and MySQL.

## Features

- Login and logout with role-based access (Admin, Manager, Developer, Tester)
- Admin creates users
- Manager creates projects, adds Developers and Testers, and assigns bugs
- Tester reports bugs with a priority
- Project members view the bugs in their projects
- Status workflow with a history of every change

## Bug workflow

| Who | From | To |
|---|---|---|
| Assigned Developer | OPEN | IN_PROGRESS |
| Assigned Developer | IN_PROGRESS | RESOLVED |
| Tester in the project | RESOLVED | CLOSED or OPEN |

A closed bug cannot be changed or reassigned. History rows are only added, never updated.

## Design

- Layers: servlets, services, DAOs, models
- Creating a project and reporting a bug each use two inserts that commit or roll back together
- A login filter, role filters and server-side project membership checks control access
- Database queries use prepared statements

## Setup

### Prerequisites

- JDK 21
- Maven
- Apache Tomcat
- MySQL Server, running locally, with a user that can create databases

### 1. Create the database

From the project root, run these two scripts in this order:

```bash
mysql -u <your_mysql_user> -p < database/schema.sql
mysql -u <your_mysql_user> -p < database/seed.sql
```

`schema.sql` creates the `bugtrail` database if it does not exist, then all six tables in dependency order: `users`, `projects`, `users_projects`, `bugs`, `bug_status_history`, `comments`.

`seed.sql` inserts four development users, one for each role. You can run it more than once, because existing rows are skipped.

### 2. Create your local `db.properties`

The real `db.properties` is gitignored so credentials never reach the repository. Copy the template:

```bash
cp src/main/resources/db.properties.example src/main/resources/db.properties
```

Then fill in the three keys:

| Key | Meaning |
|---|---|
| `db.url` | JDBC URL, e.g. `jdbc:mysql://localhost:3306/bugtrail` |
| `db.username` | Your MySQL username |
| `db.password` | Your MySQL password |

Never commit `db.properties`.

### 3. Check and run

In MySQL, confirm that all six tables exist:

```sql
USE bugtrail;
SHOW TABLES;
```

Run the tests with `mvn test`. Then import the project into Eclipse as a Maven project, run it on Tomcat and open `http://localhost:8080/BugTrail`.

## Development accounts

> **Development only.** `seed.sql` creates test accounts that share a known password.
> Never run it on a real or shared deployment.

All four accounts use the same password: `mani@123`

| Username | Role | Mail ID |
|---|---|---|
| devAdmin | ADMIN | admin@bugtrail.dev |
| devManager | MANAGER | manager@bugtrail.dev |
| devDev | DEVELOPER | developer@bugtrail.dev |
| devTester | TESTER | tester@bugtrail.dev |

Passwords are stored as BCrypt hashes, so these accounts work with the real login screen. Please do not delete these users, because test projects and project members refer to them.

## Session contract

The logged-in user is kept in the session as a small `SessionUser` object (`com.bugtrail.util`) holding only the username and role.

- Use `SessionUser.getLoginUser(request)` to find out who is logged in. It throws `NotLoggedInException` if nobody is, which usually means the URL is not covered by the access-control filter.
- Only the login servlet calls the writer method.
- Never store the full `User` object or its password in the session, and never read the logged-in user from the session directly.

## Not yet included

Comments (the table exists), dashboard, change password and bug editing.