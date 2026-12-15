package ky.edu.uce.pa.vehiculos.domain.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedNativeQuery;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "vehiculos")
@NamedNativeQuery(name = "Vehiculo.buscarPorPrecioSuperior", query = "SELECT * FROM vehiculos v WHERE v.vehi_precio > :precio", resultClass = Vehiculo.class)
public class Vehiculo {

    @Id
    @SequenceGenerator(name = "vehiculo_id_seq", sequenceName = "vehiculo_id_seq", allocationSize = 1)
    @GeneratedValue(generator = "vehiculo_id_seq", strategy = GenerationType.SEQUENCE)
    @Column(name = "vehi_id")
    private Integer id;

    @Column(name = "vehi_marca")
    private String marca;

    @Column(name = "vehi_placa")
    private String placa;

    @Column(name = "vehi_precio")
    private Double precio;

    @Column(name = "vehi_anio_fabricacion")
    private Integer anioFabricacion;

    @Column(name = "vehi_fecha_registro")
    private LocalDate fechaRegistro;

    @Column(name = "vehi_modelo")
    private String modelo;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    public Integer getAnioFabricacion() {
        return anioFabricacion;
    }

    public void setAnioFabricacion(Integer anioFabricacion) {
        this.anioFabricacion = anioFabricacion;
    }

    public LocalDate getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(LocalDate fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    
}
