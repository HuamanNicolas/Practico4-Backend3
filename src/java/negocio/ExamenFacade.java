package negocio;

import entidades.Examen;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import java.util.List;

@Stateless
public class ExamenFacade extends AbstractFacade<Examen> {

    @PersistenceContext(unitName = "AppAlumnoPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public ExamenFacade() {
        super(Examen.class);
    }
    
    /**
     * Ejercicio 6.1: Listar las mesas de examen del turno de julio, 
     * mostrando para cada una los datos del alumno: nombre y nota obtenida.
     * Se devuelve una lista de Object[] donde cada array contiene [nombre, nota].
     */
    public List<Object[]> findExamenesJulio() {
        TypedQuery<Object[]> query = em.createQuery(
            "SELECT e.alumno.nombre, e.nota FROM Examen e WHERE FUNCTION('MONTH', e.examenPK.fecha) = 7", 
            Object[].class);
        return query.getResultList();
    }
}
