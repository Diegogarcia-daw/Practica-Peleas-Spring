package edu.daw.diego.PeleasPractica.model;

import java.time.LocalDate;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;


@Entity
@Table(name = "Pelea")    
public class Pelea {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long pelea_id;
    @ManyToOne
    @JoinTable(name = "Pelea_Luchador1",joinColumns = @jakarta.persistence.JoinColumn(name = "pelea_id"),inverseJoinColumns = @jakarta.persistence.JoinColumn(name = "luchador_id"))
    private Luchador luchador1;
    @ManyToOne
    @JoinTable(name = "Pelea_Luchador2",joinColumns = @jakarta.persistence.JoinColumn(name = "pelea_id"),inverseJoinColumns = @jakarta.persistence.JoinColumn(name = "luchador_id"))
    private Luchador luchador2;
    @ManyToOne
    @JoinTable(name = "Pelea_Estadio",joinColumns = @jakarta.persistence.JoinColumn(name = "pelea_id"),inverseJoinColumns = @jakarta.persistence.JoinColumn(name = "estadio_id"))
    private Estadio estadio;
    @Column(name = "taquilla", nullable = false)
    private double taquilla;
    @Column(name = "fecha_pelea", nullable = false)
    private LocalDate fecha_pelea;
   
   
    public Pelea() {
    }
  
  
    public Pelea(Long pelea_id, Luchador luchador1, Luchador luchador2, Estadio estadio, double taquilla,
            LocalDate fecha_pelea) {
        this.pelea_id = pelea_id;
        this.luchador1 = luchador1;
        this.luchador2 = luchador2;
        this.estadio = estadio;
        this.taquilla = taquilla;
        this.fecha_pelea = fecha_pelea;
    }
    
    
    public Pelea(Luchador luchador1, Luchador luchador2, Estadio estadio, double taquilla, LocalDate fecha_pelea) {
        this.luchador1 = luchador1;
        this.luchador2 = luchador2;
        this.estadio = estadio;
        this.taquilla = taquilla;
        this.fecha_pelea = fecha_pelea;
    }


    public Long getPelea_id() {
        return pelea_id;
    }


    public void setPelea_id(Long pelea_id) {
        this.pelea_id = pelea_id;
    }


    public Luchador getLuchador1() {
        return luchador1;
    }


    public void setLuchador1(Luchador luchador1) {
        this.luchador1 = luchador1;
    }


    public Luchador getLuchador2() {
        return luchador2;
    }


    public void setLuchador2(Luchador luchador2) {
        this.luchador2 = luchador2;
    }


    public Estadio getEstadio() {
        return estadio;
    }


    public void setEstadio(Estadio estadio) {
        this.estadio = estadio;
    }


    public double getTaquilla() {
        return taquilla;
    }


    public void setTaquilla(double taquilla) {
        this.taquilla = taquilla;
    }


    public LocalDate getFecha_pelea() {
        return fecha_pelea;
    }


    public void setFecha_pelea(LocalDate fecha_pelea) {
        this.fecha_pelea = fecha_pelea;
    }


    @Override
    public String toString() {
        return "Pelea [pelea_id=" + pelea_id + ", luchador1=" + luchador1 + ", luchador2=" + luchador2 + ", estadio="
                + estadio + ", taquilla=" + taquilla + ", fecha_pelea=" + fecha_pelea + "]";
    }

    
}
