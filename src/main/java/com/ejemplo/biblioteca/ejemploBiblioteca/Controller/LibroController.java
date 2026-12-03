package com.ejemplo.biblioteca.ejemploBiblioteca.Controller;

import com.ejemplo.biblioteca.ejemploBiblioteca.Dto.LibroDtos.ActualizarLibro;
import com.ejemplo.biblioteca.ejemploBiblioteca.Dto.LibroDtos.CrearLibro;
import com.ejemplo.biblioteca.ejemploBiblioteca.Entity.Libro;
import com.ejemplo.biblioteca.ejemploBiblioteca.Service.LibroService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/libros")
public class LibroController {
    private final LibroService libroService;

    public LibroController(LibroService libroService){
        this.libroService = libroService;
    }

    @GetMapping
    public ResponseEntity<Page<Libro>> getLibroos(
    @RequestParam(defaultValue = "0") int page,
    @RequestParam(defaultValue = "5") int size,
    @RequestParam(defaultValue = "titulo,asc") String sort,
    @RequestParam(required = false) String titulo,
    @RequestParam(required = false) Integer anioPublicacion,
    @RequestParam(required = false) Integer totalEjemplares,
    @RequestParam(required = false) Byte activo)
    {
        if (page < 0) {
            throw new IllegalArgumentException("La pagina no pude ser menor a 0");
        }
        if(size <= 0 || size > 1000){
            throw new IllegalArgumentException("El tamaño debe ser mayor a 0 y menor a 1000");
        }
        String[] parametrosSort = sort.split(",");

        String campo = parametrosSort[0];

        Sort.Direction direccion = Sort.Direction.ASC;

        if (parametrosSort.length > 1){
            direccion = Sort.Direction.fromString(parametrosSort[1]);
        }

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by(direccion,campo)
        );

        Page<Libro> libros = libroService.obtenerLibrosPaginados(
                titulo,
                anioPublicacion,
                totalEjemplares,
                activo,
                pageable
        );

        return ResponseEntity.ok(libros);

    }
    @PostMapping
    public ResponseEntity<Libro> addLibro(@RequestBody CrearLibro crearLibrolibro){

        Libro newLibro = libroService.addSLibro(crearLibrolibro);

        return ResponseEntity.status(HttpStatus.CREATED).body(newLibro);

    }

    @GetMapping("/{id}")
    public ResponseEntity<Libro> getLibroById(@PathVariable int id){
        Libro libro = libroService.getById(id);

        return ResponseEntity.ok(libro);

    }

    @PatchMapping("/{id}")
    public ResponseEntity<Libro> updateLibro(@PathVariable int id, @RequestBody ActualizarLibro dto){

        Libro libroActualizado = libroService.updateSLibro(id, dto);

        return ResponseEntity.ok(libroActualizado);

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteLibro(@PathVariable int id){

        libroService.deleteLibro(id);

        return ResponseEntity.status(HttpStatus.NO_CONTENT).body("Libro eliminado exitosamente");
    }

    @GetMapping("/librosPrestados")
    public ResponseEntity<List<Libro>> librosPrestados(){

        List<Libro> libros = libroService.getLibrosPrestados();

        return ResponseEntity.ok(libros);
    }


}
