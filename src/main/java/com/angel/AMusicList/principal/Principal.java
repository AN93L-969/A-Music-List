package com.angel.AMusicList.principal;

import com.angel.AMusicList.modelos.Cancion;
import com.angel.AMusicList.modelos.Cantante;
import com.angel.AMusicList.repository.CantanteRepository;
import com.angel.AMusicList.servicio.ConsultaGemini;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Principal {
    private Scanner teclado = new Scanner(System.in);
    private CantanteRepository repositorio;
    private List<Cantante> cantantes;
    private Optional<Cantante> cantanteBuscado;

    public Principal(CantanteRepository repository) {
        this.repositorio = repository;
    }

    public void muestraElMenu() {
        var opcion = -1;
        while (opcion != 0) {
            var menu = """
                    \n1 - Registrar datos de cantantes 
                    2 - Registrar datos de canciones
                    3 - Buscar canciones por cantantes
                                  
                    0 - Salir
                    """;
            System.out.println(menu);
            opcion = teclado.nextInt();
            teclado.nextLine();

            switch (opcion) {
                case 1:
                    registrarCantante();
                    break;
                case 2:
                    registrarCancion();
                    break;
                case 3:
                    buscarCancionPorCantante();
                    break;
                case 0:
                    System.out.println("Cerrando la aplicación...");
                    break;
                default:
                    System.out.println("Opción inválida");
            }
        }

    }

    private void registrarCantante (){
        System.out.println("Ingresa el nombre del cantante: ");
        String nombre = teclado.nextLine();

        if (!nombre.isEmpty()) {
            Cantante cantante = new Cantante();
            cantante.setNombre(nombre);
            cantante.setDescripcion(ConsultaGemini.obtenerDescripcion(nombre));
            System.out.println("Ingrese el genero del cantante: ");
            String genero = teclado.nextLine();
            cantante.setGenero(genero);
            repositorio.save(cantante);

            System.out.println("Cantante registrado exitosamente!!!\n");
        }else {
            System.out.println("Por favor ingrese el nombre del cantante: ");
        }
    }

    private void registrarCancion(){
        mostrarCantantes();
        System.out.println("Ingresa el nombre del cantante al cuál le quiere registrar la canción: ");
        String nombre = teclado.nextLine();
        if (!nombre.isEmpty()) {
            Optional<Cantante> cantante = cantantes.stream()
                    .filter(c -> c.getNombre().toLowerCase().contains(nombre.toLowerCase()))
                    .findFirst();

            if (cantante.isPresent()) {
                var cantanteEncontrado = cantante.get();
                System.out.println("Ingrese el título de la canción: ");
                String titulo = teclado.nextLine();
                Cancion cancion = new Cancion();
                cancion.setTitulo(titulo);
                List<Cancion> canciones = new ArrayList<>();
                canciones.add(cancion);
                cantanteEncontrado.setCanciones(canciones);
                repositorio.save(cantanteEncontrado);

                System.out.println("Cancion registrado exitosamente!!!\n");
            }else {
                System.out.println("El cantante que ingreso no se encuentra registrado en la base de datos!!!");
            }
        }

    }

    private void buscarCancionPorCantante(){
        mostrarCantantes();
        System.out.println("Ingresa el nombre del cantante del cuál quiere listar sus canciones: ");
        String nombre = teclado.nextLine();
        if (!nombre.isEmpty()) {

            Optional<Cantante> cantante = cantantes.stream()
                    .filter(c -> c.getNombre().toLowerCase().contains(nombre.toLowerCase()))
                    .findFirst();

            if (cantante.isPresent()) {
                var cantanteEncontrado = cantante.get();
                System.out.println(cantanteEncontrado.getNombre().toUpperCase());
                cantanteEncontrado.getCanciones().forEach(c -> System.out.printf("Título: %s\n\n", c.getTitulo()));
            }else {
                System.out.println("El cantante que ingreso no se encuentra registrado en la base de datos!!!");
            }
        }
    }

    private void mostrarCantantes(){
        cantantes = repositorio.findAll();

        cantantes.forEach(c -> System.out.printf("Cantante: %s - Descripción: %s - Genero: %s \n\n",
                c.getNombre(), c.getDescripcion(), c.getGenero()));
    }
}
