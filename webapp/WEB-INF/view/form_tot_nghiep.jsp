<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
    <title>Khai báo tốt nghiệp</title>
    <style>.error {color: red;}</style>
</head>
<body>

<h2>NHẬP THÔNG TIN TỐT NGHIỆP</h2>

<form:form action="luu-tot-nghiep" modelAttribute="formDTO" method="POST">

    <div>
        <label>Số CMND (*):</label>
        <form:input path="soCMND"/>
        <form:errors path="soCMND" cssClass="error"/>
    </div>

    <div>
        <label>Họ tên:</label> <form:input path="hoTen"/>
    </div>
    <div>
        <label>Email:</label> <form:input path="email"/>
    </div>
    <div>
        <label>Số điện thoại:</label> <form:input path="sdt"/>
    </div>
    <div>
        <label>Địa chỉ:</label> <form:input path="diaChi"/>
    </div>




    <div>
        <label>Trường (*):</label>
        <form:select path="maTruong">
            <form:option value="" label="-- Chọn Trường --"/>
            <form:options items="${listTruong}" itemValue="maTruong" itemLabel="tenTruong"/>
        </form:select>
        <form:errors path="maTruong" cssClass="error"/>
    </div>

    <div>
        <label>Ngành (*):</label>
        <form:select path="maNganh">
            <form:option value="" label="-- Chọn Ngành --"/>
            <form:options items="${listNganh}" itemValue="maNganh" itemLabel="tenNganh"/>
        </form:select>
        <form:errors path="maNganh" cssClass="error"/>
    </div>

    <div>
        <label>Ngày Tốt Nghiệp (*):</label>
        <form:input type="date" path="ngayTN"/>
        <form:errors path="ngayTN" cssClass="error"/>
    </div>

    <div>
        <label>Hệ TN:</label> <form:input path="heTN"/>
    </div>
    <div>
        <label>Loại TN:</label> <form:input path="loaiTN"/>
    </div>

    <button type="submit">Lưu Dữ Liệu</button>

</form:form>
</body>
</html>