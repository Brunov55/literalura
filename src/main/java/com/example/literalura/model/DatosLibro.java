package com.example.literalura.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record DatosLibro(
        @JsonAlias("title") String titulo,
        @JsonAlias ("authors") List<DatosAutor> autores,
        @JsonProperty("languages") List<String> idiomas,
        @JsonAlias("id") Integer identificador,
        @JsonAlias("subjects") List<String> temas,
        @JsonAlias("download_count") Integer numeroDescargas
) {
}
