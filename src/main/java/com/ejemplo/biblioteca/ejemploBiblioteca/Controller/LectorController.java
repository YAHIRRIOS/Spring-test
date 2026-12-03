package com.ejemplo.biblioteca.ejemploBiblioteca.Controller;

import com.ejemplo.biblioteca.ejemploBiblioteca.Dto.LectorDtos.CrearLector;
import com.ejemplo.biblioteca.ejemploBiblioteca.Entity.Lector;
import com.ejemplo.biblioteca.ejemploBiblioteca.Service.LectorService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/lector")
public class LectorController {
    private final LectorService lectorService;

    public LectorController(LectorService lectorService){
        this.lectorService = lectorService;
    }

    @PostMapping
    public ResponseEntity<String> addLector(@RequestBody CrearLector crearLector){

        lectorService.addLector(crearLector);

        return ResponseEntity.ok("Lector " + crearLector.getNombre() + "Agregado correctamente");

    }

    @GetMapping
    public ResponseEntity<Page<Lector>> getLibros(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "nombre,asc") String sort,
            @RequestParam(required = false) String nombre,
            @RequestParam(required = false) String correo,
            @RequestParam(required = false) Byte activo

    ){

        if(page < 0){
            throw new IllegalArgumentException("La pagina no puede ser menor a 0");
        }

        if(size <= 0 || size > 1000){
            throw new IllegalArgumentException("El tamaño es invalido");
        }

        String[] parametrosSort = sort.split(",");

        String campo = parametrosSort[0];

        Sort.Direction direccion = Sort.Direction.ASC;

        if(parametrosSort.length > 1){
            direccion = Sort.Direction.fromString(parametrosSort[1]);
        }

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by(direccion, campo)
        );

        Page<Lector> lectores = lectorService.obtenerLectoresPaginados(
                nombre,
                correo,
                activo,
                pageable
        );
        return ResponseEntity.ok(lectores);

    }




}
