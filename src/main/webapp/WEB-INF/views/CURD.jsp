<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
    <title>Quản lý khóa học</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/public/css/CURD.css">
</head>
<body>

<h2>QUẢN LÝ KHÓA HỌC (CRUD)</h2>

<!-- FORM THÊM / SỬA -->
<form action="${pageContext.request.contextPath}/course" method="post">
    <input type="hidden" name="id" value="${course.idKhoaHoc}" >
    <label>tên khóa học</label>
	<input type="text" name="tenKH" value="${course.tenKH}" alt="tên">
	<input type="number" name="giaThang" value="${course.giaThang}" required alt="phí tháng">
	<input type="number" name="giaNam" value="${course.giaNam}" required alt="phí tháng">
	
	<input type="text" name="hinhAnh" value="${course.hinhAnh}">
	<textarea name="moTa" alt="mô tả">${course.moTa}</textarea>


    <button type="submit" name="action" value="add">Thêm</button>
    <button type="submit" name="action" value="update">Cập nhật</button>
</form>

<hr>
<a href="${pageContext.request.contextPath}/course?action=input" class="button edit">
	<label>nhập tên khóa học </label>
	<input type="text" name="input" value="${course.hinhAnh}">
</a>
<!-- DANH SÁCH KHÓA HỌC -->
<table border="1" cellpadding="8">
    <tr>
        <th>ID</th>
        <th>Tên</th>
        <th>Giá tháng</th>
        <th>Hành động</th>
    </tr>

    <c:forEach items="${courses}" var="c">
    <tr>
        <td>${c.idKhoaHoc}</td>
        <td>${c.tenKH}</td>
        <td>${c.giaThang}</td>
        <td>
            <a href="${pageContext.request.contextPath}/course?action=edit&id=${c.idKhoaHoc}" class="button edit">Sửa</a>
			<a href="${pageContext.request.contextPath}/course?action=delete&id=${c.idKhoaHoc}" class="button delete"
   			onclick="return confirm('Xóa khóa học này?')">Xóa</a>

        </td>
    </tr>
</c:forEach>

</table>

</body>
</html>
