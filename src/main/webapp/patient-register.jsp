<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Patient Registration</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
</head>
<body>
<div class="auth-wrapper">
    <div class="auth-shell">
        <section class="auth-visual">
            <h2>Register as Patient</h2>
            <p>Create your profile to start booking appointments with available doctors.</p>
            <img class="animated-image pulse-image" src="${pageContext.request.contextPath}/assets/images/hospital.svg" alt="Hospital">
            <div class="visual-badges">
                <span>Digital Profile</span>
                <span>Appointment Booking</span>
                <span>Fast OPD Access</span>
            </div>
        </section>

        <div class="auth-card">
            <h1 class="auth-title">Patient Registration</h1>
            <p class="auth-subtitle">Fill the profile details below to create your patient account.</p>

            <c:if test="${not empty error}">
                <div class="alert alert-error">${error}</div>
            </c:if>

            <form class="form-grid" action="${pageContext.request.contextPath}/patient-auth" method="post">
                <input type="hidden" name="action" value="register">
                <div><label>Full Name</label><input name="fullName" required></div>
                <div><label>Gender</label><select name="gender" required><option>MALE</option><option>FEMALE</option><option>OTHER</option></select></div>
                <div><label>Age</label><input type="number" min="0" name="age" required></div>
                <div><label>Phone</label><input name="phone" required></div>
                <div><label>Address</label><input name="address"></div>
                <div><label>Blood Group</label><input name="bloodGroup" placeholder="A+ / O- / AB+"></div>
                <div><label>Emergency Contact</label><input name="emergencyContact"></div>
                <div><label>Email</label><input type="email" name="email" required></div>
                <div><label>Password</label><input type="password" name="password" minlength="6" required></div>
                <button type="submit">Create Patient Account</button>
                <a class="btn btn-secondary" href="${pageContext.request.contextPath}/patient-login.jsp">Back to Patient Login</a>
            </form>
        </div>
    </div>
</div>
</body>
</html>
