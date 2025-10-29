package edu.daw.diego.PeleasPractica.model;

import java.time.LocalDate;

import edu.daw.diego.PeleasPractica.model.enums.ArteMarcial;
import edu.daw.diego.PeleasPractica.model.enums.Caracter;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "Luchadores")
public class Luchador {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long luchador_id;
    @Column(name = "nombre", nullable = false)
    private String nombre;
    @Column(name = "apodo", nullable = false, unique = true)
    private String apodo;
    @Column(name = "fecha_nacimiento", nullable = false)
    private LocalDate fecha_nacimiento;
    @Column(name = "caracter", nullable = false)
    private Caracter caracter;
    @Column(name = "arte_marcial", nullable = false)
    private ArteMarcial arte_marcial;


    public Luchador(Long luchador_id, String nombre, String apodo, LocalDate fecha_nacimiento, Caracter caracter,
            ArteMarcial arte_marcial) {
        this.luchador_id = luchador_id;
        this.nombre = nombre;
        this.apodo = apodo;
        this.fecha_nacimiento = fecha_nacimiento;
        this.caracter = caracter;
        this.arte_marcial = arte_marcial;
    }

    public Long getLuchador_id() {
        return luchador_id;
    }

    public void setLuchador_id(Long luchador_id) {
        this.luchador_id = luchador_id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApodo() {
        return apodo;
    }

    public void setApodo(String apodo) {
        this.apodo = apodo;
    }

    public LocalDate getFecha_nacimiento() {
        return fecha_nacimiento;
    }

    public void setFecha_nacimiento(LocalDate fecha_nacimiento) {
        this.fecha_nacimiento = fecha_nacimiento;
    }

    public Caracter getCaracter() {
        return caracter;
    }

    public void setCaracter(Caracter caracter) {
        this.caracter = caracter;
    }

    public ArteMarcial getArte_marcial() {
        return arte_marcial;
    }

    public void setArte_marcial(ArteMarcial arte_marcial) {
        this.arte_marcial = arte_marcial;
    }

    
    @Override
    public String toString() {
        return "Luchador [luchador_id=" + luchador_id + ", nombre=" + nombre + ", apodo=" + apodo
                + ", fecha_nacimiento=" + fecha_nacimiento + ", caracter=" + caracter + ", arte_marcial=" + arte_marcial
                + "]";
    }



       
}


