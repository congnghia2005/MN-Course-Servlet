<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="vi">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/public/css/login.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/public/css/header.css">
    <title>Đăng Nhập</title>
</head>
<body>
<jsp:include page="/WEB-INF/views/common/header.jsp"/>
    <div class="container-register">
    <div class="form-account">
        <form action="${pageContext.request.contextPath}/login" method="post">
            <h3 class="tille">Đăng Nhập Tài Khoản</h3>
            <h4 class="mess">${mess}</h4>
            <div class="name">
                <label for="userName">Họ Và Tên:</label>
                <input type="text" name="userName">
            </div>
            <div class="password">
                <label for="mk">Nhập Mật Khẩu:</label>
                <input type="password" name="mk">
            </div>
            <div class="submit">
                <input type="submit" value="Đăng Nhập">
            </div>
            <div class="submit">
                <a href="register">
			        <input type="button" value="Đăng Ký">
			    </a>
            </div>
        </form>
    </div>
</div>
</body>
</html>