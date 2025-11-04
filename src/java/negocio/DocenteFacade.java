package negocio;

import entidades.Docente;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import java.util.List;

@Stateless
public class DocenteFacade extends AbstractFacade<Docente> {

    @PersistenceContext(unitName = "AppAlumnoPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public DocenteFacade() {
        super(Docente.class);
    }
    
    /**
     * Ejercicio 6.3: Mostrar los nombres de los docentes que dictan más de dos materias.
     */
    public List<String> findDocentesConMasDeDosMaterias() {
        TypedQuery<String> query = em.createQuery(
            "SELECT d.nombre FROM Docente d WHERE SIZE(d.materiaList) > 2",
            String.class);
        return query.getResultList();
    }
}
