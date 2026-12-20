# BugTrail
Role-based bug tracking web app built with Java, Servlets, JSP, JDBC and  MySQL
## Database setup

### Prerequisites
- JDK 21
- Maven
- MySQL Server, running locally, with a user that can create databases

### 1. Create the database and tables
From the project root, run the schema script. It creates the `bugtrail` database if it does not exist, then all six tables:

```bash
mysql -u <your_mysql_user> -p < database/schema.sql
```

The tables are created in dependency order: `users`, `projects`, `users_projects`, `bugs`, `bug_status_history`, `comments`.

### 2. Create your local `db.properties`
The real `db.properties` is gitignored so credentials never reach the repository. Copy the template:

```bash
cp src/main/resources/db.properties.example src/main/resources/db.properties
```

Then open `src/main/resources/db.properties` and fill in the three keys:

| Key | Meaning |

|---|---|

| `db.url` | JDBC URL of your database, e.g. `jdbc:mysql://localhost:3306/bugtrail` |

| `db.username` | Your MySQL username |

| `db.password` | Your MySQL password |

Never commit `db.properties`.

### 3. Check that it works
In MySQL, confirm the tables exist:

```sql
USE bugtrail;
SHOW TABLES;
```

You should see all six tables. Then run the project's tests with `mvn test`.

## Database Setup

Run these two scripts, in this order, against your local MySQL server.

1. `database/schema.sql` creates the database and all tables.
2. `database/seed.sql` inserts four development users, one for each role.

You can run `seed.sql` more than once. Rows that already exist are skipped, so you will not get duplicate errors.

> **Development only.** `seed.sql` creates test accounts that share a known password.
> Never run it on a real or shared deployment.

### Development accounts

All four accounts use the same password: `mani@123`

| Username | Role | Mail ID |
|---|---|---|
| devAdmin | ADMIN | admin@bugtrail.dev |
| devManager | MANAGER | manager@bugtrail.dev |
| devDev | DEVELOPER | developer@bugtrail.dev |
| devTester | TESTER | tester@bugtrail.dev |

Passwords are stored as BCrypt hashes, so these accounts work with the real login screen. Please do not delete these users. Test projects and project members refer to them, so deleting them would break those records.

### Session contract

The logged-in user is kept in the session as a small `SessionUser` object (`com.bugtrail.util`) holding only the username and role.

- Use `SessionUser.getLoginUser(request)` to find out who is logged in. It throws `NotLoggedInException` if nobody is, which usually means the URL is not covered by the access-control filter.
- Only the login servlet calls the writer method.
- Never read the session directly and never store the full `User` object or its password in it.