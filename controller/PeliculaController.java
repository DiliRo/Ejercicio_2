package controller;

import model2.Pelicula;
import model2.Usuario;
import java.util.ArrayList;

public class PeliculaController {
    private Usuario usuario;
    private ArrayList<Pelicula> peliculas;
    

    public PeliculaController(){
        peliculas = new ArrayList<>();
    }

    public void crearUsuario(String nombre, String nombreUsurio, int edad){
        usuario = new Usuario(nombre,nombreUsurio,edad);
    }

    public void calificarPelicula(String nombre, int calificacion){
        if(peliculas.size()>9){
            System.out.println("Ya no puedes agregar mas calificaciones");
        }else{
            Pelicula pelicula = new Pelicula (nombre, calificacion);
            peliculas.add(pelicula);
            usuario.setPelicula(peliculas);
            System.out.println(peliculas);
            System.out.println(peliculas.size());
        }

    }

}
