package com.ejemplo.biblioteca.ejemploBiblioteca.Repository;

import com.ejemplo.biblioteca.ejemploBiblioteca.Entity.Lector;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface LectorRepository extends JpaRepository<Lector, Integer>, JpaSpecificationExecutor<Lector> {

    boolean existsBycorreo(String correo);



}
