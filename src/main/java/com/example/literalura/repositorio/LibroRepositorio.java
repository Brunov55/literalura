package com.example.literalura.repositorio;

import com.example.literalura.model.Libro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface LibroRepositorio extends JpaRepository<Libro, Long>{
    Optional<Libro> findByTituloContainsIgnoreCase(String titulo);
    List<Libro> findByIdiomasContainsIgnoreCase(String idioma);
    Optional<Libro> findByIdentificador(Integer identificador);
}

