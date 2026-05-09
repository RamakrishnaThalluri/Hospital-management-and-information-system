<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="pageTitle" value="Patient Management"/>
<c:set var="pageSubtitle" value="Create and maintain complete patient profiles"/>
<c:set var="currentPage" value="patients"/>
<%@ include file="layout/header.jspf" %>

<c:if test="${not empty error}"><div class="alert alert-error">${error}</div></c:if>

<div class="panel">
    <h3>Add New Patient</h3>
    <form action="${pageContext.request.contextPath}/patients" method="post" class="form-grid">
        <input type="hidden" name="action" value="add">
        <div><label>Full Name</label><input name="fullName" required></div>
        <div><label>Gender</label>
            <select name="gender" required><option>MALE</option><option>FEMALE</option><option>OTHER</option></select>
        </div>
        <div><label>Age</label><input type="number" min="0" name="age" required></div>
        <div><label>Phone</label><input name="phone"></div>
        <div><label>Address</label><textarea name="address"></textarea></div>
        <div><label>Blood Group</label><input name="bloodGroup" placeholder="A+ / O- / AB+"></div>
        <div><label>Emergency Contact</label><input name="emergencyContact"></div>
        <button type="submit">Add Patient</button>
    </form>
</div>

<div class="panel">
    <h3>Patient Records</h3>
    <div class="table-wrap">
        <table>
            <thead>
            <tr>
                <th>Code</th><th>Name</th><th>Gender</th><th>Age</th><th>Phone</th><th>Blood</th><th>Emergency</th><th>Address</th><th>Actions</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach var="p" items="${patients}">
                <tr>
                    <form action="${pageContext.request.contextPath}/patients" method="post">
                        <input type="hidden" name="id" value="${p.id}">
                        <td>${p.patientCode}</td>
                        <td><input name="fullName" value="${p.fullName}" required></td>
                        <td><input name="gender" value="${p.gender}" required></td>
                        <td><input type="number" name="age" value="${p.age}" required></td>
                        <td><input name="phone" value="${p.phone}"></td>
                        <td><input name="bloodGroup" value="${p.bloodGroup}"></td>
                        <td><input name="emergencyContact" value="${p.emergencyContact}"></td>
                        <td><input name="address" value="${p.address}"></td>
                        <td>
                            <div class="actions">
                                <button name="action" value="update" type="submit">Update</button>
                                <button class="btn btn-danger" name="action" value="delete" type="submit" onclick="return confirmDelete('Delete this patient?')">Delete</button>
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
