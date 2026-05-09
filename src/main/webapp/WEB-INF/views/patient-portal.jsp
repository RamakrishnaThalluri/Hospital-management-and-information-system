<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Patient Portal</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
</head>
<body>
<div class="auth-wrapper" style="padding-top: 18px;">
    <div style="width: 100%; max-width: 1200px;">
        <section class="topbar">
            <div>
                <div class="page-title">Patient Portal</div>
                <div class="page-subtitle">Welcome ${sessionScope.loggedInPatient.fullName} (${sessionScope.loggedInPatient.patientCode})</div>
            </div>
            <div class="actions">
                <a class="btn btn-secondary" href="${pageContext.request.contextPath}/patient-logout">Logout</a>
                <a class="btn" href="${pageContext.request.contextPath}/login.jsp">Admin Area</a>
            </div>
        </section>

        <div class="grid-cards">
            <div class="stat-card" style="grid-column: span 2;">
                <div class="stat-label">Online Appointment Assistant</div>
                <img class="animated-image float-image" src="${pageContext.request.contextPath}/assets/images/hospital.svg" alt="Hospital">
            </div>
            <div class="stat-card">
                <div class="stat-label">Total Appointments</div>
                <div class="stat-value">${appointmentsCount}</div>
            </div>
        </div>

        <c:if test="${not empty error}">
            <div class="alert alert-error">${error}</div>
        </c:if>
        <c:if test="${not empty success}">
            <div class="alert alert-success">${success}</div>
        </c:if>

        <div class="panel">
            <h3>Book New Appointment</h3>
            <form class="form-grid" action="${pageContext.request.contextPath}/patient-portal" method="post">
                <div>
                    <label>Select Doctor</label>
                    <select name="doctorId" required>
                        <c:forEach var="d" items="${doctorsDropdown}">
                            <option value="${d.id}">${d.fullName}</option>
                        </c:forEach>
                    </select>
                </div>
                <div><label>Appointment Date</label><input type="date" name="appointmentDate" required></div>
                <div><label>Appointment Time</label><input type="time" name="appointmentTime" required></div>
                <div><label>Reason</label><textarea name="reason" placeholder="Describe symptoms or consultation purpose"></textarea></div>
                <button type="submit">Book Appointment</button>
            </form>
        </div>

        <div class="panel">
            <h3>My Appointments</h3>
            <div class="table-wrap">
                <table>
                    <thead>
                    <tr>
                        <th>Appointment Code</th>
                        <th>Doctor</th>
                        <th>Date</th>
                        <th>Time</th>
                        <th>Reason</th>
                        <th>Status</th>
                    </tr>
                    </thead>
                    <tbody>
                    <c:forEach var="a" items="${appointments}">
                        <tr>
                            <td>${a.appointmentCode}</td>
                            <td>${a.doctorName}</td>
                            <td>${a.appointmentDate}</td>
                            <td>${a.appointmentTime}</td>
                            <td>${a.reason}</td>
                            <td>
                                <span class="badge ${a.status eq 'COMPLETED' ? 'badge-completed' : (a.status eq 'CANCELLED' ? 'badge-cancelled' : 'badge-scheduled')}">${a.status}</span>
                            </td>
                        </tr>
                    </c:forEach>
                    </tbody>
                </table>
            </div>
        </div>
    </div>
</div>
</body>
</html>
