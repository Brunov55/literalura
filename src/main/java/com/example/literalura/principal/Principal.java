package com.example.literalura.principal;

import com.example.literalura.model.*;
import com.example.literalura.model.DatosRespuesta;
import com.example.literalura.repositorio.AutorRepositorio;
import com.example.literalura.repositorio.LibroRepositorio;
import com.example.literalura.service.ConsumoAPI;
import com.example.literalura.service.ConvierteDatos;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Principal {
    private final Scanner teclado = new Scanner(System.in);
    private final ConsumoAPI consumoAPI = new ConsumoAPI();
    private final String URL_BASE = "https://gutendex.com/books/";
    private final ConvierteDatos convierteDatos = new ConvierteDatos();
    private LibroRepositorio repositorio;
    private AutorRepositorio repositorioAutor;
    private List<Libro> libros = new ArrayList<>();

    public Principal(LibroRepositorio repositorio, AutorRepositorio repositorioAutor){
        this.repositorio = repositorio;
        this.repositorioAutor = repositorioAutor;
    }

    public void muestraElMenu(){
        var opcion = -1;
        while(opcion != 0){
            var menu = """
                    Elige una opcion:
                    1) Buscar libro por titulo
                    2) Listar libros registrados
                    3) Listar Autores registrados
                    4) Listar Autores vivos en un ano determinado
                    5) Listar libros por idioma
                    """;
            System.out.println(menu);
            opcion = teclado.nextInt();
            teclado.nextLine();
            switch(opcion){
                case 1:
                    buscarLibroPorTitulo();
                    break;
                case 2:
                    listarLibrosRegistrados();
                    break;
                case 3:
                    listarAutoresRegistrados();
                    break;
                case 4:
                    listarAutoresVivosPorAnhio();
                    break;
                case 5:
                    listarLibrosPorIdioma();
                    break;
                case 0:
                    System.out.println("Gracias por usar la aplicacion LiterAlura");
                    break;
                default:
                    System.out.println("Opcion no valida, intenta de nuevo.");
                    break;
            }
        }
    }

    private DatosLibro getDatosLibro(){
        System.out.println("Ingrese el titulo del libro que desea buscar:");
        var tituloLibro = teclado.nextLine().trim();
        var json = consumoAPI.obtenerDatos(URL_BASE + "?search=" + tituloLibro.replace(" ", "%20"));

        var respuesta = convierteDatos.obtenerDatos(json, DatosRespuesta.class);

        if (respuesta == null || respuesta.resultados() == null || respuesta.resultados().isEmpty()) {
            System.out.println("No se encontraron resultados para: " + tituloLibro);
            return null;
        }

        return respuesta.resultados().get(0);
    }

    private void buscarLibroPorTitulo(){
        DatosLibro datos = getDatosLibro();
        if (datos == null) {
            return;
        }

        // Verificar si el libro ya existe en la base de datos
        Optional<Libro> libroExistente = repositorio.findByIdentificador(datos.identificador());
        if (libroExistente.isPresent()) {
            System.out.println("El libro ya existe en la base de datos: " + libroExistente.get().getTitulo());
            return;
        }

        Libro libro = new Libro(datos);

        List<Autor> autoresGuardados = new ArrayList<>();
        for(Autor autor : libro.getAutores()){
            Autor autorExistente = repositorioAutor.findByNombreContainsIgnoreCase(autor.getNombre());
            if(autorExistente != null){
                autoresGuardados.add(autorExistente);
            }else{
                autoresGuardados.add(repositorioAutor.save(autor));
            }
        }
        libro.setAutores(autoresGuardados);
        repositorio.save(libro);
        System.out.println("Libro guardado con exito");
    }

    private void listarLibrosRegistrados(){
        libros = repositorio.findAll();
        libros.stream()
                .forEach(l -> System.out.println(l.toString()));
    }

    private void listarAutoresRegistrados(){
        List<Autor> autores = repositorioAutor.findAll();
        autores.forEach(a -> System.out.println(a.getNombre()));
    }

    private void listarAutoresVivosPorAnhio(){
        System.out.println("Ingrese el año a partir del cual desea buscar autores: ");
        int anho = teclado.nextInt();
        List<Autor> autores = repositorioAutor.findByAnoFallecimientoIsGreaterThanEqual(anho);
        autores.forEach(a -> System.out.println(a.getNombre()));
    }

    private void listarLibrosPorIdioma(){
        System.out.println("Ingresa el codigo de idioma (ej: en, es, fr): ");
        String idioma = teclado.nextLine();
        List<Libro> libros = repositorio.findByIdiomasContainsIgnoreCase(idioma);
        libros.forEach(l -> System.out.println(l.getTitulo()));
    }
}
