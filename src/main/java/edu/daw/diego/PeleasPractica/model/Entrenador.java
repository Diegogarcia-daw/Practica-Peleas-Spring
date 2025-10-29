package edu.daw.diego.PeleasPractica.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "Entrenador")
public class Entrenador {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long entrenador_id;
    @Column(name = "nombre", nullable = false)
    private String nombre;
    @Column(name = "comision", nullable = false)
    private Double comision;
    @Column(name = "salario", nullable = false)
    private Double salario;




    
    public Entrenador() {
    }
    public Entrenador(Long entrenador_id, String nombre, Double comision, Double salario) {
        this.entrenador_id = entrenador_id;
        this.nombre = nombre;
        this.comision = comision;
        this.salario = salario;
    }

    
    public Entrenador(String nombre, Double comision, Double salario) {
        this.nombre = nombre;
        this.comision = comision;
        this.salario = salario;
    }
    public Long getEntrenador_id() {
        return entrenador_id;
    }
    public void setEntrenador_id(Long entrenador_id) {
        this.entrenador_id = entrenador_id;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public Double getComision() {
        return comision;
    }
    public void setComision(Double comision) {
        this.comision = comision;
    }
    public Double getSalario() {
        return salario;
    }
    public void setSalario(Double salario) {
        this.salario = salario;
    }
    @Override
    public String toString() {
        return "Entrenador [entrenador_id=" + entrenador_id + ", nombre=" + nombre + ", comision=" + comision
                + ", salario=" + salario + "]";
    }



    
}
