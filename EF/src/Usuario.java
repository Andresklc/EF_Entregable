import java.util.ArrayList;

public class Usuario {

    //-----------------------------------------------------
    //Generamos los Atributos
    //-----------------------------------------------------
    private int idUsuario;
    private String nombre;
    private String usuario;
    private String contraseña;
    private String estado;
    
    public Roles rol;
     //relacion 1 a * = Usuario puede registrar muchos pedidos
    private ArrayList<Pedido> listaPedidos;
    //-----------------------------------------------------
    //Constructor por defecto
    //----------------------------------------------------- 
   
    public Usuario(){
        listaPedidos = new ArrayList<>();
    }

    //-----------------------------------------------------
    // Sobrecarga de contructor
    //-----------------------------------------------------
    public Usuario(int idUsuario, String nombre, String usuario, String contraseña, String estado, Roles rol) {
        setIdUsuario(idUsuario);
        setNombre(nombre);
        setUsuario(usuario);
        setContraseña(contraseña);
        setEstado(estado);
        setRol(rol);
        listaPedidos = new ArrayList<>();
    }

    //-----------------------------------------------------
    //Get y Set
    //-----------------------------------------------------
    public int getIdUsuario() {
        return idUsuario;
    }
    private void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }
    public String getNombre() {
        return nombre;
    }
    private void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getUsuario() {
        return usuario;
    }
    private void setUsuario(String usuario) {
        this.usuario = usuario;
    }
    public String getContraseña() {
        return contraseña;
    }
    private void setContraseña(String contraseña) {
        this.contraseña = contraseña;
    }
    public String getEstado() {
        return estado;
    }
    private void setEstado(String estado) {
        this.estado = estado;
    }
    public Roles getRol() {
        return rol;
    }
    private void setRol(Roles rol) {
        this.rol = rol;
    }

    //-----------------------------------------------------
    //Metodos
    //-----------------------------------------------------

    public boolean iniciarSesion(String usuario, String contraseña){
        return this.usuario.equals(usuario)&& this.contraseña.equals(contraseña);
    }
    public void cerrarSesion(){
        System.out.println("Sesión cerrada");
    }
    public boolean estaActivo(){
        return estado.equalsIgnoreCase("Activo");
    }
    public void agregarPedido(Pedido pedido){
    listaPedidos.add(pedido);
    }
    public void eliminarPedido(Pedido pedido){
    listaPedidos.remove(pedido);
    }
}
