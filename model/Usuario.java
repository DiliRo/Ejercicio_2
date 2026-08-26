public class Usuario {
    private String nombre;
    private String nombreUsuario;
    private int edad;
    private Pelicula[] pelicula;

    
    public Usuario(){

    }

    public Usuario(String nombre, String nombreUsuario, int edad){
        this.nombre = nombre;
        this.nombreUsuario = nombreUsuario;
        this.edad = edad;
    }

    public String getNombre(){
        return nombre;
    }

    public void setNombre(String nombre){
        this.nombre = nombre;
    }

    public String getNombreUsuario(){
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario){
        this.nombreUsuario = nombreUsuario;
    }

    public int getEdad(){
        return edad;
    }

    public void setEdad(int edad){
        this.edad = edad;
    }

    public Pelicula[] getPelicula() {
        return pelicula;
    }

    public void setPelicula(Pelicula[] pelicula) {
        this.pelicula = pelicula;
    }

}