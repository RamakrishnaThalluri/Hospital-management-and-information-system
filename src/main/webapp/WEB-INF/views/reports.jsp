<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="pageTitle" value="Reports & Insights"/>
<c:set var="pageSubtitle" value="Operational and financial analytical summary"/>
<c:set var="currentPage" value="reports"/>
<%@ include file="layout/header.jspf" %>

<c:if test="${not empty error}"><div class="alert alert-error">${error}</div></c:if>

<div class="grid-cards">
    <div class="stat-card"><div class="stat-label">Patients</div><div class="stat-value">${overview.patients}</div></div>
    <div class="stat-card"><div class="stat-label">Doctors</div><div class="stat-value">${overview.doctors}</div></div>
    <div class="stat-card"><div class="stat-label">Appointments</div><div class="stat-value">${overview.appointments}</div></div>
    <div class="stat-card"><div class="stat-label">Pending Bills</div><div class="stat-value">${overview.pendingBills}</div></div>
    <div class="stat-card"><div class="stat-label">Low Stock</div><div class="stat-value">${overview.lowStock}</div></div>
    <div class="stat-card"><div class="stat-label">Revenue</div><div class="stat-value">₹ ${overview.revenue}</div></div>
</div>

<div class="panel">
    <h3>Recent Appointments</h3>
    <div class="table-wrap">
        <table>
            <thead><tr><th>Code</th><th>Patient</th><th>Doctor</th><th>Date</th><th>Time</th><th>Status</th></tr></thead>
            <tbody>
            <c:forEach var="a" items="${appointments}">
                <tr>
                    <td>${a.appointmentCode}</td>
                    <td>${a.patientName}</td>
                    <td>${a.doctorName}</td>
                    <td>${a.appointmentDate}</td>
                    <td>${a.appointmentTime}</td>
                    <td>${a.status}</td>
                </tr>
            </c:forEach>
            </tbody>
        </table>
    </div>
</div>

<div class="panel">
    <h3>Billing Snapshot</h3>
    <div class="table-wrap">
        <table>
            <thead><tr><th>Bill Code</th><th>Patient</th><th>Total</th><th>Status</th><th>Method</th></tr></thead>
            <tbody>
            <c:forEach var="b" items="${bills}">
                <tr>
                    <td>${b.billCode}</td>
                    <td>${b.patientName}</td>
                    <td>${b.totalAmount}</td>
                    <td>${b.paymentStatus}</td>
                    <td>${b.paymentMethod}</td>
                </tr>
            </c:forEach>
            </tbody>
        </table>
    </div>
</div>

<%@ include file="layout/footer.jspf" %>
