package entidades;

import java.io.Serializable;
import java.util.List;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "facultad")
public class Facultad implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    private Integer idfacultad;
    private String nombre;

    @OneToMany(mappedBy = "facultad")
    private List<Carrera> carreraList;

    // Minimal implementation
    public Facultad() {}

    public Integer getIdfacultad() { return idfacultad; }
    public void setIdfacultad(Integer id) { this.idfacultad = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public List<Carrera> getCarreraList() {
        return carreraList;
    }

    public void setCarreraList(List<Carrera> carreraList) {
        this.carreraList = carreraList;
    }
}
