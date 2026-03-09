<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Website Khóa Học</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/public/css/style.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/public/css/header.css">
</head>
<body>

<jsp:include page="/WEB-INF/views/common/header.jsp"/>

<div class="content">
    <div class="container-content">
        <section id="course">
            <h2 class="title">Khóa Học</h2>

            <div class="all-card">
                <c:forEach items="${courses}" var="o">
                    <div class="card">
                        <a href="${pageContext.request.contextPath}/Detail?id=${o.idKhoaHoc}"
                           class="card-link">

                            <div class="image">
                                <img src="${pageContext.request.contextPath}/public/images/${o.hinhAnh}" alt="">
                            </div>

                            <div class="text">
                                <div class="title-course">
                                    <h3>${o.tenKH}</h3>
                                </div>
                                <div class="describe">
                                    <p>${o.moTa}</p>
                                </div>
                            </div>

                            <div class="price">
                                <h3>${o.giaThang} đ</h3>
                            </div>

                        </a>
                    </div>
                </c:forEach>
            </div>
        </section>
        
        <section id="teacher">
            <h2 class="title">Giảng Viên</h2>

            <div class="all-card">
                <c:forEach items="${teacher}" var="t">
                    <div class="card">
                           <class="card-link">
                            <div class="image">
                                <img src="${pageContext.request.contextPath}/public/images/${t.hinhAnhGV}" alt="">
                            </div>

                            <div class="text">
                                <div class="title-course">
                                    <h3>${t.emailGV}</h3>
                                </div>
                                <div class="describe">
                                    <p>${t.moTaGV}</p>
                                </div>
                            </div>

                            <div class="price">
                                <h3>${t.tenGV}</h3>
                            </div>

                        </a>
                    </div>
                </c:forEach>
            </div>

        </section>
    </div>
</div>

<footer>
    <div id="contact">
        <div class="container-contact">
            <h2 class="title">Liên Hệ Chúng Tôi</h2>
            <ul class="list">
                <li>Website: XXXXX</li>
                <li>Số Điện Thoại: XXXXX</li>
                <li>Facebook: XXXXX</li>
                <li>Instagram: XXXXX</li>
            </ul>
        </div>
    </div>
</footer>

</body>
</html>
