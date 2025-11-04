package web;

import entidades.Facultad;
import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import negocio.AlumnoFacade;
import negocio.DocenteFacade;
import negocio.ExamenFacade;
import negocio.FacultadFacade;

@WebServlet(loadOnStartup = 1, urlPatterns = {"/Agregar", "/Listar", "/Facultad", "/consultas"})
public class ControladorPrincipal extends HttpServlet {

    @EJB
    private FacultadFacade facu;
    @EJB
    private ExamenFacade examenFacade;
    @EJB
    private AlumnoFacade alumnoFacade;
    @EJB
    private DocenteFacade docenteFacade;

    @Override
    public void init() throws ServletException {
        // Almacena la lista de facultades en el contexto del Servlet
        getServletContext().setAttribute("facultades", facu.findAll());
    }

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String uri = request.getRequestURI().substring(request.getContextPath().length());
        String url = "/index.jsp"; // URL por defecto

        switch (uri) {
            case "/Facultad":
                Integer nroFacultad = Integer.parseInt(request.getParameter("codigoFacu"));
                Facultad miFacu = facu.find(nroFacultad);
                request.setAttribute("facultad", miFacu);
                url = "/ListarCarreras.jsp";
                break;
            case "/consultas":
                request.setAttribute("examenesJulio", examenFacade.findExamenesJulio());
                request.setAttribute("alumnosSinExamenes", alumnoFacade.findAlumnosSinExamenesEnAnioActual());
                request.setAttribute("docentesConMasMaterias", docenteFacade.findDocentesConMasDeDosMaterias());
                url = "/consultas.jsp";
                break;
        }
        request.getRequestDispatcher(url).forward(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    public String getServletInfo() {
        return "Servlet Manejador Central";
    }
}
