package com.ejemplo.biblioteca.ejemploBiblioteca.Dto.AutorDtos;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
public class ActualizarAutor {

    @Getter
    private String nombre;

    @Getter
    private String biografia;
}
