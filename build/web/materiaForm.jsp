<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Formulario de Materia</title>
    <style>
        body { font-family: Arial, sans-serif; }
        .container { width: 50%; margin: 20px auto; padding: 20px; border: 1px solid #ccc; border-radius: 5px; background-color: #f9f9f9; }
        .form-group { margin-bottom: 15px; }
        label { display: block; margin-bottom: 5px; font-weight: bold; }
        input[type="text"] {
            width: 100%;
            padding: 8px;
            box-sizing: border-box;
            border-radius: 4px;
            border: 1px solid #ccc;
        }
        .button {
            padding: 10px 15px;
            border: none;
            border-radius: 4px;
            color: white;
            cursor: pointer;
            text-decoration: none;
            display: inline-block;
        }
        .submit-btn { background-color: #007bff; } /* Azul */
        .cancel-btn { background-color: #6c757d; } /* Gris */
    </style>
</head>
<body>
    <div class="container">
        <h2>
            <c:choose>
                <c:when test="${not empty materia}">Editar Materia</c:when>
                <c:otherwise>Nueva Materia</c:otherwise>
            </c:choose>
        </h2>

        <form action="${pageContext.request.contextPath}/materias" method="post">
            
            <c:if test="${not empty materia}">
                <input type="hidden" name="id" value="<c:out value='${materia.idmateria}'/>" />
            </c:if>

            <div class="form-group">
                <label for="nombre">Nombre:</label>
                <input type="text" id="nombre" name="nombre" value="<c:out value='${materia.nombre}'/>" required>
            </div>

            <button type="submit" class="button submit-btn">Guardar</button>
            <a href="${pageContext.request.contextPath}/materias" class="button cancel-btn">Cancelar</a>
        </form>
    </div>
</body>
</html>
