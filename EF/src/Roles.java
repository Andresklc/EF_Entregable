import java.util.ArrayList;

public class Roles {

    //-----------------------------------------------------
    //Generamos los Atributos
    //-----------------------------------------------------
    private int idRol;
    private String nombre;
    private String descripcion;

     //relacion 1 a * = Un rol puede tener muchos usuarios
    private ArrayList<Usuario> listaUsuario;
    //-----------------------------------------------------
    //Constructor por defecto
    //-----------------------------------------------------
    public Roles(){
        listaUsuario = new ArrayList<>();
    }

    //-----------------------------------------------------
    // Sobrecarga de contructor
    //-----------------------------------------------------
    public Roles(int idRol, String nombre, String descripcion) {

        setIdRol(idRol);
        setNombre(nombre);
        setDescripcion(descripcion);

        listaUsuario = new ArrayList<>();
    }
    
    //-----------------------------------------------------
    //Get y Set
    //-----------------------------------------------------
    public int getIdRol() {
        return idRol;
    }

    private void setIdRol(int idRol) {
        this.idRol = idRol;
    }

    public String getNombre() {
        return nombre;
    }

    private void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    private void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    //-----------------------------------------------------
    //Metodos
    //-----------------------------------------------------

    public void agregarUsuario(Usuario usuario){

        listaUsuario.add(usuario);

    }

    public void mostrarUsuarios(){

    System.out.println("Rol: " + nombre);

    for(Usuario usuario : listaUsuario){

        System.out.println(usuario.getNombre());

    }
}
    
}
