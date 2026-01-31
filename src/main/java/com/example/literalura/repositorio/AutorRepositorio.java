package com.example.literalura.repositorio;

import com.example.literalura.model.Autor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AutorRepositorio extends JpaRepository<Autor, Long> {
    Autor findByNombreContainsIgnoreCase(String nombre);
    List<Autor> findByAnoFallecimientoIsGreaterThanEqual(Integer anoInicio);
}
