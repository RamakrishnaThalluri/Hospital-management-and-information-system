<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="pageTitle" value="Appointment Scheduling"/>
<c:set var="pageSubtitle" value="Schedule, track and complete consultations"/>
<c:set var="currentPage" value="appointments"/>
<%@ include file="layout/header.jspf" %>

<c:if test="${not empty error}"><div class="alert alert-error">${error}</div></c:if>

<div class="panel">
    <h3>Book Appointment</h3>
    <form action="${pageContext.request.contextPath}/appointments" method="post" class="form-grid">
        <input type="hidden" name="action" value="add">
        <div>
            <label>Patient</label>
            <select name="patientId" required>
                <c:forEach var="p" items="${patientsDropdown}"><option value="${p.id}">${p.fullName}</option></c:forEach>
            </select>
        </div>
        <div>
            <label>Doctor</label>
            <select name="doctorId" required>
                <c:forEach var="d" items="${doctorsDropdown}"><option value="${d.id}">${d.fullName}</option></c:forEach>
            </select>
        </div>
        <div><label>Date</label><input type="date" name="appointmentDate" required></div>
        <div><label>Time</label><input type="time" name="appointmentTime" required></div>
        <div><label>Reason</label><textarea name="reason"></textarea></div>
        <button type="submit">Schedule Appointment</button>
    </form>
</div>

<div class="panel">
    <h3>Appointment Queue</h3>
    <div class="table-wrap">
        <table>
            <thead>
            <tr>
                <th>Code</th><th>Patient</th><th>Doctor</th><th>Date</th><th>Time</th><th>Reason</th><th>Status</th><th>Actions</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach var="a" items="${appointments}">
                <tr>
                    <td>${a.appointmentCode}</td>
                    <td>${a.patientName}</td>
                    <td>${a.doctorName}</td>
                    <td>${a.appointmentDate}</td>
                    <td>${a.appointmentTime}</td>
                    <td>${a.reason}</td>
                    <td>
                        <span class="badge ${a.status eq 'COMPLETED' ? 'badge-completed' : (a.status eq 'CANCELLED' ? 'badge-cancelled' : 'badge-scheduled')}">${a.status}</span>
                    </td>
                    <td>
                        <div class="actions">
                            <form class="inline-form" action="${pageContext.request.contextPath}/appointments" method="post">
                                <input type="hidden" name="action" value="status">
                                <input type="hidden" name="id" value="${a.id}">
                                <select name="status">
                                    <option ${a.status eq 'SCHEDULED' ? 'selected' : ''}>SCHEDULED</option>
                                    <option ${a.status eq 'COMPLETED' ? 'selected' : ''}>COMPLETED</option>
                                    <option ${a.status eq 'CANCELLED' ? 'selected' : ''}>CANCELLED</option>
                                </select>
                                <button type="submit">Save</button>
                            </form>
                            <form action="${pageContext.request.contextPath}/appointments" method="post">
                                <input type="hidden" name="action" value="delete">
                                <input type="hidden" name="id" value="${a.id}">
                                <button class="btn btn-danger" type="submit" onclick="return confirmDelete('Delete this appointment?')">Delete</button>
                            </form>
                        </div>
                    </td>
                </tr>
            </c:forEach>
            </tbody>
        </table>
    </div>
</div>

<%@ include file="layout/footer.jspf" %>
