import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.time.LocalDate;

public class ClienteFormR extends JFrame {

    //---------------------------------------------------
    // COMPONENTES
    //---------------------------------------------------
    private JTextField txtNombres = new JTextField();
    private JTextField txtApellidos = new JTextField();
    private JTextField txtDni = new JTextField();
    private JTextField txtTelefono = new JTextField();
    private JTextField txtCorreo = new JTextField();

    private JButton btnGuardar = new JButton("Guardar");
    private JButton btnLimpiar = new JButton("Limpiar");

    private JLabel lblEstado = new JLabel("Listo");

    //---------------------------------------------------
    // CONSTRUCTOR
    //---------------------------------------------------
    public ClienteFormR() {

        setTitle("Gestion de Clientes");
        setSize(500, 380);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(0,0));

        //---------------------------------------------------
        // NORTE - TITULO
        //---------------------------------------------------
        JLabel lblTitulo = new JLabel(
                "Registro de Clientes",
                SwingConstants.LEFT
        );

        lblTitulo.setFont(
                new Font("Calibri", Font.BOLD, 18)
        );

        lblTitulo.setOpaque(true);
        lblTitulo.setBackground(new Color(6,90,130));
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setPreferredSize(new Dimension(0,45));

        add(lblTitulo, BorderLayout.NORTH);

        //---------------------------------------------------
        // CENTRO - FORMULARIO
        //---------------------------------------------------
        JPanel panelCentro = new JPanel();

        panelCentro.setBorder(
                BorderFactory.createEmptyBorder(20,20,20,20)
        );

        panelCentro.setLayout(
                new GridLayout(5,2,10,12)
        );

        panelCentro.add(new JLabel("Nombres:"));
        panelCentro.add(txtNombres);

        panelCentro.add(new JLabel("Apellidos:"));
        panelCentro.add(txtApellidos);

        panelCentro.add(new JLabel("DNI:"));
        panelCentro.add(txtDni);

        panelCentro.add(new JLabel("Telefono:"));
        panelCentro.add(txtTelefono);

        panelCentro.add(new JLabel("Correo:"));
        panelCentro.add(txtCorreo);

        add(panelCentro, BorderLayout.CENTER);

        //---------------------------------------------------
        // SUR - BOTONES Y ESTADO
        //---------------------------------------------------
        JPanel panelSur = new JPanel(new BorderLayout());

        JPanel panelBotones = new JPanel();

        btnGuardar.setBackground(new Color(40,167,69));
        btnGuardar.setForeground(Color.WHITE);

        btnLimpiar.setBackground(new Color(220,53,69));
        btnLimpiar.setForeground(Color.WHITE);

        panelBotones.add(btnGuardar);
        panelBotones.add(btnLimpiar);

        lblEstado.setBorder(
                BorderFactory.createEmptyBorder(5,10,5,10)
        );

        panelSur.add(panelBotones, BorderLayout.CENTER);
        panelSur.add(lblEstado, BorderLayout.SOUTH);

        add(panelSur, BorderLayout.SOUTH);

        //---------------------------------------------------
        // EVENTOS
        //---------------------------------------------------
        btnGuardar.addActionListener(e -> guardarCliente());

        btnLimpiar.addActionListener(e -> limpiar());

        //---------------------------------------------------
        // MOSTRAR
        //---------------------------------------------------
        setVisible(true);
    }

    //---------------------------------------------------
    // GUARDAR CLIENTE
    //---------------------------------------------------
    private void guardarCliente() {


        try {

            //---------------------------------------------------
            // CONEXION
            //---------------------------------------------------
             pruevaconexion p = new pruevaconexion();

            Connection cn =
                    DriverManager.getConnection(
                            p.urlBD(),
                            p.usrBD(),
                            p.pwdBD()
                    );



            //---------------------------------------------------
            // OBJETO CLIENTE
            //---------------------------------------------------
            Cliente cliente = new Cliente(
                    0,
                    txtNombres.getText(),
                    txtApellidos.getText(),
                    txtDni.getText(),
                    txtTelefono.getText(),
                    txtCorreo.getText(),
                    LocalDate.now()
            );

            //---------------------------------------------------
            // USAR CLIENTECONECTOR
            //---------------------------------------------------
            ClienteConector conector =
                    new ClienteConector(cn);

            conector.insertar(cliente);

            //---------------------------------------------------
            // MENSAJES
            //---------------------------------------------------
            lblEstado.setText(
                    "Cliente registrado correctamente"
            );

            JOptionPane.showMessageDialog(
                    null,
                    "Registro guardado"
            );

            limpiar();

        } catch (Exception ex) {

            lblEstado.setText("Error");

            JOptionPane.showMessageDialog(
                    null,
                    ex.getMessage()
            );
        }
    }

    //---------------------------------------------------
    // LIMPIAR
    //---------------------------------------------------
    private void limpiar() {

        txtNombres.setText("");
        txtApellidos.setText("");
        txtDni.setText("");
        txtTelefono.setText("");
        txtCorreo.setText("");
        txtNombres.requestFocus();
    }
}