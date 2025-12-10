<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head><title>Tìm kiếm sinh viên</title></head>
<body>
<h2>Tìm kiếm thông tin sinh viên</h2>
<form action="tim-kiem-sv" method="get">
    Nhập tên sinh viên:
    <input type="text" name="keyword" value="${keyword}"/>
    <button type="submit">Tìm kiếm</button>
</form>

<br/>
<table border="1">
    <thead>
    <tr>
        <th>Số CMND</th>
        <th>Họ Tên</th>
        <th>Email</th>
        <th>Số ĐT</th>
        <th>Địa Chỉ</th>
    </tr>
    </thead>
    <tbody>
    <c:forEach var="sv" items="${listSV}">
        <tr>
            <td>${sv.soCMND}</td>
            <td>${sv.hoTen}</td>
            <td>${sv.email}</td>
            <td>${sv.soDT}</td>
            <td>${sv.diaChi}</td>
        </tr>
    </c:forEach>
    </tbody>
</table>
</body>
</html>