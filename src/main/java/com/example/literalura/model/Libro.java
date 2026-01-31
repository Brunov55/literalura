package com.example.literalura.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Entity
@Table(name = "libros")
public class Libro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(unique = true)
    private Integer identificador;
    private String titulo;
    @ElementCollection(fetch = FetchType.EAGER)
    private List<String> idiomas = new ArrayList<>();
    @ElementCollection(fetch = FetchType.EAGER)
    private List<String> temas = new ArrayList<>();
    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "libro-autor",
            joinColumns = @JoinColumn(name = "libro_id"),
            inverseJoinColumns = @JoinColumn(name = "autor_id")
    )
    private List<Autor> autores = new ArrayList<>();

    public Libro() {}

    public Libro(DatosLibro datosLibro) {
        this.identificador = datosLibro != null ? datosLibro.identificador() : null;
        this.titulo = datosLibro != null ? datosLibro.titulo() : null;
        var idiomasApi = (datosLibro != null && datosLibro.idiomas() != null) ? datosLibro.idiomas() : List.<String>of();
        this.idiomas = new ArrayList<>(idiomasApi);

        var temasApi = (datosLibro != null && datosLibro.temas() != null) ? datosLibro.temas() : List.<String>of();
        this.temas = new ArrayList<>(temasApi);
        var autoresApi = (datosLibro != null && datosLibro.autores() != null) ? datosLibro.autores() : List.<DatosAutor>of();
        this.autores = autoresApi.stream()
                .map(Autor::new)
                .collect(Collectors.toList());
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getIdentificador() {
        return identificador;
    }

    public void setIdentificador(Integer identificador) {
        this.identificador = identificador;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public List<String> getIdiomas() {
        return idiomas;
    }

    public void setIdiomas(List<String> idiomas) {
        this.idiomas = idiomas;
    }

    public List<Autor> getAutores() {
        return autores;
    }

    public void setAutores(List<Autor> autores) {
        this.autores = autores;
    }

    public List<String> getTemas() {
        return temas;
    }

    public void setTemas(List<String> temas) {
        this.temas = temas;
    }

    @Override
    public String toString() {
        String autoresNombres = autores.stream()
                .map(Autor::getNombre)
                .collect(Collectors.joining(", "));
        return "Título: " + titulo +
               "\nAutor(es): " + autoresNombres +
               "\nIdioma(s): " + String.join(", ", idiomas);
    }

}
