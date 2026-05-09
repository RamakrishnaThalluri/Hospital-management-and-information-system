<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>HMIS Login</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
</head>
<body>
<div class="auth-wrapper">
    <div class="auth-shell">
        <section class="auth-visual">
            <h2>Smart Hospital Operations</h2>
            <p>Digitize admissions, appointments, billing and inventory through one HMIS workflow.</p>
            <img class="animated-image float-image" src="${pageContext.request.contextPath}/assets/images/hospital.svg" alt="Hospital building">
            <div style="height:10px;"></div>
            <img class="animated-image pulse-image" src="${pageContext.request.contextPath}/assets/images/ambulance.svg" alt="Hospital ambulance">
            <div class="visual-badges">
                <span>24x7 Emergency</span>
                <span>Patient Safety</span>
                <span>Digital Records</span>
            </div>
        </section>
        <div class="auth-card">
            <h1 class="auth-title">HMIS Admin Login</h1>
            <p class="auth-subtitle">Access hospital operations, patient data and clinical workflows.</p>

            <c:if test="${not empty error}">
                <div class="alert alert-error">${error}</div>
            </c:if>
            <c:if test="${not empty success}">
                <div class="alert alert-success">${success}</div>
            </c:if>

            <form class="form-grid" action="${pageContext.request.contextPath}/auth" method="post">
                <input type="hidden" name="action" value="login">
                <div>
                    <label>Email</label>
                    <input type="email" name="email" required>
                </div>
                <div>
                    <label>Password</label>
                    <input type="password" name="password" required>
                </div>
                <button type="submit">Login to HMIS</button>
                <div class="page-subtitle">New Admin? <a href="${pageContext.request.contextPath}/register.jsp">Create account</a></div>
                <div class="page-subtitle">Patient? <a href="${pageContext.request.contextPath}/patient-login.jsp">Patient Portal Login</a></div>
                <div class="page-subtitle">Default: admin@hmis.com / admin123</div>
            </form>
        </div>
    </div>
</div>
</body>
</html>
