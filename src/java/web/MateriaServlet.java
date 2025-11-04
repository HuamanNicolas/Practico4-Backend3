package web;

import entidades.Materia;
import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import negocio.MateriaFacade;

@WebServlet(name = "MateriaServlet", urlPatterns = {"/materias"})
public class MateriaServlet extends HttpServlet {

    @EJB
    private MateriaFacade materiaFacade;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action") == null ? "list" : request.getParameter("action");

        switch (action) {
            case "create":
                request.getRequestDispatcher("/materiaForm.jsp").forward(request, response);
                break;
            case "edit":
                showEditForm(request, response);
                break;
            case "delete":
                deleteMateria(request, response);
                break;
            default: // "list"
                listMaterias(request, response);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        saveMateria(request, response);
    }

    private void listMaterias(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Materia> materias = materiaFacade.findAll();
        request.setAttribute("materias", materias);
        request.getRequestDispatcher("/materias.jsp").forward(request, response);
    }

    private void showEditForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        Materia materia = materiaFacade.find(id);
        request.setAttribute("materia", materia);
        request.getRequestDispatcher("/materiaForm.jsp").forward(request, response);
    }

    private void saveMateria(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        String idStr = request.getParameter("id");
        String nombre = request.getParameter("nombre");

        Materia materia;
        if (idStr == null || idStr.isEmpty()) { // Crear
            materia = new Materia();
            materia.setNombre(nombre);
            materiaFacade.create(materia);
        } else { // Actualizar
            materia = materiaFacade.find(Integer.parseInt(idStr));
            if (materia != null) {
                materia.setNombre(nombre);
                materiaFacade.edit(materia);
            }
        }
        response.sendRedirect(request.getContextPath() + "/materias");
    }

    private void deleteMateria(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        Materia materia = materiaFacade.find(id);
        if (materia != null) {
            materiaFacade.remove(materia);
        }
        response.sendRedirect(request.getContextPath() + "/materias");
    }

    @Override
    public String getServletInfo() {
        return "Servlet para gestionar Materias";
    }
}
