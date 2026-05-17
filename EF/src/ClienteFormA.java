import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class ClienteFormA extends JFrame {

    //---------------------------------------------------
    // COMPONENTES
    //---------------------------------------------------
    private JTextField txtBuscarDni = new JTextField();

    private JTextField txtNombres = new JTextField();
    private JTextField txtApellidos = new JTextField();
    private JTextField txtTelefono = new JTextField();
    private JTextField txtCorreo = new JTextField();

    private JButton btnBuscar = new JButton("Buscar");
    private JButton btnActualizar = new JButton("Actualizar");
    private JButton btnLimpiar = new JButton("Limpiar");

    private JLabel lblEstado = new JLabel("Listo");

    //---------------------------------------------------
    // CONSTRUCTOR
    //---------------------------------------------------
    public ClienteFormA() {

        setTitle("Actualizar Cliente");
        setSize(550, 420);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        setLayout(new BorderLayout());

        //---------------------------------------------------
        // TITULO
        //---------------------------------------------------
        JLabel lblTitulo = new JLabel(
                "Actualizar Cliente",
                SwingConstants.CENTER
        );

        lblTitulo.setFont(
                new Font("Calibri", Font.BOLD, 22)
        );

        lblTitulo.setOpaque(true);
        lblTitulo.setBackground(new Color(6,90,130));
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setPreferredSize(new Dimension(0,50));

        add(lblTitulo, BorderLayout.NORTH);

        //---------------------------------------------------
        // PANEL CENTRO
        //---------------------------------------------------
        JPanel panelCentro = new JPanel();

        panelCentro.setBorder(
                BorderFactory.createEmptyBorder(20,20,20,20)
        );

        panelCentro.setLayout(
                new GridLayout(6,2,10,12)
        );

        panelCentro.add(new JLabel("Buscar DNI:"));
        panelCentro.add(txtBuscarDni);

        panelCentro.add(new JLabel(""));
        panelCentro.add(btnBuscar);

        panelCentro.add(new JLabel("Nombres:"));
        panelCentro.add(txtNombres);

        panelCentro.add(new JLabel("Apellidos:"));
        panelCentro.add(txtApellidos);

        panelCentro.add(new JLabel("Telefono:"));
        panelCentro.add(txtTelefono);

        panelCentro.add(new JLabel("Correo:"));
        panelCentro.add(txtCorreo);

        add(panelCentro, BorderLayout.CENTER);

        //---------------------------------------------------
        // PANEL SUR
        //---------------------------------------------------
        JPanel panelSur = new JPanel(
                new BorderLayout()
        );

        //---------------------------------------------------
        // BOTONES
        //---------------------------------------------------
        JPanel panelBotones = new JPanel();

        btnActualizar.setBackground(
                new Color(40,167,69)
        );

        btnActualizar.setForeground(Color.WHITE);

        btnLimpiar.setBackground(
                new Color(220,53,69)
        );

        btnLimpiar.setForeground(Color.WHITE);

        panelBotones.add(btnActualizar);
        panelBotones.add(btnLimpiar);

        //---------------------------------------------------
        // ESTADO
        //---------------------------------------------------
        lblEstado.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        lblEstado.setBorder(
                BorderFactory.createEmptyBorder(
                        5,
                        5,
                        10,
                        5
                )
        );

        //---------------------------------------------------
        // AGREGAR
        //---------------------------------------------------
        panelSur.add(panelBotones, BorderLayout.CENTER);

        panelSur.add(lblEstado, BorderLayout.SOUTH);

        add(panelSur, BorderLayout.SOUTH);

        //---------------------------------------------------
        // EVENTOS
        //---------------------------------------------------
        btnBuscar.addActionListener(e -> buscarCliente());

        btnActualizar.addActionListener(
                e -> actualizarCliente()
        );

        btnLimpiar.addActionListener(e -> limpiar());

        //---------------------------------------------------
        // MOSTRAR
        //---------------------------------------------------
        setVisible(true);
    }

    //---------------------------------------------------
    // BUSCAR CLIENTE
    //---------------------------------------------------
    private void buscarCliente() {

        try {

            pruevaconexion p = new pruevaconexion();

            Connection cn =
                    DriverManager.getConnection(
                            p.urlBD(),
                            p.usrBD(),
                            p.pwdBD()
                    );

            ClienteConector conector =
                    new ClienteConector(cn);

            Cliente cliente =
                    conector.buscarCliente(
                            txtBuscarDni.getText()
                    );

            if (cliente != null) {

                txtNombres.setText(
                        cliente.getNombres()
                );

                txtApellidos.setText(
                        cliente.getApellidos()
                );

                txtTelefono.setText(
                        cliente.getTelefono()
                );

                txtCorreo.setText(
                        cliente.getCorreo()
                );

                lblEstado.setText(
                        "Cliente encontrado"
                );

            } else {

                JOptionPane.showMessageDialog(
                        null,
                        "Cliente no encontrado"
                );
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    null,
                    e.getMessage()
            );
        }
    }
    //---------------------------------------------------
    // ACTUALIZAR CLIENTE
    //---------------------------------------------------
    private void actualizarCliente() {

        try {

            pruevaconexion p = new pruevaconexion();

            Connection cn =
                    DriverManager.getConnection(
                            p.urlBD(),
                            p.usrBD(),
                            p.pwdBD()
                    );

            Cliente cliente = new Cliente(
                    0,
                    txtNombres.getText(),
                    txtApellidos.getText(),
                    txtBuscarDni.getText(),
                    txtTelefono.getText(),
                    txtCorreo.getText(),
                    java.time.LocalDate.now()
            );

            ClienteConector conector =
                    new ClienteConector(cn);

            boolean actualizado =
                    conector.actualizarCliente(cliente);

            if (actualizado) {

                JOptionPane.showMessageDialog(
                        null,
                        "Cliente actualizado"
                );

                lblEstado.setText(
                        "Actualizacion correcta"
                );

            } else {

                JOptionPane.showMessageDialog(
                        null,
                        "No se pudo actualizar"
                );
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    null,
                    e.getMessage()
            );
        }
    }

    //---------------------------------------------------
    // LIMPIAR
    //---------------------------------------------------
    private void limpiar() {

        txtBuscarDni.setText("");

        txtNombres.setText("");

        txtApellidos.setText("");

        txtTelefono.setText("");

        txtCorreo.setText("");

        lblEstado.setText("Listo");
    }
}