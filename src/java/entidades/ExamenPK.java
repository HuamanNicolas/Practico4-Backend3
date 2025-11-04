package entidades;

import java.io.Serializable;
import java.util.Date;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;

@Embeddable
public class ExamenPK implements Serializable {

    @Basic(optional = false)
    @Column(name = "materia_idmateria")
    private int materiaIdmateria;
    
    @Basic(optional = false)
    @Column(name = "alumno_idalumno")
    private int alumnoIdalumno;
    
    @Basic(optional = false)
    @Column(name = "fecha")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecha;

    public ExamenPK() {
    }

    public ExamenPK(int materiaIdmateria, int alumnoIdalumno, Date fecha) {
        this.materiaIdmateria = materiaIdmateria;
        this.alumnoIdalumno = alumnoIdalumno;
        this.fecha = fecha;
    }

    // Getters, Setters, hashCode, equals

    public int getMateriaIdmateria() {
        return materiaIdmateria;
    }

    public void setMateriaIdmateria(int materiaIdmateria) {
        this.materiaIdmateria = materiaIdmateria;
    }

    public int getAlumnoIdalumno() {
        return alumnoIdalumno;
    }

    public void setAlumnoIdalumno(int alumnoIdalumno) {
        this.alumnoIdalumno = alumnoIdalumno;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (int) materiaIdmateria;
        hash += (int) alumnoIdalumno;
        hash += (fecha != null ? fecha.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof ExamenPK)) {
            return false;
        }
        ExamenPK other = (ExamenPK) object;
        if (this.materiaIdmateria != other.materiaIdmateria) {
            return false;
        }
        if (this.alumnoIdalumno != other.alumnoIdalumno) {
            return false;
        }
        if ((this.fecha == null && other.fecha != null) || (this.fecha != null && !this.fecha.equals(other.fecha))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.ExamenPK[ materiaIdmateria=" + materiaIdmateria + ", alumnoIdalumno=" + alumnoIdalumno + ", fecha=" + fecha + " ]";
    }
}
