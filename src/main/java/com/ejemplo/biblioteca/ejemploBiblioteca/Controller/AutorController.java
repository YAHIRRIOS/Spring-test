package com.ejemplo.biblioteca.ejemploBiblioteca.Controller;

import com.ejemplo.biblioteca.ejemploBiblioteca.Entity.Autor;
import com.ejemplo.biblioteca.ejemploBiblioteca.Repository.AutorRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/autor")
public class AutorController {

    private final AutorRepository autorRepository;

    public AutorController(AutorRepository autorRepository){
        this.autorRepository = autorRepository;

    }

}
