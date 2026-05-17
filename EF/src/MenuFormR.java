import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.DriverManager;

public class MenuFormR extends JFrame {

    //---------------------------------------------------
    // COMPONENTES
    //---------------------------------------------------
    private JTextField txtNombre =
            new JTextField();

    private JTextField txtCategoria =
            new JTextField();

    private JTextArea txtDescripcion =
            new JTextArea();

    private JTextField txtPrecio =
            new JTextField();

    private JTextField txtStock =
            new JTextField();

    private JCheckBox chkEstado =
            new JCheckBox("Disponible");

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
    public MenuFormR() {

        setTitle("Registrar Menu");

        setSize(550,550);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        setLayout(new BorderLayout());

        //---------------------------------------------------
        // TITULO
        //---------------------------------------------------
        JLabel lblTitulo = new JLabel(
                "REGISTRO MENU",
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
                new GridLayout(6,2,10,10)
        );

        //---------------------------------------------------
        // CAMPOS
        //---------------------------------------------------
        panelCentro.add(
                new JLabel("Nombre:")
        );

        panelCentro.add(txtNombre);

        panelCentro.add(
                new JLabel("Categoria:")
        );

        panelCentro.add(txtCategoria);

        panelCentro.add(
                new JLabel("Descripcion:")
        );

        JScrollPane scroll =
                new JScrollPane(txtDescripcion);

        panelCentro.add(scroll);

        panelCentro.add(
                new JLabel("Precio:")
        );

        panelCentro.add(txtPrecio);

        panelCentro.add(
                new JLabel("Stock:")
        );

        panelCentro.add(txtStock);

        panelCentro.add(
                new JLabel("Estado:")
        );

        panelCentro.add(chkEstado);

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
                e -> guardarMenu()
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
    // GUARDAR MENU
    //---------------------------------------------------
    private void guardarMenu() {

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
            // OBJETO MENU
            //---------------------------------------------------
            Menu menu = new Menu(
                    0,
                    txtNombre.getText(),
                    txtCategoria.getText(),
                    txtDescripcion.getText(),
                    Double.parseDouble(
                            txtPrecio.getText()
                    ),
                    Integer.parseInt(
                            txtStock.getText()
                    ),
                    chkEstado.isSelected()
            );

            //---------------------------------------------------
            // CONECTOR
            //---------------------------------------------------
            MenuConector conector =
                    new MenuConector(cn);

            conector.insertar(menu);

            lblEstado.setText(
                    "Producto registrado"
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

        txtNombre.setText("");

        txtCategoria.setText("");

        txtDescripcion.setText("");

        txtPrecio.setText("");

        txtStock.setText("");

        chkEstado.setSelected(false);

        lblEstado.setText("Listo");
    }
}