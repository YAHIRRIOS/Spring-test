package com.ejemplo.biblioteca.ejemploBiblioteca.Repository;

import com.ejemplo.biblioteca.ejemploBiblioteca.Entity.Libro;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LibroRepository extends JpaRepository<Libro, Integer>{

    boolean existsByIsbn(String isbn);

    boolean existsByIsbnAndIdNot(String isbn, int id);

    //Obtener libros prestados
    List<Libro> findByPrestamos_FechaDevolucionIsNull();



}

