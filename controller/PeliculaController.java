package controller;

import java.util.ArrayList;
import model2.Pelicula;
import model2.Usuario;

public class PeliculaController {
    private Usuario usuario;
    private ArrayList<Pelicula> peliculas;
    

    public PeliculaController(){
        peliculas = new ArrayList<>();
    }

    public void crearUsuario(String nombre, String nombreUsurio, int edad){
        usuario = new Usuario(nombre,nombreUsurio,edad);
    }

    public Usuario listarUsuario(){
        return usuario;
    }

    public void calificarPelicula(String nombre, int calificacion){
        if(peliculas.size()>9){
            System.out.println("Ya no puedes agregar mas calificaciones");
        }else{
            Pelicula pelicula = new Pelicula (nombre, calificacion);
            peliculas.add(pelicula);
            usuario.setPelicula(peliculas);
        }

    }

    public void obtenerPeliculas(){
        ArrayList<Pelicula> peliculasTotales = usuario.getPelicula();
        for(int i = 0; i<peliculas.size();i++){
            if (peliculasTotales.isEmpty()) {
                System.out.println("No se han añadido peliculas");
            }else{
                System.out.println((i+1) + " " + peliculasTotales.get(i).toString());
            }
        }
    }

    public void obtenerPelicula(int id){
        ArrayList<Pelicula> peliculasTotales = usuario.getPelicula();
        if (peliculasTotales.size()< id || peliculasTotales.isEmpty()) {
            System.out.println("Aun no se ha añadido esa pelicula");
        }else{
            System.out.println(peliculasTotales.get(id-1).toString());
        }
            
    }

    public void editarCalificacion(int id, int calificacion){
        ArrayList<Pelicula> peliculasTotales = usuario.getPelicula();
        if (peliculasTotales.size()< id || peliculasTotales.isEmpty()) {
            System.out.println("Aun no se ha añadido esa pelicula");
        }else{
            peliculasTotales.get(id-1).setCalificacion(calificacion);
            System.out.println(peliculasTotales.get(id-1));
        }
    }

    public void calificacionPromedio(){
        int acumulador = 0;
        int calificacionPro = 0;
        ArrayList<Pelicula> peliculasTotales = usuario.getPelicula();
        for(int i = 0; i<peliculas.size();i++){
                if (peliculasTotales.isEmpty()) {
                    System.out.println("No se han añadido peliculas");
                }else{
                    acumulador = acumulador + peliculasTotales.get(i).getCalificacion();
                    calificacionPro = (acumulador/peliculasTotales.size());
                }
            } 
             System.out.println("Hola " +  usuario.getNombreUsuario() + "haz calificacado un total de: " + peliculas.size() + " peliculas, tiene una calificación promedio de: "+ calificacionPro);
        }
    
    public void calificacionAlta(){
        ArrayList<Pelicula> peliculasTotales = usuario.getPelicula();
        if (peliculasTotales.isEmpty()){
            System.out.println("No ha agregado ninguna película");
        } else {
            int calificacionAlta = peliculasTotales.get(0).getCalificacion();
            int posicion = 0;
            for(int i=1; i<peliculasTotales.size(); i++){
                if(peliculasTotales.get(i).getCalificacion() > calificacionAlta){
                    calificacionAlta = peliculasTotales.get(i).getCalificacion();
                    posicion = 1;
                }
            }
            
            System.out.println("Calificación más Alta: "+ calificacionAlta + "   Pelicula: " + peliculasTotales.get(posicion).toString());

        }


    }

    public void calificacionBaja(){
        ArrayList<Pelicula> peliculasTotales = usuario.getPelicula();
        if (peliculasTotales.isEmpty()){
            System.out.println("No ha agregado ninguna película");
        } else {
            int calificacionBaja = peliculasTotales.get(0).getCalificacion();
            int posicion = 0;
            for(int i=1; i<peliculasTotales.size(); i++){
                if(peliculasTotales.get(i).getCalificacion() < calificacionBaja){
                    calificacionBaja = peliculasTotales.get(i).getCalificacion();
                    posicion = 1;
                }
            }
            
            System.out.println("Calificación más Baja: "+ calificacionBaja + "   Pelicula: " + peliculasTotales.get(posicion).toString());

        }


    }

    public void peliculasCalificadas(){
        ArrayList<Pelicula> peliculasTotales = usuario.getPelicula();
        int calificadas = peliculasTotales.size();
        int disponibles = 10 - calificadas;
        System.out.println("Calificadas: " + calificadas + "Espacios disponibles para calificar (10 permitidos): " + disponibles);
    }
}
