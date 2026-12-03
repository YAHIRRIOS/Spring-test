package com.ejemplo.biblioteca.ejemploBiblioteca.Dto.LibroDtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
public class CrearLibro {

    @Getter
    private String titulo;

    @Getter
    private String isbn;

    @Getter
    private int anioPublicacion;

    @Getter
    private int totalEjemplares;

    @Getter
    private byte activo;

    @Getter
    private int autorId;
}
