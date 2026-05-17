public class DetallePedido {
    
    //-----------------------------------------------------
    //Generamos los Atributos
    //-----------------------------------------------------
    private int idDetalle;
    private int cantidad;
    private double precioUnitario;
    private double subtotal;
    private Menu menu;

    //-----------------------------------------------------
    //Constructor por defecto
    //-----------------------------------------------------
    public DetallePedido(){}

    //-----------------------------------------------------
    // Sobrecarga de contructor
    //-----------------------------------------------------
    public DetallePedido(int idDetalle, int cantidad, double precioUnitario) {
        setIdDetalle(idDetalle);
        setCantidad(cantidad);
        setPrecioUnitario(precioUnitario);
        setSubtotal(calcularTotal());
    }

    //-----------------------------------------------------
    //Get y Set
    //-----------------------------------------------------
    public Menu getMenu() {
        return menu;
    }

    public void setMenu(Menu menu) {
        this.menu = menu;
    }
    
    public int getIdDetalle() {
        return idDetalle;
    }
    private void setIdDetalle(int idDetalle) {
        this.idDetalle = idDetalle;
    }
    public int getCantidad() {
        return cantidad;
    }
    private void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }
    public double getPrecioUnitario() {
        return precioUnitario;
    }
    private void setPrecioUnitario(double precioUnitario) {
        this.precioUnitario = precioUnitario;
    }
    public double getSubtotal() {
        return subtotal;
    }
    private void setSubtotal(double subtotal) {
        this.subtotal = subtotal;
    }
    //-----------------------------------------------------
    //Metodos
    //-----------------------------------------------------
    public double calcularTotal(){
        return getCantidad() * getPrecioUnitario();
    }

}
