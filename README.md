# BugTrail

Role-based bug tracking web app built with Java, Servlets, JSP, JDBC and MySQL.

## Database setup

### Prerequisites
- JDK 21
- Maven
- MySQL Server, running locally, with a user that can create databases.

### 1. Create the database and tables

From the project root, run the schema script. It creates the `bugtrail` database if it does not exist, then all six tables:

```bash
mysql -u YOUR_MYSQL_USER -p < database/schema.sql
```

The tables are created in dependency order: `users`, `projects`, `users_projects`, `bugs`, `bug_status_history`, `comments`.

### 2. Create your local db.properties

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

You should see all six tables. Then run the project's tests with:

```bash
mvn test
```