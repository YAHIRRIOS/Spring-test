package com.ejemplo.biblioteca.ejemploBiblioteca.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "Libro")
@AllArgsConstructor
@NoArgsConstructor
public class Libro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Getter
    @Setter
    private String titulo;

    @Getter
    @Setter
    private String isbn;

    @Getter
    @Setter
    private int anioPublicacion;

    @Getter
    @Setter
    private int totalEjemplares;

    @Getter
    @Setter
    private byte activo;

    @Getter
    @Setter
    private int autorId;

    @OneToMany(mappedBy = "libro")
    private List<Prestamo> prestamos;
}
