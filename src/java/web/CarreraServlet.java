package web;

import entidades.Carrera;
import entidades.Facultad;
import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import negocio.CarreraFacade;
import negocio.FacultadFacade;

@WebServlet(name = "CarreraServlet", urlPatterns = {"/carreras"})
public class CarreraServlet extends HttpServlet {

    @EJB
    private CarreraFacade carreraFacade;
    @EJB
    private FacultadFacade facultadFacade;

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
                deleteCarrera(request, response);
                break;
            default: // "list"
                listCarreras(request, response);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        saveCarrera(request, response);
    }

    private void listCarreras(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Carrera> carreras = carreraFacade.findAll();
        request.setAttribute("carreras", carreras);
        request.getRequestDispatcher("/carreras.jsp").forward(request, response);
    }

    private void showNewForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Facultad> facultades = facultadFacade.findAll();
        request.setAttribute("facultades", facultades);
        request.getRequestDispatcher("/carreraForm.jsp").forward(request, response);
    }

    private void showEditForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        Carrera carrera = carreraFacade.find(id);
        List<Facultad> facultades = facultadFacade.findAll();
        request.setAttribute("carrera", carrera);
        request.setAttribute("facultades", facultades);
        request.getRequestDispatcher("/carreraForm.jsp").forward(request, response);
    }

    private void saveCarrera(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        String idStr = request.getParameter("id");
        String nombre = request.getParameter("nombre");
        int facultadId = Integer.parseInt(request.getParameter("facultadId"));
        Facultad facultad = facultadFacade.find(facultadId);

        Carrera carrera;
        if (idStr == null || idStr.isEmpty()) { // Crear
            carrera = new Carrera();
            carrera.setNombre(nombre);
            carrera.setFacultad(facultad);
            carreraFacade.create(carrera);
        } else { // Actualizar
            carrera = carreraFacade.find(Integer.parseInt(idStr));
            if (carrera != null) {
                carrera.setNombre(nombre);
                carrera.setFacultad(facultad);
                carreraFacade.edit(carrera);
            }
        }
        response.sendRedirect(request.getContextPath() + "/carreras");
    }

    private void deleteCarrera(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        Carrera carrera = carreraFacade.find(id);
        if (carrera != null) {
            // Antes de eliminar una carrera, puede que necesites manejar los alumnos asociados a ella.
            // Por simplicidad, aquí se elimina directamente. Cuidado con las restricciones de clave foránea.
            carreraFacade.remove(carrera);
        }
        response.sendRedirect(request.getContextPath() + "/carreras");
    }

    @Override
    public String getServletInfo() {
        return "Servlet para gestionar Carreras";
    }
}
