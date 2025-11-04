package web;

import entidades.Alumno;
import entidades.Carrera;
import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import negocio.AlumnoFacade;
import negocio.CarreraFacade;

@WebServlet(name = "AlumnoServlet", urlPatterns = {"/alumnos"})
public class AlumnoServlet extends HttpServlet {

    @EJB
    private AlumnoFacade alumnoFacade;
    @EJB
    private CarreraFacade carreraFacade;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action") == null ? "list" : request.getParameter("action");

        switch (action) {
            case "create":
                showNewForm(request, response);
                break;
            case "edit":
                showEditForm(request, response);
                break;
            case "delete":
                deleteAlumno(request, response);
                break;
            default: // "list"
                listAlumnos(request, response);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // El guardado siempre se hace por POST
        saveAlumno(request, response);
    }

    private void listAlumnos(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Alumno> alumnos = alumnoFacade.findAll();
        request.setAttribute("alumnos", alumnos);
        request.getRequestDispatcher("/alumnos.jsp").forward(request, response);
    }

    private void showNewForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Carrera> carreras = carreraFacade.findAll();
        request.setAttribute("carreras", carreras);
        // Reutilizamos el mismo formulario para crear y editar
        request.getRequestDispatcher("/alumnoForm.jsp").forward(request, response);
    }

    private void showEditForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        Alumno alumno = alumnoFacade.find(id);
        List<Carrera> carreras = carreraFacade.findAll();
        request.setAttribute("alumno", alumno);
        request.setAttribute("carreras", carreras);
        request.getRequestDispatcher("/alumnoForm.jsp").forward(request, response);
    }

    private void saveAlumno(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        String idStr = request.getParameter("id");
        String nombre = request.getParameter("nombre");
        int registro = Integer.parseInt(request.getParameter("registro"));
        int carreraId = Integer.parseInt(request.getParameter("carreraId"));
        Carrera carrera = carreraFacade.find(carreraId);

        Alumno alumno;
        if (idStr == null || idStr.isEmpty()) { // Crear
            alumno = new Alumno();
            alumno.setNombre(nombre);
            alumno.setRegistro(registro);
            alumno.setCarrera(carrera);
            alumnoFacade.create(alumno);
        } else { // Actualizar
            alumno = alumnoFacade.find(Integer.parseInt(idStr));
            if (alumno != null) {
                alumno.setNombre(nombre);
                alumno.setRegistro(registro);
                alumno.setCarrera(carrera);
                alumnoFacade.edit(alumno);
            }
        }
        response.sendRedirect(request.getContextPath() + "/alumnos");
    }

    private void deleteAlumno(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        Alumno alumno = alumnoFacade.find(id);
        if (alumno != null) {
            alumnoFacade.remove(alumno);
        }
        response.sendRedirect(request.getContextPath() + "/alumnos");
    }
    
    @Override
    public String getServletInfo() {
        return "Servlet para gestionar Alumnos";
    }
}
