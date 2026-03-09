<%@ page contentType="text/html; charset=UTF-8" %>

<header class="header">
    <div class="container-header">
        <nav class="menu">
            <a href="${pageContext.request.contextPath}/home" id="logo">
                <img src="${pageContext.request.contextPath}/public/images/logo.jpg"
                     alt="Logo" width="50">
            </a>

            <a href="${pageContext.request.contextPath}/home#course" class="menu-item">Khóa Học</a>
            <a href="${pageContext.request.contextPath}/home#teacher" class="menu-item">Giảng Viên</a>
            <a href="${pageContext.request.contextPath}/home#contact" class="menu-item">Liên Hệ</a>
            <a href="${pageContext.request.contextPath}/login"
               class="menu-item login">Đăng Nhập</a>
        </nav>
    </div>
</header>
