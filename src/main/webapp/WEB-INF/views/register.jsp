<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="vi">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/public/css/register.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/public/css/header.css">
    <title>Document</title>
</head>
<body>
<jsp:include page="/WEB-INF/views/common/header.jsp"/>
    <div class="container-register">
    <div class="form-account">
        <form action="${pageContext.request.contextPath}/register" method="post">
            <h3 class="tille">Đăng Ký Tài Khoản</h3>
            <h4 class="mess">${mess}</h4>
            <div class="name">
                <label for="userName">Họ Và Tên:</label>
                <input type="text" name="userName">
            </div>
            <div class="email">
                <label for="tkEmail">Email:</label>
                <input type="email" name="tkEmail">
            </div>
            <div class="phone-number">
                <label for="sdt">Số Điện Thoại:</label>
                <input type="number" name="sdt">
            </div>
            <div class="password">
                <label for="mk">Nhập Mật Khẩu:</label>
                <input type="password" name="mk">
            </div>
            <div class="submit">
                <input type="submit" value="Đăng ký">
            </div>
        </form>
    </div>
</div>
</body>
</html>