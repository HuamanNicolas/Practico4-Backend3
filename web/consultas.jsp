<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Consultas JPQL</title>
    <style>
        body { font-family: -apple-system, BlinkMacSystemFont, "Segoe UI", Roboto, "Helvetica Neue", Arial, sans-serif; background-color: #f8f9fa; margin: 20px; }
        .container { max-width: 900px; margin: auto; background: #fff; padding: 30px; border-radius: 10px; box-shadow: 0 6px 12px rgba(0,0,0,0.1); }
        h1, h2 { color: #343a40; border-bottom: 2px solid #dee2e6; padding-bottom: 10px; margin-bottom: 20px; }
        h1 { font-weight: 300; letter-spacing: 1px; }
        h2 { font-weight: 400; }
        table { width: 100%; border-collapse: collapse; margin-bottom: 30px; }
        th, td { padding: 12px; text-align: left; border-bottom: 1px solid #dee2e6; }
        th { background-color: #f2f2f2; }
        .empty-list { color: #6c757d; font-style: italic; }
        .back-link { display: inline-block; margin-top: 20px; padding: 10px 20px; background-color: #007bff; color: white; text-decoration: none; border-radius: 5px; transition: background-color 0.3s; }
        .back-link:hover { background-color: #0056b3; }
    </style>
</head>
<body>
    <div class="container">
        <h1>Resultados de Consultas (Ejercicio 6)</h1>

        <!-- 1. Exámenes del turno de Julio -->
        <h2>Exámenes del Turno de Julio</h2>
        <table>
            <thead>
                <tr>
                    <th>Nombre Alumno</th>
                    <th>Nota</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="examen" items="${examenesJulio}">
                    <tr>
                        <td>${examen[0]}</td>
                        <td>${examen[1]}</td>
                    </tr>
                </c:forEach>
                <c:if test="${empty examenesJulio}">
                    <tr>
                        <td colspan="2" class="empty-list">No se encontraron exámenes en el turno de Julio.</td>
                    </tr>
                </c:if>
            </tbody>
        </table>

        <!-- 2. Alumnos sin exámenes en el año actual -->
        <h2>Alumnos sin Exámenes en el Año Actual</h2>
        <table>
            <thead>
                <tr>
                    <th>ID Alumno</th>
                    <th>Nombre</th>
                    <th>Registro</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="alumno" items="${alumnosSinExamenes}">
                    <tr>
                        <td>${alumno.idalumno}</td>
                        <td>${alumno.nombre}</td>
                        <td>${alumno.registro}</td>
                    </tr>
                </c:forEach>
                <c:if test="${empty alumnosSinExamenes}">
                    <tr>
                        <td colspan="3" class="empty-list">Todos los alumnos han rendido al menos un examen este año.</td>
                    </tr>
                </c:if>
            </tbody>
        </table>

        <!-- 3. Docentes que dictan más de dos materias -->
        <h2>Docentes que Dictan Más de Dos Materias</h2>
        <table>
            <thead>
                <tr>
                    <th>Nombre Docente</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="nombreDocente" items="${docentesConMasMaterias}">
                    <tr>
                        <td>${nombreDocente}</td>
                    </tr>
                </c:forEach>
                <c:if test="${empty docentesConMasMaterias}">
                    <tr>
                        <td class="empty-list">No hay docentes que dicten más de dos materias.</td>
                    </tr>
                </c:if>
            </tbody>
        </table>

        <a href="${pageContext.request.contextPath}" class="back-link">Volver al Inicio</a>
    </div>
</body>
</html>
