package com.ejemplo.biblioteca.ejemploBiblioteca.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;

@Entity
@Table(name = "Lector")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Lector {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String nombre;

    private String apellido_m;

    private String correo;

    private Byte activo;

    @Temporal(TemporalType.TIMESTAMP)
    private Date fecha_registro;

    @PrePersist
    public void asignarFechaRegistro(){
        this.fecha_registro = new Date();
    }

}
