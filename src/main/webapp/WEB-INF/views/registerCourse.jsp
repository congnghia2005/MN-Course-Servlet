<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/public/css/registerCouse.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/public/css/header.css">
    <title>Document</title>
</head>
<body>
    <form class="register-form" action="register-course" method="post">
    <h3 class="form-title">Đăng ký khóa học</h3>

    <div class="form-group">
        <label>Họ và tên</label>
        <input type="text" name="fullName" required>
    </div>

    <div class="form-group">
        <label>Email</label>
        <input type="email" name="email" required>
    </div>

    <div class="form-group">
        <label>Số điện thoại</label>
        <input type="text" name="phone" required>
    </div>

    <div class="form-group">
        <label>Hình thức đăng ký</label>
        <div class="radio-group">
            <label>
                <input type="radio" name="plan" value="month" checked>
                Theo tháng (150.000đ / tháng)
            </label>
            <label>
                <input type="radio" name="plan" value="year">
                Theo năm (1.500.000đ / năm)
            </label>
        </div>
    </div>

    <div class="form-group">
        <label>Ghi chú</label>
        <textarea name="note" rows="3"></textarea>
    </div>

    <!-- Hidden: ID khóa học (JSP dùng) -->
    <input type="hidden" name="courseId" value="1">

    <button type="submit" class="btn-submit">Xác nhận đăng ký</button>
</form>

</body>
</html>