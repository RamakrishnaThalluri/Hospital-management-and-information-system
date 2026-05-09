<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="pageTitle" value="Dashboard"/>
<c:set var="pageSubtitle" value="Real-time hospital operations overview"/>
<c:set var="currentPage" value="dashboard"/>
<%@ include file="layout/header.jspf" %>

<c:if test="${not empty error}">
    <div class="alert alert-error">${error}</div>
</c:if>

<div class="grid-cards">
    <div class="stat-card">
        <div class="stat-label">Total Patients</div>
        <div class="stat-value">${overview.patients}</div>
    </div>
    <div class="stat-card">
        <div class="stat-label">Doctors</div>
        <div class="stat-value">${overview.doctors}</div>
    </div>
    <div class="stat-card">
        <div class="stat-label">Appointments</div>
        <div class="stat-value">${overview.appointments}</div>
    </div>
    <div class="stat-card">
        <div class="stat-label">Pending Bills</div>
        <div class="stat-value">${overview.pendingBills}</div>
    </div>
    <div class="stat-card">
        <div class="stat-label">Low Stock Items</div>
        <div class="stat-value">${overview.lowStock}</div>
    </div>
    <div class="stat-card">
        <div class="stat-label">Paid Revenue</div>
        <div class="stat-value">₹ ${overview.revenue}</div>
    </div>
</div>

<div class="panel">
    <h3>Quick Access</h3>
    <div class="actions">
        <a class="btn" href="${pageContext.request.contextPath}/patients">Manage Patients</a>
        <a class="btn" href="${pageContext.request.contextPath}/appointments">Schedule Appointment</a>
        <a class="btn" href="${pageContext.request.contextPath}/billing">Create Bill</a>
        <a class="btn" href="${pageContext.request.contextPath}/inventory">Track Inventory</a>
    </div>
</div>

<div class="panel">
    <h3>System Notes</h3>
    <p class="page-subtitle">Use this HMIS to maintain patient records, doctor allocations, billing lifecycle and pharmacy/medical inventory in one place. Suitable for academic mini or major project demonstrations with structured modules.</p>
</div>

<%@ include file="layout/footer.jspf" %>
