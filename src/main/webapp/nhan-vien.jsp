<%--
  Created by IntelliJ IDEA.
  User: ThanhHiep
  Date: 10/24/2025
  Time: 4:25 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Danh sach nhan vien</title>
</head>
<body>
    <h1>Danh sach nhan vien</h1>
    <a href="them-nhan-vien.jsp">Them Nhan Vien</a>
    <table>
        <thead>
        <tr>
            <th>Ma NV</th>
            <th>Ten NV</th>
            <th>Phong Ban</th>
            <th>Dia Chi</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="nv" items="${dsNhanVien}">
            <tr>
                <td><c:out value="${nv.maNV}"/></td>
                <td><c:out value="${nv.tenNV}"/></td>
                <td><c:out value="${nv.phongBan}"/></td>
                <td><c:out value="${nv.diaChi}"/></td>
            </tr>
        </c:forEach>
        </tbody>
    </table>
</body>
</html>
