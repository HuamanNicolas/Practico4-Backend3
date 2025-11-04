<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Carreras de ${facultad.nombre}</title>
    <style>
        body { font-family: sans-serif; background-color: #f4f4f4; margin: 20px; }
        .container { background: #fff; padding: 20px; border-radius: 8px; box-shadow: 0 2px 4px rgba(0,0,0,0.1); }
        h1 { color: #333; }
        ul { list-style: none; padding: 0; }
        li { background: #eee; margin-bottom: 5px; padding: 10px; border-radius: 4px; }
    </style>
</head>
<body>
    <div class="container">
        <h1>Carreras en la Facultad de ${facultad.nombre}</h1>
        <ul>
            <c:forEach var="carrera" items="${facultad.carreraList}">
                <li>${carrera.nombre}</li>
            </c:forEach>
        </ul>
        <br>
        <a href="${pageContext.request.contextPath}">Volver al Inicio</a>
    </div>
</body>
</html>
