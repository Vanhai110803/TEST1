<%@ page language="java"
         contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Khai báo thông tin sinh viên tốt nghiệp</title>

    <style>
        body {
            font-family: "Segoe UI", Arial, Helvetica, sans-serif;
            font-size: 16px;
            line-height: 1.5;
            background-color: #f5f5f5;
        }

        .form-wrapper {
            max-width: 640px;
            margin: 32px auto;
            padding: 24px;
            background: #ffffff;
            border-radius: 8px;
            box-shadow: 0 2px 8px rgba(0,0,0,0.08);
        }

        h2 {
            margin-top: 0;
            margin-bottom: 16px;
            font-size: 22px;
        }

        .form-row {
            margin-bottom: 10px;
        }

        label {
            display: inline-block;
            width: 150px;
        }

        input[type="text"],
        input[type="email"],
        input[type="date"] {
            padding: 4px 8px;
            width: 260px;
            box-sizing: border-box;
        }

        button[type="submit"] {
            margin-top: 8px;
            padding: 6px 18px;
            border-radius: 4px;
            border: 1px solid #1976d2;
            background: #2196f3;
            color: #fff;
            cursor: pointer;
        }

        button[type="submit"]:hover {
            background: #1976d2;
        }

        .errors {
            color: #c00;
            margin-bottom: 12px;
        }
    </style>
</head>
<body>

<div class="form-wrapper">
    <h2>Khai báo thông tin sinh viên tốt nghiệp</h2>

    <c:if test="${not empty errors}">
        <ul class="errors">
            <c:forEach var="e" items="${errors}">
                <li>${e}</li>
            </c:forEach>
        </ul>
    </c:if>

    <form method="post" action="khai-bao">
        <div class="form-row">
            <label>Số CMND* :</label>
            <input type="text" name="soCMND" value="${form.soCMND}"/>
        </div>

        <div class="form-row">
            <label>Họ tên* :</label>
            <input type="text" name="hoTen" value="${form.hoTen}"/>
        </div>

        <div class="form-row">
            <label>Email :</label>
            <input type="email" name="email" value="${form.email}"/>
        </div>

        <div class="form-row">
            <label>Số ĐT :</label>
            <input type="text" name="soDT" value="${form.soDT}"/>
        </div>

        <div class="form-row">
            <label>Địa chỉ :</label>
            <input type="text" name="diaChi" value="${form.diaChi}"/>
        </div>

        <div class="form-row">
            <label>Mã trường* :</label>
            <input type="text" name="maTruong" value="${form.maTruong}"/>
        </div>

        <div class="form-row">
            <label>Mã ngành* :</label>
            <input type="text" name="maNganh" value="${form.maNganh}"/>
        </div>

        <div class="form-row">
            <label>Hệ TN :</label>
            <input type="text" name="heTN" value="${form.heTN}"/>
        </div>

        <div class="form-row">
            <label>Ngày TN* :</label>
            <input type="date" name="ngayTNStr"/>
        </div>

        <div class="form-row">
            <label>Loại TN :</label>
            <input type="text" name="loaiTN" value="${form.loaiTN}"/>
        </div>
        <h3>Thông tin việc làm</h3>



        <div class="form-row">
            <label>Tên công ty:</label>
            <input type="text" name="tenCongTy" value="${form.tenCongTy}"/>
        </div>

        <div class="form-row">
            <label>Thời gian làm việc:</label>
            <input type="text" name="thoiGianLamViec" value="${form.thoiGianLamViec}"/>
        </div>

        <button type="submit">Lưu</button>
    </form>
</div>

</body>
</html>
