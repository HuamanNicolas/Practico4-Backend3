package negocio;

import entidades.Alumno;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import java.util.List;

@Stateless
public class AlumnoFacade extends AbstractFacade<Alumno> {

    @PersistenceContext(unitName = "AppAlumnoPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public AlumnoFacade() {
        super(Alumno.class);
    }
    
    /**
     * Ejercicio 6.2: Obtener un listado de los alumnos que no hayan rendido 
     * ninguna materia durante el año en curso.
     */
    public List<Alumno> findAlumnosSinExamenesEnAnioActual() {
        TypedQuery<Alumno> query = em.createQuery(
            "SELECT a FROM Alumno a WHERE a NOT IN " +
            "(SELECT e.alumno FROM Examen e WHERE FUNCTION('YEAR', e.examenPK.fecha) = FUNCTION('YEAR', CURRENT_DATE))",
            Alumno.class);
        return query.getResultList();
    }
}

