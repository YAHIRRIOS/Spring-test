package com.ejemplo.biblioteca.ejemploBiblioteca.Dto.LectorDtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CrearLector {

    private String nombre;

    private String correo;

    private Byte activo;

}