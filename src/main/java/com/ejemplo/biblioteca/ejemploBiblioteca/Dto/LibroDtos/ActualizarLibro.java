package com.ejemplo.biblioteca.ejemploBiblioteca.Dto.LibroDtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class ActualizarLibro {

    private String titulo;

    private String isbn;

    private Integer anioPublicacion;

    private Integer totalEjemplares;

    private Byte activo;

    private Integer autorId;
}
