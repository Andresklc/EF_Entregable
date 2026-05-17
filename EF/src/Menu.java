import java.util.ArrayList;

public class Menu {
    //-----------------------------------------------------
    //Generamos los Atributos
    //-----------------------------------------------------
    private int idMenu;
    private String nombre;
    private String categoria;
    private String descripcion;
    private Double precio;
    private int stock;
    private boolean estado;

    private ArrayList<DetallePedido> listaDetalles;
    //-----------------------------------------------------
    //Constructor por defecto
    //----------------------------------------------------- 
    public Menu(){
    listaDetalles = new ArrayList<>();
    }
    
    //-----------------------------------------------------
    // Sobrecarga de contructor
    //-----------------------------------------------------
    public Menu(int _idMenu, String _nombre, String _categoria, String _descripcion,Double _precio, int _stock, boolean _estado){
        setIdMenu(_idMenu);
        setNombre(_nombre);
        setCategoria(_categoria);
        setDescripcion(_descripcion);
        setPrecio(_precio);
        setStock(_stock);
        setEstado(_estado);
        listaDetalles = new ArrayList<>();
    }

    //-----------------------------------------------------
    //Get y Set
    //-----------------------------------------------------
    public int getIdMenu() {
        return idMenu;
    }

    public void setIdMenu(int idMenu) {
        this.idMenu = idMenu;
    }

    public String getNombre() {
        return nombre;
    }

    private void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCategoria() {
        return categoria;
    }

    private void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getDescripcion() {
        return descripcion;
    }

    private void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Double getPrecio() {
        return precio;
    }

    private void setPrecio(Double precio) {
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }

    private void setStock(int stock) {        
        this.stock = stock;
    }

    public boolean isEstado() {
        return estado;
    }

    private void setEstado(boolean estado) {
        this.estado = estado;
    }

    
    //-----------------------------------------------------
    //Metodos
    //-----------------------------------------------------
   public void actualizaStock(int cantidad){
        this.stock -= cantidad;

        if(this.stock <= 0){

            this.stock = 0;
            setEstado(false);

        }
    }
    public void agregarDetalle(DetallePedido detalle){

        listaDetalles.add(detalle);
    }
    public void eliminarDetalle(DetallePedido detalle){

        listaDetalles.remove(detalle);

    }
}
