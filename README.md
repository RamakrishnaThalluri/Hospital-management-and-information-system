# Hospital Management and Information System (HMIS)

A complete academic project built using:
- Java 17
- JSP + Servlets (Jakarta, Tomcat 10.1.52 compatible)
- PostgreSQL (pgAdmin)
- HTML, CSS, JavaScript

## Modules Included
- Authentication (Login/Register/Logout)
- Patient portal authentication (Patient Login/Register/Logout)
- Dashboard with live statistics
- Patient management (add/update/delete)
- Doctor management (add/update/delete)
- Appointment scheduling and status tracking
- Billing and payment updates
- Inventory and stock management
- Reports and analytics view
- Patient self-service appointment booking and history

## Database Setup (pgAdmin)
1. Create database: `hmis_db`
2. Open and run: `database/schema.sql`
3. Default login:
   - Email: `admin@hmis.com`
   - Password: `admin123`
4. For existing databases created before patient portal update:
   - Re-run `database/schema.sql` to create `patient_users` table.

## Configure DB Connection
Update file: `src/main/resources/db.properties`

```properties
db.url=jdbc:postgresql://localhost:5432/hmis_db
db.username=postgres
db.password=postgres
```

## Run in Eclipse IDE with Tomcat 10.1.52
1. Open Eclipse IDE for Enterprise Java.
2. Import project:
   - `File -> Import -> Maven -> Existing Maven Projects`
   - Select project folder: `hmis`
3. Right click project -> `Maven -> Update Project` (check `Force Update of Snapshots/Releases`).
4. Add Apache Tomcat 10.1.52 in Eclipse Server Runtime.
5. Ensure deployment includes Maven libraries:
   - `Project -> Properties -> Deployment Assembly`
   - Confirm `Maven Dependencies` is present.
6. Right click project -> `Run As -> Run on Server`.
7. Open:
   - `http://localhost:8080/hmis/login.jsp`
   - `http://localhost:8080/hmis/patient-login.jsp`

## If you see JSTL ClassNotFoundException
If the server shows `jakarta.servlet.jsp.jstl.core.ConditionalTagSupport` class not found:
1. Remove app from Tomcat server in Eclipse.
2. Clean project: `Project -> Clean`.
3. `Maven -> Update Project` again.
4. Re-add project to server and start.

This project now also bundles the required JSTL and PostgreSQL JDBC jars under `src/main/webapp/WEB-INF/lib` so JSP taglibs and database login/register flows keep working even if Eclipse skips `Maven Dependencies` during deployment.

## Notes
- Code is fully commented for learning and viva explanation.
- This project uses standard JSP/Servlet architecture (DAO + Model + Servlet + JSP).
- Styling is production-inspired with responsive behavior.
