public class Pelicula {
    private String nombre;
    private int calificacion;

    public Pelicula (String nombre, int calificacion){
        this.nombre = nombre;
        this.calificacion = calificacion;

    }

    public Pelicula (){

    }

    public String getNombrePelicula(){
        return nombre;
    }

    public void setNombre (String nombrePelicula){
        this.nombre = nombrePelicula;
    }

    public void setCalificacion (int calificacion){
        this.calificacion = calificacion;
    }

    public int getCalificacion (){
        return calificacion;
    }

}
