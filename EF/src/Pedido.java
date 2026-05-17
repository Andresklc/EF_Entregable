import java.time.LocalDateTime;
import java.util.ArrayList;

public class Pedido {

    //-----------------------------------------------------
    //Generamos los Atributos
    //-----------------------------------------------------
    private int idPedido;
    private String tipoDocumento;
    private String numDoc;
    private LocalDateTime fechaVenta;
    private String tipoOrden;
    private String tipoPago;
    private double total;
    private String estado;

    private Mesa mesa;
    private Cliente cliente;
    private Usuario usuario;

    //relacion 1 a * = Pedidos puede tener muchos detalles
    private ArrayList<DetallePedido> listaDetalles;

    //-----------------------------------------------------
    //Constructor por defecto
    //-----------------------------------------------------
    public Pedido(){
        listaDetalles = new ArrayList<>();
    }

    //-----------------------------------------------------
    // Sobrecarga de contructor
    //-----------------------------------------------------
    public Pedido(int idPedido, String tipoDocumento, String numDoc, LocalDateTime fechaVenta, String tipoOrden,
            String tipoPago, double total, String estado) {
        setIdPedido(idPedido);
        setTipoDocumento(tipoDocumento);
        setNumDoc(numDoc);
        setFechaVenta(fechaVenta);
        setTipoOrden(tipoOrden);
        setTipoPago(tipoPago);
        setTotal(total);
        setEstado(estado);
        listaDetalles = new ArrayList<>();
    }
    //-----------------------------------------------------
    //Get y Set
    //-----------------------------------------------------

    public Mesa getMesa() {
        return mesa;
    }

    public void setMesa(Mesa mesa) {
        this.mesa = mesa;
    }
    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }
    public Cliente getCliente() {
    return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }
    public int getIdPedido() {
        return idPedido;
    }

    private void setIdPedido(int idPedido) {
        this.idPedido = idPedido;
    }

    public String getTipoDocumento() {
        return tipoDocumento;
    }

    private void setTipoDocumento(String tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }

    public String getNumDoc() {
        return numDoc;
    }

    private void setNumDoc(String numDoc) {
        this.numDoc = numDoc;
    }

    public LocalDateTime getFechaVenta() {
        return fechaVenta;
    }

    private void setFechaVenta(LocalDateTime fechaVenta) {
        this.fechaVenta = fechaVenta;
    }

    public String getTipoOrden() {
        return tipoOrden;
    }

    private void setTipoOrden(String tipoOrden) {
        this.tipoOrden = tipoOrden;
    }

    public String getTipoPago() {
        return tipoPago;
    }

    private void setTipoPago(String tipoPago) {
        this.tipoPago = tipoPago;
    }

    public double getTotal() {
        return total;
    }

    private void setTotal(double total) {
        this.total = total;
    }

    public String getEstado() {
        return estado;
    }

    private void setEstado(String estado) {
        this.estado = estado;
    }
    //-----------------------------------------------------
    //Metodos
    //-----------------------------------------------------
    //Calcula el total sumando todos los subtotales
    public double calcularTotal(){

        double suma = 0;

        for(DetallePedido detalle : listaDetalles){
            suma += detalle.calcularTotal();
        }

        total = suma;

        return total;
    }

    public ArrayList<DetallePedido> getListaDetalles() {
    return listaDetalles;
    }

    //Agregar detalle
    public void agregarDetalle(DetallePedido detalle){

        listaDetalles.add(detalle);

        calcularTotal();
    }

    //Eliminar detalle
    public void eliminarDetalle(DetallePedido detalle){

        listaDetalles.remove(detalle);

        calcularTotal();
    }

    

}