<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Patient Portal Login</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
</head>
<body>
<div class="auth-wrapper">
    <div class="auth-shell">
        <section class="auth-visual">
            <h2>Patient Appointment Portal</h2>
            <p>Book specialist consultations online and track your appointment schedule in one place.</p>
            <img class="animated-image float-image" src="${pageContext.request.contextPath}/assets/images/ambulance.svg" alt="Ambulance">
            <div class="visual-badges">
                <span>Book Online</span>
                <span>Quick Checkups</span>
                <span>Doctor Availability</span>
            </div>
        </section>

        <div class="auth-card">
            <h1 class="auth-title">Patient Login</h1>
            <p class="auth-subtitle">Login to book and monitor your hospital appointments.</p>

            <c:if test="${not empty error}">
                <div class="alert alert-error">${error}</div>
            </c:if>
            <c:if test="${not empty success}">
                <div class="alert alert-success">${success}</div>
            </c:if>

            <form class="form-grid" action="${pageContext.request.contextPath}/patient-auth" method="post">
                <input type="hidden" name="action" value="login">
                <div>
                    <label>Email</label>
                    <input type="email" name="email" required>
                </div>
                <div>
                    <label>Password</label>
                    <input type="password" name="password" required>
                </div>
                <button type="submit">Login to Patient Portal</button>
                <div class="page-subtitle">New patient? <a href="${pageContext.request.contextPath}/patient-register.jsp">Create patient account</a></div>
                <div class="page-subtitle">Admin login? <a href="${pageContext.request.contextPath}/login.jsp">Go to admin login</a></div>
            </form>
        </div>
    </div>
</div>
</body>
</html>
