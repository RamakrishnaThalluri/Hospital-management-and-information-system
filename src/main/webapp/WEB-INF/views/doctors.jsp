<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="pageTitle" value="Doctor Management"/>
<c:set var="pageSubtitle" value="Maintain consultants, specialists and fees"/>
<c:set var="currentPage" value="doctors"/>
<%@ include file="layout/header.jspf" %>

<c:if test="${not empty error}"><div class="alert alert-error">${error}</div></c:if>

<div class="panel">
    <h3>Add New Doctor</h3>
    <form action="${pageContext.request.contextPath}/doctors" method="post" class="form-grid">
        <input type="hidden" name="action" value="add">
        <div><label>Full Name</label><input name="fullName" required></div>
        <div><label>Specialization</label><input name="specialization" required></div>
        <div><label>Phone</label><input name="phone"></div>
        <div><label>Email</label><input type="email" name="email"></div>
        <div><label>Consultation Fee</label><input type="number" step="0.01" name="consultationFee" required></div>
        <div><label>Availability</label><input name="availability" placeholder="Mon-Sat, 10:00-17:00"></div>
        <button type="submit">Add Doctor</button>
    </form>
</div>

<div class="panel">
    <h3>Doctor Directory</h3>
    <div class="table-wrap">
        <table>
            <thead>
            <tr>
                <th>Code</th><th>Name</th><th>Specialization</th><th>Phone</th><th>Email</th><th>Fee</th><th>Availability</th><th>Actions</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach var="d" items="${doctors}">
                <tr>
                    <form action="${pageContext.request.contextPath}/doctors" method="post">
                        <input type="hidden" name="id" value="${d.id}">
                        <td>${d.doctorCode}</td>
                        <td><input name="fullName" value="${d.fullName}" required></td>
                        <td><input name="specialization" value="${d.specialization}" required></td>
                        <td><input name="phone" value="${d.phone}"></td>
                        <td><input name="email" value="${d.email}"></td>
                        <td><input type="number" step="0.01" name="consultationFee" value="${d.consultationFee}" required></td>
                        <td><input name="availability" value="${d.availability}"></td>
                        <td>
                            <div class="actions">
                                <button name="action" value="update" type="submit">Update</button>
                                <button class="btn btn-danger" name="action" value="delete" type="submit" onclick="return confirmDelete('Delete this doctor?')">Delete</button>
                            </div>
                        </td>
                    </form>
                </tr>
            </c:forEach>
            </tbody>
        </table>
    </div>
</div>

<%@ include file="layout/footer.jspf" %>
