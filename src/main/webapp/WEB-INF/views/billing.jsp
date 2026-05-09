<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="pageTitle" value="Billing & Payments"/>
<c:set var="pageSubtitle" value="Generate bills and manage collections"/>
<c:set var="currentPage" value="billing"/>
<%@ include file="layout/header.jspf" %>

<c:if test="${not empty error}"><div class="alert alert-error">${error}</div></c:if>

<div class="grid-cards">
    <div class="stat-card">
        <div class="stat-label">Paid Revenue</div>
        <div class="stat-value">₹ ${totalRevenue}</div>
    </div>
</div>

<div class="panel">
    <h3>Create New Bill</h3>
    <form action="${pageContext.request.contextPath}/billing" method="post" class="form-grid">
        <input type="hidden" name="action" value="add">
        <div>
            <label>Patient</label>
            <select name="patientId" required>
                <c:forEach var="p" items="${patientsDropdown}"><option value="${p.id}">${p.fullName}</option></c:forEach>
            </select>
        </div>
        <div><label>Appointment ID (Optional)</label><input type="number" name="appointmentId"></div>
        <div><label>Amount</label><input type="number" step="0.01" name="amount" required></div>
        <div><label>Tax</label><input type="number" step="0.01" name="tax" value="0" required></div>
        <div><label>Discount</label><input type="number" step="0.01" name="discount" value="0" required></div>
        <div>
            <label>Payment Status</label>
            <select name="paymentStatus"><option>PENDING</option><option>PAID</option></select>
        </div>
        <div>
            <label>Payment Method</label>
            <select name="paymentMethod"><option>CASH</option><option>CARD</option><option>UPI</option><option>INSURANCE</option></select>
        </div>
        <button type="submit">Create Bill</button>
    </form>
</div>

<div class="panel">
    <h3>Billing Ledger</h3>
    <div class="table-wrap">
        <table>
            <thead>
            <tr>
                <th>Code</th><th>Patient</th><th>Appointment</th><th>Amount</th><th>Tax</th><th>Discount</th><th>Total</th><th>Status</th><th>Method</th><th>Actions</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach var="b" items="${bills}">
                <tr>
                    <td>${b.billCode}</td>
                    <td>${b.patientName}</td>
                    <td>${b.appointmentId}</td>
                    <td>${b.amount}</td>
                    <td>${b.tax}</td>
                    <td>${b.discount}</td>
                    <td><strong>${b.totalAmount}</strong></td>
                    <td><span class="badge ${b.paymentStatus eq 'PAID' ? 'badge-paid' : 'badge-pending'}">${b.paymentStatus}</span></td>
                    <td>${b.paymentMethod}</td>
                    <td>
                        <form class="inline-form" action="${pageContext.request.contextPath}/billing" method="post">
                            <input type="hidden" name="action" value="payment">
                            <input type="hidden" name="id" value="${b.id}">
                            <select name="paymentStatus">
                                <option ${b.paymentStatus eq 'PENDING' ? 'selected' : ''}>PENDING</option>
                                <option ${b.paymentStatus eq 'PAID' ? 'selected' : ''}>PAID</option>
                            </select>
                            <select name="paymentMethod">
                                <option ${b.paymentMethod eq 'CASH' ? 'selected' : ''}>CASH</option>
                                <option ${b.paymentMethod eq 'CARD' ? 'selected' : ''}>CARD</option>
                                <option ${b.paymentMethod eq 'UPI' ? 'selected' : ''}>UPI</option>
                                <option ${b.paymentMethod eq 'INSURANCE' ? 'selected' : ''}>INSURANCE</option>
                            </select>
                            <button type="submit">Update</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
            </tbody>
        </table>
    </div>
</div>

<%@ include file="layout/footer.jspf" %>
