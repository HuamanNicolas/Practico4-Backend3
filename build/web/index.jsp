<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Sistema de Gestión Académica</title>
        <style>
            body {
                font-family: -apple-system, BlinkMacSystemFont, "Segoe UI", Roboto, "Helvetica Neue", Arial, sans-serif;
                background-color: #f8f9fa;
                margin: 0;
                padding: 0;
                display: flex;
                justify-content: center;
                align-items: center;
                height: 100vh;
            }
            .container {
                text-align: center;
                background-color: #ffffff;
                padding: 50px;
                border-radius: 10px;
                box-shadow: 0 6px 12px rgba(0,0,0,0.1);
            }
            h1 {
                color: #343a40;
                margin-bottom: 40px;
                font-weight: 300;
                letter-spacing: 1px;
            }
            /* Estilos para el menú desplegable */
            ul, li {
                margin: 0;
                padding: 0;
                list-style: none;
            }
            .menu-button {
                display: block;
                width: 280px;
                padding: 16px;
                margin: 18px auto;
                border-radius: 5px;
                background-color: #007bff;
                color: white;
                text-decoration: none;
                font-size: 18px;
                transition: all 0.3s ease;
                position: relative; /* Para el submenú */
                cursor: pointer;
            }
            .menu-button:hover {
                background-color: #0056b3;
            }
            .submenu {
                display: none;
                position: absolute;
                top: 100%;
                left: 0;
                width: 100%;
                background-color: #ffffff;
                box-shadow: 0 4px 8px rgba(0,0,0,0.1);
                border-radius: 5px;
                z-index: 100;
            }
            .submenu-active {
                display: block;
            }
            .submenu li a {
                display: block;
                padding: 12px 16px;
                color: #343a40;
                text-decoration: none;
            }
            .submenu li a:hover {
                background-color: #f1f1f1;
            }
        </style>
    </head>
    <body>
        <div class="container">
            <h1>Sistema de Gestión Académica</h1>
            <nav>
                <ul>
                    <li class="menu-button" id="facultades-menu-button">
                        Facultades
                        <ul class="submenu" id="facultades-submenu">
                            <c:forEach var="facu" items="${facultades}">
                                <li><a href="Facultad?codigoFacu=${facu.idfacultad}">${facu.nombre}</a></li>
                            </c:forEach>
                        </ul>
                    </li>
                    <li><a href="${pageContext.request.contextPath}/alumnos" class="menu-button">Gestionar Alumnos</a></li>
                    <li><a href="${pageContext.request.contextPath}/materias" class="menu-button">Gestionar Materias</a></li>
                    <li><a href="${pageContext.request.contextPath}/carreras" class="menu-button">Gestionar Carreras</a></li>
                    <li><a href="${pageContext.request.contextPath}/consultas" class="menu-button">Consultas</a></li>
                </ul>
            </nav>
        </div>

        <script>
            document.getElementById('facultades-menu-button').addEventListener('click', function(event) {
                document.getElementById('facultades-submenu').classList.toggle('submenu-active');
            });
        </script>
    </body>
</html>