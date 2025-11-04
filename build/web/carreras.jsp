<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Lista de Carreras</title>
        <style>
            body {
                font-family: Arial, sans-serif;
                margin: 20px;
            }
            table {
                width: 100%;
                border-collapse: collapse;
            }
            th, td {
                border: 1px solid #ddd;
                padding: 8px;
                text-align: left;
            }
            th {
                background-color: #f2f2f2;
            }
            .container {
                width: 90%;
                margin: auto;
            }
            .header {
                display: flex;
                justify-content: space-between;
                align-items: center;
                margin-bottom: 20px;
            }
            a.button {
                display: inline-block;
                padding: 8px 12px;
                margin: 2px;
                border-radius: 4px;
                color: white;
                text-decoration: none;
                text-align: center;
            }
            .create-btn {
                background-color: #4CAF50;
            } /* Verde */
            .edit-btn {
                background-color: #ffc107;
            } /* Amarillo */
            .delete-btn {
                background-color: #f44336;
            } /* Rojo */
        </style>
    </head>
    <body>
        <div class="container">
            <div class="header">
                <h1>Gestión de Carreras</h1>
                <a href="${pageContext.request.contextPath}/carreras?action=create" class="button create-btn">Nueva Carrera</a>
            </div>

            <table>
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Nombre</th>
                        <th>Facultad</th>
                        <th>Acciones</th>
                    </tr>
                </thead>
                <tbody>
                <c:forEach var="carrera" items="${carreras}">
                    <tr>
                        <td><c:out value="${carrera.idcarrera}"/></td>
                    <td><c:out value="${carrera.nombre}"/></td>
                    <td><c:out value="${carrera.facultad.nombre}"/></td>
                    <td>
                        <a href="${pageContext.request.contextPath}/carreras?action=edit&id=${carrera.idcarrera}" class="button edit-btn">Editar</a>
                        <a href="${pageContext.request.contextPath}/carreras?action=delete&id=${carrera.idcarrera}" class="button delete-btn" onclick="return confirm('¿Confirmas la eliminación? Ojo: puede fallar si la carrera tiene alumnos asociados.')">Eliminar</a>
                    </td>
                    </tr>
                </c:forEach>
                </tbody>
            </table>
            <a href="<%= request.getContextPath() %>/index.jsp" class="btn btn-secondary mt-3">Volver al inicio</a>
        </div>
    </body>
</html>
