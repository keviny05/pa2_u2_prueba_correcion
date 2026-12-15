package ky.edu.uce.pa.vehiculos.domain.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "auditorias") 
public class Auditoria {

    
    @Id
    @SequenceGenerator(name = "auditoria_id_seq", sequenceName = "auditoria_id_seq", allocationSize = 1)
    @GeneratedValue(generator = "auditoria_id_seq", strategy = GenerationType.SEQUENCE)
    @Column(name = "aud_id")
    private Integer id;

    @Column(name = "aud_nombre_metodo")
    private String nombreMetodo;

    @Column(name = "aud_fecha_ejecucion")
    private LocalDate fechaEjecucion;

    @Column(name = "aud_duracion_ejecucion")
    private Long duracionEjecucion;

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

    public LocalDate getFechaEjecucion() {
        return fechaEjecucion;
    }

    public void setFechaEjecucion(LocalDate fechaEjecucion) {
        this.fechaEjecucion = fechaEjecucion;
    }

    public Long getDuracionEjecucion() {
        return duracionEjecucion;
    }

    public void setDuracionEjecucion(Long duracionEjecucion) {
        this.duracionEjecucion = duracionEjecucion;
    }

    

}
