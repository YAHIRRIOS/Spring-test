package com.ejemplo.biblioteca.ejemploBiblioteca.Service;

import com.ejemplo.biblioteca.ejemploBiblioteca.Dto.LibroDtos.ActualizarLibro;
import com.ejemplo.biblioteca.ejemploBiblioteca.Dto.LibroDtos.CrearLibro;
import com.ejemplo.biblioteca.ejemploBiblioteca.Entity.Libro;
import com.ejemplo.biblioteca.ejemploBiblioteca.Repository.LibroRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Pageable;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;



@Service
public class LibroService {

    private final LibroRepository libroRepository;

    public LibroService(LibroRepository libroRepository){
        this.libroRepository = libroRepository;
    }
    public List<Libro> librosFilter(
            String titulo,
            Integer anioPublicacion,
            Integer totalEjemplares,
            Byte activo
    ){
        return libroRepository.findAll().stream()
                .filter(l -> titulo == null || titulo.isBlank() ||
                        (l.getTitulo() != null &&
                         l.getTitulo().toLowerCase().contains(titulo.trim().toLowerCase())))

                .filter(l -> anioPublicacion == null ||
                        l.getAnioPublicacion() == anioPublicacion)

                .filter(l -> totalEjemplares == null ||
                        l.getTotalEjemplares() == totalEjemplares)

                .filter(l -> activo == null ||
                        l.getActivo() == activo)

                .toList();
    }

    public Page<Libro> obtenerLibrosPaginados(
            String titulo,
            Integer anioPublicacion,
            Integer totalEjemplares,
            Byte activo,
            Pageable pageable
    ){
        List<Libro> librosFiltrados = new ArrayList<>(librosFilter(titulo,anioPublicacion,totalEjemplares,activo));

        Comparator<Libro> comparator = null;

        Sort sort = pageable.getSort().isSorted() ? pageable.getSort() : Sort.by("titulo");

        for (Sort.Order orden : sort){

            Comparator<Libro> nuevoComparator = getLibroComparator(orden);

            if(comparator == null){
                comparator = nuevoComparator;
            }else {
                comparator = comparator.thenComparing(nuevoComparator);
            }
        }
        if (comparator != null){
            librosFiltrados.sort(comparator);
        }

        long inicioLong = pageable.getOffset();

        List<Libro> contenido;

        if(inicioLong >= librosFiltrados.size()){
            contenido = List.of();
        }else{
            int inicio = (int) inicioLong;

            int fin = Math.min(
                    inicio + pageable.getPageSize(),
                    librosFiltrados.size()
            );

            contenido = librosFiltrados.subList(inicio, fin);
        }

        return new PageImpl<>(
            contenido,
            pageable,
            librosFiltrados.size()
        );
    }

    public static Comparator<Libro> getLibroComparator(Sort.Order orden) {

        boolean descendente = orden.isDescending();

        return switch (orden.getProperty()){

            case "titulo" -> Comparator.comparing(Libro::getTitulo, Comparator.nullsLast(descendente
                                                                    ? String.CASE_INSENSITIVE_ORDER.reversed()
                                                                    : String.CASE_INSENSITIVE_ORDER)
            );

            case "anioPublicacion" -> Comparator.comparing(Libro::getAnioPublicacion, Comparator.nullsLast(descendente
                                                                    ?Comparator.<Integer>reverseOrder()
                                                                    :Comparator.<Integer>naturalOrder()));

            case "totalEjemplares" -> Comparator.comparing(Libro::getTotalEjemplares, Comparator.nullsLast(descendente
                                                                    ? Comparator.<Integer>reverseOrder()
                                                                    : Comparator.<Integer>naturalOrder()));

            case "activo" -> Comparator.comparing(Libro::getActivo, Comparator.nullsLast(descendente
                                                                    ? Comparator.<Byte>reverseOrder()
                                                                    : Comparator.<Byte>naturalOrder()));

            default -> throw new IllegalArgumentException(
                    "Campo de ordenamiento no peremitido" + orden.getProperty()
            );

        };

    }
    public Libro addSLibro(CrearLibro crearLibro){

        if(libroRepository.existsByIsbn(crearLibro.getIsbn())){
            throw new RuntimeException("El ISBN ya existe");
        }

        Libro libro = new Libro();

        libro.setTitulo(crearLibro.getTitulo());
        libro.setIsbn(crearLibro.getIsbn());
        libro.setAnioPublicacion(crearLibro.getAnioPublicacion());
        libro.setTotalEjemplares(crearLibro.getTotalEjemplares());
        libro.setActivo(crearLibro.getActivo());
        libro.setAutorId(crearLibro.getAutorId());

        return libroRepository.save(libro);

    }

    public Libro updateSLibro(int id, ActualizarLibro dto){

        Libro libro = getById(id);

        if (dto.getIsbn() != null && libroRepository.existsByIsbnAndIdNot(dto.getIsbn(), id)) {
            libro.setIsbn(dto.getIsbn());
        }

       if (dto.getTitulo() != null) {
            libro.setTitulo(dto.getTitulo());
        }

        if (dto.getIsbn() != null) {
            libro.setIsbn(dto.getIsbn());
        }

        if (dto.getAnioPublicacion() != null) {
            libro.setAnioPublicacion(dto.getAnioPublicacion());
        }

        if (dto.getTotalEjemplares() != null) {
            libro.setTotalEjemplares(dto.getTotalEjemplares());
        }

        if (dto.getActivo() != null) {
            libro.setActivo(dto.getActivo());
        }

        if (dto.getAutorId() != null) {
            libro.setAutorId(dto.getAutorId());
        }
        return libroRepository.save(libro);

    }

    public void deleteLibro(int id){

        Libro libro = getById(id);

        libroRepository.delete(libro);
    }

    public Libro getById(int id){

        return libroRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "El libro no se encontró"
                ));
    }

    public List<Libro> getLibrosPrestados(){

        return libroRepository.findByPrestamos_FechaDevolucionIsNull();

    }

}
