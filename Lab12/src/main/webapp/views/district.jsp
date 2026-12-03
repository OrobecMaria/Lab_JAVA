<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/bootstrap.min.css">
    <title>Районы</title>
    <script defer src="${pageContext.request.contextPath}/js/jquery-3.6.4.js"></script>
    <script defer src="${pageContext.request.contextPath}/js/bootstrap.bundle.min.js"></script>
</head>
<body>
<div class="container-fluid">
    <jsp:include page="/views/header.jsp"/>
    <div class="container-fluid">
        <div class="row justify-content-start">
            <div class="col-8 border bg-light px-4">
                <h3>Список районов</h3>
                <table class="table">
                    <thead>
                        <tr>
                            <th scope="col">Код</th>
                            <th scope="col">Название</th>
                            <th scope="col">Площадь (тыс. км²)</th>
                            <th scope="col">Адм. центр</th>
                            <th scope="col">Глава</th>
                            <th scope="col">Область</th>
                            <th scope="col">Редактировать</th>
                            <th scope="col">Удалить</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="district" items="${districts}">
                            <tr>
                                <td>${district.getId()}</td>
                                <td>${district.getName()}</td>
                                <td>${district.getArea()}</td>
                                <td>${district.getAdminCenter()}</td>
                                <td>${district.getHead()}</td>
                                <td>${district.getParentAreaName()}</td>
                                <td width="20">
                                    <a href="#" role="button" class="btn btn-outline-primary">
                                        <img alt="Редактировать" src="${pageContext.request.contextPath}/images/icon-edit.png">
                                    </a>
                                </td>
                                <td width="20">
                                    <a href="#" role="button" class="btn btn-outline-primary">
                                        <img alt="Удалить" src="${pageContext.request.contextPath}/images/icon-delete.png">
                                    </a>
                                </td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </div>
            <div class="col-4 border px-4">
                <form method="POST" action="">
                    <h3>Новый район</h3>
                    <div class="mb-3">
                        <label for="inputName" class="col-form-label">Название</label>
                        <input type="text" name="inputName" class="form-control" id="inputName"/>
                    </div>
                    <div class="mb-3">
                        <label for="inputArea" class="col-form-label">Площадь (тыс. км²)</label>
                        <input type="number" step="0.1" name="inputArea" class="form-control" id="inputArea"/>
                    </div>
                    <div class="mb-3">
                        <label for="inputAdminCenter" class="col-form-label">Адм. центр</label>
                        <input type="text" name="inputAdminCenter" class="form-control" id="inputAdminCenter"/>
                    </div>
                    <div class="mb-3">
                        <label for="inputHead" class="col-form-label">Глава</label>
                        <input type="text" name="inputHead" class="form-control" id="inputHead"/>
                    </div>
                    <div class="mb-3">
                        <label for="selectArea" class="col-form-label">Область</label>
                        <select name="parentArea" class="form-control" id="selectArea">
                            <option>Выберите область</option>
                            <c:forEach var="area" items="${areas}">
                                <option value="${area}"><c:out value="${area.getName()}"/></option>
                            </c:forEach>
                        </select>
                    </div>
                    <button type="submit" class="btn btn-primary">Добавить</button>
                </form>
            </div>
        </div>
    </div>
    <jsp:include page="/views/footer.jsp"/>
</div>
</body>
</html>