<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head><title>Tìm kiếm việc làm</title></head>
<body>
<h2>Tìm kiếm thông tin việc làm</h2>
<form action="tim-kiem-viec-lam" method="get">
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
        <th>Mã Ngành (TN)</th>
        <th>Mã Trường</th>
        <th>Mã Ngành (CTy)</th>
        <th>Tên Công Ty</th>
        <th>Thời Gian LV</th>
    </tr>
    </thead>
    <tbody>
    <c:forEach var="item" items="${listJob}">
        <tr>
            <td>${item.soCMND}</td>
            <td>${item.hoTen}</td>
            <td>${item.maNganhTN}</td>
            <td>${item.maTruong}</td>
            <td>${item.maNganhCT}</td>
            <td>${item.tenCongTy}</td>
            <td>${item.thoiGianLamViec}</td>
        </tr>
    </c:forEach>
    </tbody>
</table>
</body>
</html>