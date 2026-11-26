<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<%@ page import="domain.Area"%>
<%@ page import="domain.District"%>

<%
    Area a1 = new Area(1L, "Новосибирская область", 177.7, "Новосибирск", "А. Травников");
    Area a2 = new Area(2L, "Омская область", 141.1, "Омск", "А. Бурков");
    Area a3 = new Area(3L, "Томская область", 314.4, "Томск", "В. Мазур");
    Area[] areas = new Area[]{a1, a2, a3};
    pageContext.setAttribute("areas", areas);

    District d1 = new District(1L, "Новосибирский район", 22.2, "Новосибирск", "И. Иванов", 1L, a1);
    District d2 = new District(2L, "Бердский район", 6.5, "Бердск", "П. Петров", 1L, a1);
    District d3 = new District(3L, "Омский район", 4.1, "Омск", "С. Сидоров", 2L, a2);
    District d4 = new District(4L, "Томский район", 9.8, "Томск", "А. Алексеев", 3L, a3);
    District[] districts = new District[]{d1, d2, d3, d4};
    pageContext.setAttribute("districts", districts);
%>

<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <link rel="stylesheet" href="css/bootstrap.min.css">
    <title>Районы</title>
    <script defer src="js/jquery-3.6.4.js"></script>
    <script defer src="js/bootstrap.bundle.min.js"></script>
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
                                        <img alt="Редактировать" src="images/icon-edit.png">
                                    </a>
                                </td>
                                <td width="20">
                                    <a href="#" role="button" class="btn btn-outline-primary">
                                        <img alt="Удалить" src="images/icon-delete.png">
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
                        <label for="selectRegion" class="col-form-label">Область</label>
                        <select name="region" class="form-control" id="selectRegion">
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