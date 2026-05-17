import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Cliente {
    //-----------------------------------------------------
    //Generamos los Atributos
    //-----------------------------------------------------
    private int idCliente;
    private String nombres;
    private String apellidos;
    private String dni;
    private String telefono;
    private String correo;
    private LocalDate fechaRegistro;
   
    //relacion 1 a * = cliente puede comprar varias veces
    private List<Pedido> historialPedidos;
    //-----------------------------------------------------
    //Constructor por defecto
    //-----------------------------------------------------

    
    public Cliente(){

        this.historialPedidos = new ArrayList<>();

    }

    //-----------------------------------------------------
    // Sobrecarga de contructor
    //-----------------------------------------------------
    public Cliente(int _idCliente, String _nombres, String _apellidos, 
        String _dni, String _telefono, String _correo, LocalDate _fechaRegistro){
        setIdCliente(_idCliente);
        setNombres(_nombres);
        setApellidos(_apellidos);
        setDni(_dni);
        setTelefono(_telefono);
        setCorreo(_correo);
        setFechaRegistro(_fechaRegistro);
        historialPedidos = new ArrayList<>();
    }
    //-----------------------------------------------------
    //Get y Set
    //-----------------------------------------------------
    public int getIdCliente() {
        return idCliente;
    }

    private void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public String getNombres() {
        return nombres;
    }

    private void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    private void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getDni() {
        return dni;
    }

    private void setDni(String dni) {
        if(dni == null || dni.isBlank()){// VALIDAR VACIO
        throw new IllegalArgumentException("El DNI no puede estar vacio");
        }

        if(!dni.matches("\\d+")){// VALIDAR SOLO NUMEROS

            throw new IllegalArgumentException( "El DNI solo debe contener numeros");
        }


        if(dni.length() != 8){// VALIDAR 8 DIGITOS

            throw new IllegalArgumentException("El DNI debe tener 8 digitos");
        }


        this.dni = dni;
    }

    public String getTelefono() {
        return telefono;
    }

    private void setTelefono(String telefono) {

        if(telefono == null || telefono.isBlank()){// VALIDAR VACIO

            throw new IllegalArgumentException( "El telefono no puede estar vacio");
        }

        if(!telefono.matches("\\d+")){// VALIDAR SOLO NUMEROS

            throw new IllegalArgumentException("El telefono solo debe contener numeros");
        }

        if(telefono.length() != 9){ // VALIDAR 9 DIGITOS

            throw new IllegalArgumentException("El telefono debe tener 9 digitos");
        }

        if(!telefono.startsWith("9")){// VALIDAR QUE EMPIECE EN 9

            throw new IllegalArgumentException("El telefono debe comenzar con 9");
        }

        this.telefono = telefono;
    }

    public String getCorreo() {
        return correo;
    }

    private void setCorreo(String correo) {
        this.correo = correo;
    }

    public LocalDate getFechaRegistro() {
        return fechaRegistro;
    }

    private void setFechaRegistro(LocalDate fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }
    //-----------------------------------------------------
    //Metodos 
    //-----------------------------------------------------
    public void actualizaDatos(String _nombres, String _apellidos, String _dni, String _telefono, String _correo){
        setNombres(_nombres);
        setApellidos(_apellidos);
        setDni(_dni);
        setTelefono(_telefono);
        setCorreo(_correo);                                    
    }
    
    public List<Pedido> obtenerHistorialVentas() {
        return historialPedidos;
    }

    public void agregarPedido(Pedido pedido){
        historialPedidos.add(pedido);
    } 
}
