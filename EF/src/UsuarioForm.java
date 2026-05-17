import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UsuarioForm extends JFrame {

    //---------------------------------------------------
    // COMPONENTES
    //---------------------------------------------------
    private JTextField txtNombre =
            new JTextField();

    private JTextField txtUsuario =
            new JTextField();

    private JPasswordField txtPassword =
            new JPasswordField();

    private JComboBox<String> cbEstado =
            new JComboBox<>();

    private JComboBox<String> cbRol =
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
    public UsuarioForm() {

        setTitle("Registrar Usuario");

        setSize(500,450);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        setLayout(new BorderLayout());

        //---------------------------------------------------
        // TITULO
        //---------------------------------------------------
        JLabel lblTitulo = new JLabel(
                "REGISTRO DE USUARIOS",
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
                new GridLayout(5,2,10,10)
        );

        //---------------------------------------------------
        // COMBOS
        //---------------------------------------------------
        cbEstado.addItem("Activo");

        cbEstado.addItem("Inactivo");

        cargarRoles();

        //---------------------------------------------------
        // CAMPOS
        //---------------------------------------------------
        panelCentro.add(
                new JLabel("Nombre:")
        );

        panelCentro.add(txtNombre);

        panelCentro.add(
                new JLabel("Usuario:")
        );

        panelCentro.add(txtUsuario);

        panelCentro.add(
                new JLabel("Contraseña:")
        );

        panelCentro.add(txtPassword);

        panelCentro.add(
                new JLabel("Estado:")
        );

        panelCentro.add(cbEstado);

        panelCentro.add(
                new JLabel("Rol:")
        );

        panelCentro.add(cbRol);

        add(panelCentro, BorderLayout.CENTER);

        //---------------------------------------------------
        // PANEL SUR
        //---------------------------------------------------
        JPanel panelSur =
                new JPanel(new BorderLayout());

        JPanel panelBotones =
                new JPanel();

        panelBotones.add(btnGuardar);

        panelBotones.add(btnLimpiar);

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
                e -> guardarUsuario()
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
    // CARGAR ROLES
    //---------------------------------------------------
    private void cargarRoles() {

        try {

            pruevaconexion p =
                    new pruevaconexion();

            Connection cn =
                    DriverManager.getConnection(
                            p.urlBD(),
                            p.usrBD(),
                            p.pwdBD()
                    );

            String sql = """
                SELECT nombre
                FROM roles
            """;

            PreparedStatement ps =
                    cn.prepareStatement(sql);

            ResultSet rs =
                    ps.executeQuery();

            while (rs.next()) {

                cbRol.addItem(
                        rs.getString("nombre")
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
    // OBTENER ID ROL
    //---------------------------------------------------
    private int obtenerIdRol(
            String nombreRol
    ) {

        int id = 0;

        try {

            pruevaconexion p =
                    new pruevaconexion();

            Connection cn =
                    DriverManager.getConnection(
                            p.urlBD(),
                            p.usrBD(),
                            p.pwdBD()
                    );

            String sql = """
                SELECT idRol
                FROM roles
                WHERE nombre = ?
            """;

            PreparedStatement ps =
                    cn.prepareStatement(sql);

            ps.setString(1, nombreRol);

            ResultSet rs =
                    ps.executeQuery();

            if (rs.next()) {

                id = rs.getInt("idRol");
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    null,
                    e.getMessage()
            );
        }

        return id;
    }

    //---------------------------------------------------
    // GUARDAR USUARIO
    //---------------------------------------------------
    private void guardarUsuario() {

        try {

            pruevaconexion p =
                    new pruevaconexion();

            Connection cn =
                    DriverManager.getConnection(
                            p.urlBD(),
                            p.usrBD(),
                            p.pwdBD()
                    );

            //---------------------------------------------------
            // ROL
            //---------------------------------------------------
            String nombreRol =
                    cbRol.getSelectedItem()
                            .toString();

            int idRol =
                    obtenerIdRol(nombreRol);

            Roles rol =
                    new Roles(
                            idRol,
                            nombreRol,
                            ""
                    );

            //---------------------------------------------------
            // USUARIO
            //---------------------------------------------------
            Usuario usuario =
                    new Usuario(
                            0,
                            txtNombre.getText(),
                            txtUsuario.getText(),
                            String.valueOf(
                                    txtPassword.getPassword()
                            ),
                            cbEstado.getSelectedItem()
                                    .toString(),
                            rol
                    );

            //---------------------------------------------------
            // CONECTOR
            //---------------------------------------------------
            UsuarioConector conector =
                    new UsuarioConector(cn);

            conector.insertar(usuario);

            lblEstado.setText(
                    "Usuario registrado"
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

        txtUsuario.setText("");

        txtPassword.setText("");

        cbEstado.setSelectedIndex(0);

        cbRol.setSelectedIndex(0);

        lblEstado.setText("Listo");
    }
}