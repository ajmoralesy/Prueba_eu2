package ec.edu.uce.practica6.alquiler.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "auditoria")
public class Auditoria {

    @Id
    @SequenceGenerator(name = "audi_seq", sequenceName = "audi_seq_db", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "audi_seq")
    @Column(name = "audi_id")
    private Integer id;
    @Column(name = "audi_nombre_metodo")
    private String nombreMetodo;
    @Column(name = "audi_tiempo_ejecucion")
    private Long tiempoEjecucion;

    public Auditoria() {
    }

    public Auditoria(Integer id, String nombreMetodo, Long tiempoEjecucion) {
        this.id = id;
        this.nombreMetodo = nombreMetodo;
        this.tiempoEjecucion = tiempoEjecucion;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombreMetodo() {
        return nombreMetodo;
    }

    public void setNombreMetodo(String nombreMetodo) {
        this.nombreMetodo = nombreMetodo;
    }

    public Long getTiempoEjecucion() {
        return tiempoEjecucion;
    }

    public void setTiempoEjecucion(Long timepoEjecucion) {
        this.tiempoEjecucion = timepoEjecucion;
    }

    @Override
    public String toString() {
        return "Auditoria [id=" + id + ", nombreMetodo=" + nombreMetodo + ", tiempoEjecucion=" + tiempoEjecucion + "]";
    }

}
