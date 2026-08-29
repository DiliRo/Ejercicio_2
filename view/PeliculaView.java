package view;
import controller.PeliculaController;
import java.util.Scanner;
public class PeliculaView {
    Scanner sc = new Scanner(System.in);
    
    PeliculaController controller = new PeliculaController();

    public void ingresarDatos(){
        
            System.out.println("Ingrese un nombre y un apellido");
            String nombre = sc.nextLine();

            System.out.println("Ingrese un nombre de usuario");
            String nombreUsurio = sc.nextLine();

            System.out.println("Ingrese su edad");
            int  edad = sc.nextInt();
            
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

    public void verPeliculas(){
        controller.obtenerPeliculas();
    }

    public void consultarUnaPelicula(){
        System.out.println("Ingrese el id de su pelicula");
        int id  = sc.nextInt();

        controller.obtenerPelicula(id);
    }

    public void editarCalificacionPelicula(){
        System.out.println("Ingrese el id de su pelicula");
        int id  = sc.nextInt();

        System.out.println("Ingrese la nueva calificación");
        int calificacion  = sc.nextInt();
        
        while(calificacion <1 || calificacion >10){
            System.out.println("La calificación debe de estar en 1 y 10");
            System.out.println("Ingrese la calificación");
            calificacion  = sc.nextInt();
        }

        controller.editarCalificacion(id, calificacion);
    }

    public void calificacionAlta(){
        controller.calificacionAlta();
    }

    public void calificacionBaja(){
        controller.calificacionBaja();
    }

    public void peliculasCalificadas(){
        controller.peliculasCalificadas();
    }


    public void calificacionPromedioUsuario(){
        controller.calificacionPromedio();
    }
        public void menu(){
        int opcion;
        ingresarDatos();
        do{ 
            System.out.println("--------- Sistema de peliculas --------");
            System.out.println("Bienvenido " + controller.listarUsuario().getNombreUsuario());
            System.out.println("   Opcion 1: Agregar Pelicula");
            System.out.println("   Opcion 2: Consultar Peliculas");
            System.out.println("   Opcion 3: Consultar una pelicula");
            System.out.println("   Opcion 4: Modificar calificación");
            System.out.println("   Opcion 5: Calcular calificación promedio");
            System.out.println("   Opcion 6: Calificación mas alta");
            System.out.println("   Opcion 7: Calificación mas baja");
            System.out.println("   Opcion 8: Cantidad de peliculas calificadas");
            System.out.println("   Opcion 9: Salir");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    añadirCalificacion();
                    break;
                case 2:
                    verPeliculas();
                    break;
                case 3:
                    consultarUnaPelicula();
                    break;
                case 4:
                    editarCalificacionPelicula();
                    break;
                case 5 :
                    calificacionPromedioUsuario();
                    break;
                case 6:
                    calificacionAlta();
                    break;
                case 7:
                    calificacionBaja();
                    break;
                case 8:
                    peliculasCalificadas();
                    break;    

                default:
                    System.err.println("Opción no valida");
            }
        } while(opcion != 9);
    }

    
}
