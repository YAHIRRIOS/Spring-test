package com.ejemplo.biblioteca.ejemploBiblioteca.Service;

import com.ejemplo.biblioteca.ejemploBiblioteca.Dto.LectorDtos.CrearLector;
import com.ejemplo.biblioteca.ejemploBiblioteca.Entity.Lector;
import com.ejemplo.biblioteca.ejemploBiblioteca.Exceptions.CustomExceptions.CorreoDuplicadoException;
import com.ejemplo.biblioteca.ejemploBiblioteca.Repository.LectorRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import jakarta.persistence.criteria.Predicate;

@Service
public class LectorService {
    private final LectorRepository lectorRepository;

    public LectorService(LectorRepository lectorRepository){
        this.lectorRepository = lectorRepository;
    }

    public List<Lector> lectoresFilter(
            String nombre,
            String correo,
            Byte activo
    ){
        return lectorRepository.findAll().stream()
                .filter(lector -> nombre == null || nombre.isBlank() ||
                        (lector.getNombre() != null && lector.getNombre().toLowerCase().contains(nombre.trim().toLowerCase())))

                .filter(lector -> correo == null || correo.isBlank() ||
                        (lector.getNombre().toLowerCase().contains(correo.trim().toLowerCase())))
                .filter(lector -> activo == null ||
                        Objects.equals(lector.getActivo(), activo))
                .toList();
    }

    public static Comparator<Lector> getLectoresComparator(Sort.Order orden){

        boolean desendente = orden.isDescending();

        return switch (orden.getProperty()){
            case "nombre"-> Comparator.comparing(Lector::getNombre, Comparator.nullsLast(desendente
                                                                    ? String.CASE_INSENSITIVE_ORDER.reversed()
                                                                    : String.CASE_INSENSITIVE_ORDER));

            case "correo" -> Comparator.comparing(Lector::getCorreo, Comparator.nullsLast(desendente
                                                                    ? String.CASE_INSENSITIVE_ORDER.reversed()
                                                                    : String.CASE_INSENSITIVE_ORDER));

            case "activo" -> Comparator.comparing(Lector::getActivo, Comparator.nullsLast(desendente
                                                                    ? Comparator.<Byte>reverseOrder()
                                                                    : Comparator.<Byte>naturalOrder()));

            default -> throw new
                    IllegalArgumentException("Campo de ordenamiento no permitido" + orden.getProperty());
        };

    }

    public Page<Lector> obtenerLectoresPaginados(
            String nombre,
            String correo,
            Byte activo,
            Pageable pageable
    ){

        List<Lector> lectoresFiltrados = new ArrayList<>(lectoresFilter(nombre,correo,activo));

        Comparator<Lector> comparator = null;

        Sort sort = pageable.getSort().isSorted() ? pageable.getSort() : Sort.by(nombre);

        for (Sort.Order order: sort){

            Comparator<Lector> nuevoComparator = getLectoresComparator(order);

            if (comparator == null){
                comparator = nuevoComparator;
            }else {
                comparator = comparator.thenComparing(nuevoComparator);
            }

        }
        if (comparator != null){
            lectoresFiltrados.sort(comparator);
        }

        long inicioLong = pageable.getOffset();

        List<Lector> contenido;

        if (inicioLong >= lectoresFiltrados.size()){
            contenido = List.of();
        }else{
            int inicio = (int) inicioLong;

            int fin = Math.min(inicio + pageable.getPageSize(),
                                lectoresFiltrados.size());

            contenido = lectoresFiltrados.subList(inicio, fin);
        }
        
        return new PageImpl<>(
                contenido,
                pageable,
                lectoresFiltrados.size()
        );

    }
    


    public void addLector(CrearLector crearLector){

        if(lectorRepository.existsBycorreo(crearLector.getCorreo())){
            throw new CorreoDuplicadoException("El correo ya esta asociado a otro lector");
        }

        Lector lector = new Lector();

        lector.setNombre(crearLector.getNombre());
        lector.setCorreo(crearLector.getCorreo());
        lector.setActivo(crearLector.getActivo());

        lectorRepository.save(lector);

    }
/*
    public List<Lector> buscarPorNombre(String texto){
        if(texto == null || texto.isBlank() || texto.trim().length() < 2){
            return List.of();
        }
        String[] palabras = texto.trim().split("\\s+");

        Specification<Lector> specification = (root, query, cb) ->{

            List<Predicate> condiciones = new ArrayList<>();

            for(String palabra: palabras){
                String patron = "%" + palabra.toLowerCase() + "%";

                Predicate coincideNombre = cb.like(
                        cb.lower(root.get("nombre")),
                        patron
                );

                Predicate coincideApellido = cb.like(
                        cb.lower(root.get("apellido_m")),
                        patron
                );


            };

        }
    }

*/

}
