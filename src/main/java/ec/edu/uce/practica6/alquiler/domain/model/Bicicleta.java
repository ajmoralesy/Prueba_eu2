package ec.edu.uce.practica6.alquiler.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedNativeQueries;
import jakarta.persistence.NamedNativeQuery;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@NamedQueries({
    @NamedQuery(name = "Bicicleta.readByCodigoNamed", query = "SELECT b FROM Bicicleta b WHERE b.codigo = :codigo"),
    @NamedQuery(name = "Bicicleta.readAllE",query = "SELECT b FROM Bicicleta b WHERE b.modelo LIKE :modelo")
})
@NamedNativeQueries({
    @NamedNativeQuery(name = "Bicicleta.readByModeloNative",query = "SELECT * FROM bicicletas WHERE bic_modelo = :modelo",resultClass = Bicicleta.class),
    @NamedNativeQuery(name = "Bicicleta.readGreaterThanNative",query = "SELECT * FROM bicicletas WHERE bic_tarifa >= :tarifa",resultClass = Bicicleta.class)
})

@Entity
@Table(name = "bicicletas")
public class Bicicleta {

    @Id
    @SequenceGenerator(name = "bic_seq", sequenceName = "bic_seq_db", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "bic_seq")
    @Column(name = "bic_id")
    private Integer id;
    @Column(name = "bic_codigo")
    private String codigo;
    @Column(name = "bic_modelo")
    private String modelo;
    @Column(name = "bic_tarifa")
    private Double tarifa;

    public Bicicleta() {
    }

    public Bicicleta(Integer id, String codigo, String modelo, Double tarifa) {
        this.id = id;
        this.codigo = codigo;
        this.modelo = modelo;
        this.tarifa = tarifa;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public Double getTarifa() {
        return tarifa;
    }

    public void setTarifa(Double tarifa) {
        this.tarifa = tarifa;
    }

    @Override
    public String toString() {
        return "Bicicleta [id=" + id + ", codigo=" + codigo + ", modelo=" + modelo + ", tarifa=" + tarifa + "]";
    }

}
