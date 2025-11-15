<%@ page language="java"
         contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Tìm thông tin tốt nghiệp & việc làm</title>

    <style>
        body {
            font-family: "Segoe UI", Arial, Helvetica, sans-serif;
            font-size: 16px;
            background-color: #f5f5f5;
        }

        .wrapper {
            max-width: 900px;
            margin: 32px auto;
            padding: 24px;
            background: #ffffff;
            border-radius: 8px;
            box-shadow: 0 2px 8px rgba(0,0,0,0.08);
        }

        h2 {
            margin-top: 0;
            margin-bottom: 16px;
        }

        form {
            margin-bottom: 16px;
        }

        input[type="text"] {
            padding: 4px 8px;
            width: 260px;
            box-sizing: border-box;
        }

        button[type="submit"] {
            padding: 6px 14px;
            margin-left: 6px;
            border-radius: 4px;
            border: 1px solid #1976d2;
            background: #2196f3;
            color: #fff;
            cursor: pointer;
        }

        button[type="submit"]:hover {
            background: #1976d2;
        }

        table {
            border-collapse: collapse;
            width: 100%;
            margin-top: 8px;
            font-size: 14px;
        }

        th, td {
            border: 1px solid #ddd;
            padding: 6px 8px;
            text-align: left;
        }

        th {
            background-color: #f0f0f0;
        }
    </style>
</head>
<body>

<div class="wrapper">
    <h2>Tìm thông tin tốt nghiệp &amp; việc làm</h2>

    <form method="post" action="tim-viec">
        Từ khóa (CMND hoặc tên):
        <input type="text" name="keyword" value="${param.keyword}"/>
        <button type="submit">Tìm</button>
    </form>

    <c:if test="${not empty list}">
        <h3>Kết quả</h3>
        <table>
            <tr>
                <th>Số CMND</th>
                <th>Họ tên</th>
                <th>Mã ngành (TN)</th>
                <th>Mã trường</th>
                <th>Tên công ty</th>
                <th>Thời gian làm việc</th>
            </tr>
            <c:forEach var="r" items="${list}">
                <tr>
                    <td>${r.soCMND}</td>
                    <td>${r.hoTen}</td>
                    <td>${r.maNganhTotNghiep}</td>
                    <td>${r.maTruong}</td>
                    <td>${r.tenCongTy}</td>
                    <td>${r.thoiGianLamViec}</td>
                </tr>
            </c:forEach>
        </table>
    </c:if>

    <c:if test="${empty list and not empty param.keyword}">
        <p>Không tìm thấy dữ liệu phù hợp.</p>
    </c:if>
</div>

</body>
</html>
