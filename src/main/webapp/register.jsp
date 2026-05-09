<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>HMIS Register</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
</head>
<body>
<div class="auth-wrapper">
    <div class="auth-shell">
        <section class="auth-visual">
            <h2>Admin Control Center</h2>
            <p>Create HMIS admin accounts to manage doctors, patients, finance and analytics securely.</p>
            <img class="animated-image pulse-image" src="${pageContext.request.contextPath}/assets/images/hospital.svg" alt="Hospital campus">
            <div class="visual-badges">
                <span>Admin Security</span>
                <span>Clinical Management</span>
                <span>Centralized Data</span>
            </div>
        </section>
        <div class="auth-card">
            <h1 class="auth-title">Create Admin Account</h1>
            <p class="auth-subtitle">Register a new hospital admin profile for this HMIS instance.</p>

            <c:if test="${not empty error}">
                <div class="alert alert-error">${error}</div>
            </c:if>

            <form class="form-grid" action="${pageContext.request.contextPath}/auth" method="post">
                <input type="hidden" name="action" value="register">
                <div>
                    <label>Full Name</label>
                    <input type="text" name="fullName" required>
                </div>
                <div>
                    <label>Email</label>
                    <input type="email" name="email" required>
                </div>
                <div>
                    <label>Password</label>
                    <input type="password" name="password" minlength="6" required>
                </div>
                <button type="submit">Create Account</button>
                <a class="btn btn-secondary" href="${pageContext.request.contextPath}/login.jsp">Back to Login</a>
            </form>
        </div>
    </div>
</div>
</body>
</html>
