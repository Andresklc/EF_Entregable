import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.DriverManager;

public class MesaForm extends JFrame {

    //---------------------------------------------------
    // COMPONENTES
    //---------------------------------------------------
    private JTextField txtNumero =
            new JTextField();

    private JTextField txtCapacidad =
            new JTextField();

    private JComboBox<String> cbEstado =
            new JComboBox<>();

    //---------------------------------------------------
    // BOTONES
    //---------------------------------------------------
    private JButton btnGuardar =
            new JButton("Guardar");

    private JButton btnLimpiar =
            new JButton("Limpiar");

    //---------------------------------------------------
    // LABEL
    //---------------------------------------------------
    private JLabel lblEstado =
            new JLabel("Listo");

    //---------------------------------------------------
    // CONSTRUCTOR
    //---------------------------------------------------
    public MesaForm() {

        setTitle("Registrar Mesa");

        setSize(450,350);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        setLayout(new BorderLayout());

        //---------------------------------------------------
        // TITULO
        //---------------------------------------------------
        JLabel lblTitulo = new JLabel(
                "REGISTRO DE MESAS",
                SwingConstants.CENTER
        );

        lblTitulo.setFont(
                new Font(
                        "Calibri",
                        Font.BOLD,
                        22
                )
        );

        lblTitulo.setOpaque(true);

        lblTitulo.setBackground(
                new Color(6,90,130)
        );

        lblTitulo.setForeground(Color.WHITE);

        lblTitulo.setPreferredSize(
                new Dimension(0,50)
        );

        add(lblTitulo, BorderLayout.NORTH);

        //---------------------------------------------------
        // PANEL CENTRO
        //---------------------------------------------------
        JPanel panelCentro = new JPanel();

        panelCentro.setBorder(
                BorderFactory.createEmptyBorder(
                        20,
                        20,
                        20,
                        20
                )
        );

        panelCentro.setLayout(
                new GridLayout(3,2,10,10)
        );

        //---------------------------------------------------
        // ESTADOS
        //---------------------------------------------------
        cbEstado.addItem("Disponible");

        cbEstado.addItem("Ocupada");

        //---------------------------------------------------
        // CAMPOS
        //---------------------------------------------------
        panelCentro.add(
                new JLabel("Numero Mesa:")
        );

        panelCentro.add(txtNumero);

        panelCentro.add(
                new JLabel("Capacidad:")
        );

        panelCentro.add(txtCapacidad);

        panelCentro.add(
                new JLabel("Estado:")
        );

        panelCentro.add(cbEstado);

        add(panelCentro, BorderLayout.CENTER);

        //---------------------------------------------------
        // PANEL SUR
        //---------------------------------------------------
        JPanel panelSur =
                new JPanel(new BorderLayout());

        JPanel panelBotones =
                new JPanel();

        btnGuardar.setBackground(
                new Color(40,167,69)
        );

        btnGuardar.setForeground(
                Color.WHITE
        );

        btnLimpiar.setBackground(
                new Color(220,53,69)
        );

        btnLimpiar.setForeground(
                Color.WHITE
        );

        panelBotones.add(btnGuardar);

        panelBotones.add(btnLimpiar);

        lblEstado.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        panelSur.add(
                panelBotones,
                BorderLayout.CENTER
        );

        panelSur.add(
                lblEstado,
                BorderLayout.SOUTH
        );

        add(panelSur, BorderLayout.SOUTH);

        //---------------------------------------------------
        // EVENTOS
        //---------------------------------------------------
        btnGuardar.addActionListener(
                e -> guardarMesa()
        );

        btnLimpiar.addActionListener(
                e -> limpiar()
        );

        //---------------------------------------------------
        // MOSTRAR
        //---------------------------------------------------
        setVisible(true);
    }

    //---------------------------------------------------
    // GUARDAR MESA
    //---------------------------------------------------
    private void guardarMesa() {

        try {

            //---------------------------------------------------
            // CONEXION
            //---------------------------------------------------
            pruevaconexion p =
                    new pruevaconexion();

            Connection cn =
                    DriverManager.getConnection(
                            p.urlBD(),
                            p.usrBD(),
                            p.pwdBD()
                    );

            //---------------------------------------------------
            // OBJETO MESA
            //---------------------------------------------------
            Mesa mesa = new Mesa(
                    0,
                    txtNumero.getText(),
                    txtCapacidad.getText(),
                    cbEstado.getSelectedItem()
                            .toString()
            );

            //---------------------------------------------------
            // CONECTOR
            //---------------------------------------------------
            MesaConector conector =
                    new MesaConector(cn);

            conector.insertar(mesa);

            lblEstado.setText(
                    "Mesa registrada"
            );

            limpiar();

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

        txtNumero.setText("");

        txtCapacidad.setText("");

        cbEstado.setSelectedIndex(0);

        lblEstado.setText("Listo");
    }
}