package view;
import java.util.Scanner;

import controller.PeliculaController;
public class PeliculaView {
    Scanner sc = new Scanner(System.in);
    
    PeliculaController controller = new PeliculaController();

    public void ingresarDatos(){
        System.out.println("Ingrese un nombre y un apellido");
        String nombre = sc.nextLine();

        System.out.println("Ingrese un nombre de usuario");
        String nombreUsurio = sc.nextLine();

        System.out.println("Ingrese su edad");
        int edad = sc.nextInt();

        controller.crearUsuario(nombre, nombreUsurio, edad);
    }

    public void añadirCalificacion(){
        System.out.println("Ingrese el nombre de su pelicula");
        String pelicula = sc.nextLine();

        System.out.println("Ingrese la calificación");
        int calificacion  = sc.nextInt();
        
        while(calificacion <1 || calificacion >10){
            System.out.println("La calificación debe de estar en 1 y 10");
            System.out.println("Ingrese la calificación");
            calificacion  = sc.nextInt();
        }
        controller.calificarPelicula(pelicula, calificacion);
        
    }
        public void menu(){
        int opcion;
        do{ 
            System.out.println("--------- Salon de Musica UVG --------");
            System.out.println("   Opcion 1: Añadir musico");
            System.out.println("   Opcion 2: Ver musico añadido");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    ingresarDatos();
                    break;
                case 2:
                    añadirCalificacion();
                    break;
                default:
                    System.err.println("Opción no valida");
            }
        } while(opcion != 3);
    }

    
}
