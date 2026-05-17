public class Mesa {

    //-----------------------------------------------------
    //Generamos los Atributos
    //-----------------------------------------------------
    private int idMesa;
    private String numero;
    private String capacidad;
    private String estado;

    //-----------------------------------------------------
    //Constructor por defecto
    //----------------------------------------------------- 
    public Mesa(){
        
    }

    //-----------------------------------------------------
    // Sobrecarga de contructor
    //-----------------------------------------------------
    public Mesa(int _idMesa, String _numero, String _capacidad, String _estado){
        setIdMesa(_idMesa);
        setNumero(_numero);
        setCapacidad(_capacidad);
        setEstado(_estado);
    }

    //-----------------------------------------------------
    //Get y Set
    //-----------------------------------------------------
    public int getIdMesa() {
        return idMesa;
    }

    public void setIdMesa(int idMesa) {
        this.idMesa = idMesa;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(String capacidad) {
        this.capacidad = capacidad;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
