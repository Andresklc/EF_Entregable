import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Interfaz extends JFrame {

    //---------------------------------------------------
    // COMPONENTES LOGIN
    //---------------------------------------------------
    private JTextField txtUsuario =
            new JTextField();

    private JPasswordField txtPassword =
            new JPasswordField();

    private JButton btnIngresar =
            new JButton("Ingresar");

    //---------------------------------------------------
    // PANEL MENU
    //---------------------------------------------------
    private JPanel panelMenu =
            new JPanel();

    //---------------------------------------------------
    // CONSTRUCTOR
    //---------------------------------------------------
    public Interfaz() {

        setTitle("Sistema Restaurante");

        setSize(700,500);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(EXIT_ON_CLOSE);

        mostrarLogin();

        setVisible(true);
    }

    //---------------------------------------------------
    // LOGIN
    //---------------------------------------------------
    private void mostrarLogin() {

        JPanel panelLogin =
                new JPanel();

        panelLogin.setLayout(null);

        //---------------------------------------------------
        // TITULO
        //---------------------------------------------------
        JLabel lblTitulo =
                new JLabel(
                        "INICIO DE SESION"
                );

        lblTitulo.setFont(
                new Font(
                        "Calibri",
                        Font.BOLD,
                        22
                )
        );

        //---------------------------------------------------
        // LABELS
        //---------------------------------------------------
        JLabel lblUsuario =
                new JLabel("Usuario:");

        JLabel lblPassword =
                new JLabel("Contraseña:");

        //---------------------------------------------------
        // POSICIONES
        //---------------------------------------------------
        lblTitulo.setBounds(
                240,
                40,
                250,
                30
        );

        lblUsuario.setBounds(
                170,
                130,
                100,
                30
        );

        txtUsuario.setBounds(
                280,
                130,
                180,
                30
        );

        lblPassword.setBounds(
                170,
                190,
                100,
                30
        );

        txtPassword.setBounds(
                280,
                190,
                180,
                30
        );

        btnIngresar.setBounds(
                280,
                260,
                140,
                40
        );

        //---------------------------------------------------
        // AGREGAR COMPONENTES
        //---------------------------------------------------
        panelLogin.add(lblTitulo);

        panelLogin.add(lblUsuario);

        panelLogin.add(txtUsuario);

        panelLogin.add(lblPassword);

        panelLogin.add(txtPassword);

        panelLogin.add(btnIngresar);

        //---------------------------------------------------
        // VERSION
        //---------------------------------------------------
        JLabel lblVersion =
                new JLabel(
                        "Version 1.0",
                        SwingConstants.CENTER
                );

        lblVersion.setFont(
                new Font(
                        "Calibri",
                        Font.PLAIN,
                        12
                )
        );

        lblVersion.setForeground(
                Color.GRAY
        );

        lblVersion.setBounds(
                0,
                420,
                700,
                20
        );

        panelLogin.add(lblVersion);

        //---------------------------------------------------
        // AGREGAR PANEL
        //---------------------------------------------------
        add(panelLogin);

        //---------------------------------------------------
        // EVENTO LOGIN
        //---------------------------------------------------
        btnIngresar.addActionListener(
                e -> validarLogin()
        );
    }

    //---------------------------------------------------
    // VALIDAR LOGIN
    //---------------------------------------------------
    private void validarLogin() {

        String usuario =
                txtUsuario.getText();

        String password =
                String.valueOf(
                        txtPassword.getPassword()
                );

        //---------------------------------------------------
        // DATOS CONEXION
        //---------------------------------------------------
        pruevaconexion p =
                new pruevaconexion();

        String url =
                p.urlBD();

        String user =
                p.usrBD();

        String pwd =
                p.pwdBD();

        //---------------------------------------------------
        // SQL
        //---------------------------------------------------
        String sql = """
        SELECT 
               u.idUsuario,
               u.nombre,
               u.usuario,
               r.nombre AS rol
        FROM usuario u
        INNER JOIN roles r
        ON u.idRol = r.idRol
        WHERE u.usuario = ?
        AND u.contraseña = ?
        AND u.estado = 'Activo'
        """;

        try {

            Class.forName(
                    "com.mysql.cj.jdbc.Driver"
            );

            Connection cn =
                    DriverManager.getConnection(
                            url,
                            user,
                            pwd
                    );

            PreparedStatement ps =
                    cn.prepareStatement(sql);

            ps.setString(
                    1,
                    usuario
            );

            ps.setString(
                    2,
                    password
            );

            ResultSet rs =
                    ps.executeQuery();

            //---------------------------------------------------
            // VALIDAR
            //---------------------------------------------------
            if (rs.next()) {

                //---------------------------------------------------
                // GUARDAR SESION
                //---------------------------------------------------
                Sesion.idUsuario =
                        rs.getInt("idUsuario");

                Sesion.nombre =
                        rs.getString("nombre");

                Sesion.usuario =
                        rs.getString("usuario");

                Sesion.rol =
                        rs.getString("rol");

                //---------------------------------------------------
                // VARIABLE ROL
                //---------------------------------------------------
                String rol =
                        Sesion.rol;

                JOptionPane.showMessageDialog(
                        null,
                        "Bienvenido "
                        + Sesion.nombre
                );

                mostrarMenu(rol);

            } else {

                JOptionPane.showMessageDialog(
                        null,
                        "Usuario o contraseña incorrectos"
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
    // MENU SEGUN ROL
    //---------------------------------------------------
    private void mostrarMenu(String rol) {

        getContentPane().removeAll();

        panelMenu =
                new JPanel();

        panelMenu.setBorder(
                BorderFactory.createEmptyBorder(
                        20,
                        20,
                        20,
                        20
                )
        );

        panelMenu.setLayout(
                new GridLayout(
                        10,
                        1,
                        10,
                        10
                )
        );

        //---------------------------------------------------
        // LABEL ROL
        //---------------------------------------------------
        JLabel lblRol =
                new JLabel(
                        "ROL: " + rol,
                        SwingConstants.CENTER
                );

        lblRol.setFont(
                new Font(
                        "Calibri",
                        Font.BOLD,
                        22
                )
        );

        add(lblRol, BorderLayout.NORTH);

        //---------------------------------------------------
        // ADMINISTRADOR
        //---------------------------------------------------
        if (
                rol.equalsIgnoreCase(
                        "Administrador"
                )
        ) {

            JButton btnRegistrarCliente =
                    new JButton(
                            "Registrar Cliente"
                    );

            JButton btnActualizarCliente =
                    new JButton(
                            "Actualizar Cliente"
                    );

            JButton btnBuscarCliente =
                    new JButton(
                            "Buscar Cliente"
                    );

            JButton btnRegistrarPedido =
                    new JButton(
                            "Registrar Pedido"
                    );

            JButton btnEstadoPedido =
                    new JButton(
                            "Estado Pedido"
                    );

            JButton btnRegistrarMenu =
                    new JButton(
                            "Registrar Menu"
                    );

            JButton btnVerMenu =
                    new JButton(
                            "Ver Menu"
                    );

            JButton btnUsuarios =
                    new JButton(
                            "Usuarios"
                    );

            JButton btnRoles =
                    new JButton(
                            "Roles"
                    );

            JButton btnRegistrarMesas =
                    new JButton(
                            "Registrar Mesas"
                    );

            JButton btnVerMesas =
                    new JButton(
                            "Ver Mesas"
                    );

            JButton btnHistorialPedidos =
                    new JButton(
                            "Historial Pedidos"
                    );

            //---------------------------------------------------
            // AGREGAR
            //---------------------------------------------------
            panelMenu.add(btnRegistrarCliente);

            panelMenu.add(btnActualizarCliente);

            panelMenu.add(btnBuscarCliente);

            panelMenu.add(btnRegistrarPedido);

            panelMenu.add(btnEstadoPedido);

            panelMenu.add(btnRegistrarMenu);

            panelMenu.add(btnVerMenu);

            panelMenu.add(btnUsuarios);

            panelMenu.add(btnRoles);

            panelMenu.add(btnRegistrarMesas);

            panelMenu.add(btnVerMesas);

            panelMenu.add(btnHistorialPedidos);

            //---------------------------------------------------
            // EVENTOS
            //---------------------------------------------------
            btnRegistrarCliente.addActionListener(
                    e -> new ClienteFormR()
            );

            btnActualizarCliente.addActionListener(
                    e -> new ClienteFormA()
            );

            btnBuscarCliente.addActionListener(
                    e -> new ClienteFormB()
            );

            btnRegistrarPedido.addActionListener(
                    e -> new PedidoFormR()
            );

            btnEstadoPedido.addActionListener(
                    e -> new PedidoEstadoFormC()
            );

            btnRegistrarMenu.addActionListener(
                    e -> new MenuFormR()
            );

            btnVerMenu.addActionListener(
                    e -> new MenuVerForm()
            );

            btnUsuarios.addActionListener(
                    e -> new UsuarioForm()
            );

            btnRoles.addActionListener(
                    e -> new RolesVerForm()
            );

            btnRegistrarMesas.addActionListener(
                    e -> new MesaForm()
            );

            btnVerMesas.addActionListener(
                    e -> new MesaVerForm()
            );

            btnHistorialPedidos.addActionListener(
                    e -> new HistorialPedidosForm()
            );
        }

        //---------------------------------------------------
        // MESERO Y CAJERO
        //---------------------------------------------------
        else if (
                rol.equalsIgnoreCase("Mesero")
                ||
                rol.equalsIgnoreCase("Cajero")
        ) {

            JButton btnRegistrarPedido =
                    new JButton(
                            "Registrar Pedido"
                    );

            JButton btnRegistrarCliente =
                    new JButton(
                            "Registrar Cliente"
                    );

            JButton btnBuscarCliente =
                    new JButton(
                            "Buscar Cliente"
                    );

            //---------------------------------------------------
            // AGREGAR
            //---------------------------------------------------
            panelMenu.add(btnRegistrarPedido);

            panelMenu.add(btnRegistrarCliente);

            panelMenu.add(btnBuscarCliente);

            //---------------------------------------------------
            // EVENTOS
            //---------------------------------------------------
            btnRegistrarPedido.addActionListener(
                    e -> new PedidoFormR()
            );

            btnRegistrarCliente.addActionListener(
                    e -> new ClienteFormR()
            );

            btnBuscarCliente.addActionListener(
                    e -> new ClienteFormB()
            );
        }

        //---------------------------------------------------
        // CLIENTE
        //---------------------------------------------------
        else if (
                rol.equalsIgnoreCase("Cliente")
        ) {

            JButton btnRegistrarPedido =
                    new JButton(
                            "Registrar Pedido"
                    );

            panelMenu.add(btnRegistrarPedido);

            //---------------------------------------------------
            // EVENTO
            //---------------------------------------------------
            btnRegistrarPedido.addActionListener(
                    e -> new PedidoFormR()
            );
        }

        //---------------------------------------------------
        // AGREGAR PANEL
        //---------------------------------------------------
        add(panelMenu, BorderLayout.CENTER);

        //---------------------------------------------------
        // VERSION
        //---------------------------------------------------
        JLabel lblVersion =
                new JLabel(
                        "Version 1.0",
                        SwingConstants.CENTER
                );

        lblVersion.setFont(
                new Font(
                        "Calibri",
                        Font.PLAIN,
                        12
                )
        );

        lblVersion.setForeground(
                Color.GRAY
        );

        add(lblVersion, BorderLayout.SOUTH);

        //---------------------------------------------------
        // ACTUALIZAR
        //---------------------------------------------------
        revalidate();

        repaint();
    }
}