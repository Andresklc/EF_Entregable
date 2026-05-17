import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.DriverManager;

public class PedidoFormR extends JFrame {

    //---------------------------------------------------
    // COMPONENTES PEDIDO
    //---------------------------------------------------
    private JComboBox<String> cbTipoDocumento =
            new JComboBox<>();

    private JTextField txtNumDoc =
            new JTextField();

    //---------------------------------------------------
    // DNI CLIENTE
    //---------------------------------------------------
    private JTextField txtDniCliente =
            new JTextField();

    private JComboBox<String> cbTipoOrden =
            new JComboBox<>();

    private JComboBox<String> cbTipoPago =
            new JComboBox<>();

    //---------------------------------------------------
    // COMPONENTES DETALLE
    //---------------------------------------------------
    private JTextField txtIdMenu =
            new JTextField();

    private JTextField txtCantidad =
            new JTextField();

    private JTextField txtPrecioTotal =
            new JTextField("0.0");

    //---------------------------------------------------
    // BOTONES
    //---------------------------------------------------
    private JButton btnAgregarDetalle =
            new JButton("Agregar Detalle");

    private JButton btnGuardar =
            new JButton("Guardar Pedido");

    private JButton btnLimpiar =
            new JButton("Limpiar");

    //---------------------------------------------------
    // AREA
    //---------------------------------------------------
    private JTextArea areaDetalles =
            new JTextArea();

    //---------------------------------------------------
    // COMBO MESA
    //---------------------------------------------------
    private JComboBox<String> cbMesa =
            new JComboBox<>();

    //---------------------------------------------------
    // PEDIDO
    //---------------------------------------------------
    private Pedido pedido =
            new Pedido();

    //---------------------------------------------------
    // CONSTRUCTOR
    //---------------------------------------------------
    public PedidoFormR() {

        setTitle("Registrar Pedido");

        setSize(850,700);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        setLayout(new BorderLayout(10,10));

        //---------------------------------------------------
        // TITULO
        //---------------------------------------------------
        JLabel lblTitulo = new JLabel(
                "REGISTRO PEDIDO",
                SwingConstants.CENTER
        );

        lblTitulo.setFont(
                new Font(
                        "Calibri",
                        Font.BOLD,
                        26
                )
        );

        lblTitulo.setOpaque(true);

        lblTitulo.setBackground(
                new Color(6,90,130)
        );

        lblTitulo.setForeground(Color.WHITE);

        lblTitulo.setPreferredSize(
                new Dimension(0,60)
        );

        add(lblTitulo, BorderLayout.NORTH);

        //---------------------------------------------------
        // BLOQUEAR TOTAL
        //---------------------------------------------------
        txtPrecioTotal.setEditable(false);

        //---------------------------------------------------
        // COMBOS
        //---------------------------------------------------
        cbTipoDocumento.addItem("Boleta");
        cbTipoDocumento.addItem("Factura");

        cbTipoOrden.addItem("Para comer aqui");
        cbTipoOrden.addItem("Para llevar");

        cbTipoPago.addItem("Efectivo");
        cbTipoPago.addItem("Tarjeta");
        cbTipoPago.addItem("Yape");

        //---------------------------------------------------
        // CARGAR MESAS
        //---------------------------------------------------
        cargarMesas();

        //---------------------------------------------------
        // PANEL PRINCIPAL
        //---------------------------------------------------
        JPanel panelPrincipal =
                new JPanel();

        panelPrincipal.setLayout(
                new BorderLayout(15,15)
        );

        panelPrincipal.setBorder(
                BorderFactory.createEmptyBorder(
                        15,
                        20,
                        15,
                        20
                )
        );

        //---------------------------------------------------
        // PANEL FORMULARIO
        //---------------------------------------------------
        JPanel panelFormulario =
                new JPanel();

        panelFormulario.setLayout(
                new GridLayout(
                        6,
                        4,
                        15,
                        15
                )
        );

        //---------------------------------------------------
        // FILA 1
        //---------------------------------------------------
        panelFormulario.add(
                new JLabel("Usuario:")
        );

        panelFormulario.add(
                new JLabel(Sesion.nombre)
        );

        panelFormulario.add(
                new JLabel("Tipo Documento:")
        );

        panelFormulario.add(cbTipoDocumento);

        //---------------------------------------------------
        // FILA 2
        //---------------------------------------------------
        panelFormulario.add(
                new JLabel("DNI Cliente:")
        );

        panelFormulario.add(txtDniCliente);

        panelFormulario.add(
                new JLabel("Numero Documento:")
        );

        panelFormulario.add(txtNumDoc);

        //---------------------------------------------------
        // FILA 3
        //---------------------------------------------------
        panelFormulario.add(
                new JLabel("Tipo Orden:")
        );

        panelFormulario.add(cbTipoOrden);

        panelFormulario.add(
                new JLabel("Tipo Pago:")
        );

        panelFormulario.add(cbTipoPago);

        //---------------------------------------------------
        // FILA 4
        //---------------------------------------------------
        panelFormulario.add(
                new JLabel("Mesa:")
        );

        panelFormulario.add(cbMesa);

        panelFormulario.add(
                new JLabel("ID Menu:")
        );

        panelFormulario.add(txtIdMenu);

        //---------------------------------------------------
        // FILA 5
        //---------------------------------------------------
        panelFormulario.add(
                new JLabel("Cantidad:")
        );

        panelFormulario.add(txtCantidad);

        panelFormulario.add(
                new JLabel("Precio Total:")
        );

        panelFormulario.add(txtPrecioTotal);

        //---------------------------------------------------
        // PANEL BOTONES
        //---------------------------------------------------
        JPanel panelBotones =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.CENTER,
                                20,
                                10
                        )
                );

        panelBotones.add(btnAgregarDetalle);

        panelBotones.add(btnGuardar);

        panelBotones.add(btnLimpiar);

        //---------------------------------------------------
        // AGREGAR FORMULARIO
        //---------------------------------------------------
        panelPrincipal.add(
                panelFormulario,
                BorderLayout.NORTH
        );

        panelPrincipal.add(
                panelBotones,
                BorderLayout.CENTER
        );

        add(panelPrincipal, BorderLayout.CENTER);

        //---------------------------------------------------
        // AREA DETALLES
        //---------------------------------------------------
        areaDetalles.setEditable(false);

        areaDetalles.setFont(
                new Font(
                        "Consolas",
                        Font.PLAIN,
                        15
                )
        );

        areaDetalles.setBorder(
                BorderFactory.createTitledBorder(
                        "DETALLES DEL PEDIDO"
                )
        );

        JScrollPane scroll =
                new JScrollPane(areaDetalles);

        scroll.setPreferredSize(
                new Dimension(
                        0,
                        250
                )
        );

        add(scroll, BorderLayout.SOUTH);

        //---------------------------------------------------
        // EVENTOS
        //---------------------------------------------------
        btnAgregarDetalle.addActionListener(
                e -> agregarDetalle()
        );

        btnGuardar.addActionListener(
                e -> guardarPedido()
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
    // CARGAR MESAS
    //---------------------------------------------------
    private void cargarMesas() {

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
                SELECT idMesa, numero
                FROM mesa
            """;

            java.sql.PreparedStatement ps =
                    cn.prepareStatement(sql);

            java.sql.ResultSet rs =
                    ps.executeQuery();

            while (rs.next()) {

                cbMesa.addItem(
                        rs.getInt("idMesa")
                        + " - Mesa "
                        + rs.getString("numero")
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
    // AGREGAR DETALLE
    //---------------------------------------------------
    private void agregarDetalle() {

        try {

            int idMenu =
                    Integer.parseInt(
                            txtIdMenu.getText()
                    );

            int cantidad =
                    Integer.parseInt(
                            txtCantidad.getText()
                    );

            //---------------------------------------------------
            // BUSCAR PRECIO MENU
            //---------------------------------------------------
            pruevaconexion p =
                    new pruevaconexion();

            Connection cn =
                    DriverManager.getConnection(
                            p.urlBD(),
                            p.usrBD(),
                            p.pwdBD()
                    );

            String sql = """
                SELECT precio
                FROM menu
                WHERE idMenu = ?
            """;

            java.sql.PreparedStatement ps =
                    cn.prepareStatement(sql);

            ps.setInt(1,idMenu);

            java.sql.ResultSet rs =
                    ps.executeQuery();

            double precio = 0;

            if(rs.next()){

                precio = rs.getDouble("precio");

            } else {

                JOptionPane.showMessageDialog(
                        null,
                        "Menu no encontrado"
                );

                return;
            }

            //---------------------------------------------------
            // MENU
            //---------------------------------------------------
            Menu menu = new Menu();

            menu.setIdMenu(idMenu);

            //---------------------------------------------------
            // DETALLE
            //---------------------------------------------------
            DetallePedido detalle =
                    new DetallePedido(
                            0,
                            cantidad,
                            precio
                    );

            detalle.setMenu(menu);

            //---------------------------------------------------
            // AGREGAR AL PEDIDO
            //---------------------------------------------------
            pedido.agregarDetalle(detalle);

            //---------------------------------------------------
            // TOTAL
            //---------------------------------------------------
            txtPrecioTotal.setText(
                    String.valueOf(
                            pedido.calcularTotal()
                    )
            );

            //---------------------------------------------------
            // MOSTRAR
            //---------------------------------------------------
            areaDetalles.append(
                    "Menu: "
                    + idMenu
                    + " | Cantidad: "
                    + cantidad
                    + " | Subtotal: "
                    + detalle.getSubtotal()
                    + "\n"
            );

            //---------------------------------------------------
            // LIMPIAR
            //---------------------------------------------------
            txtIdMenu.setText("");

            txtCantidad.setText("");

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    null,
                    e.getMessage()
            );
        }
    }

    //---------------------------------------------------
    // GUARDAR PEDIDO
    //---------------------------------------------------
    private void guardarPedido() {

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
            // BUSCAR CLIENTE POR DNI
            //---------------------------------------------------
            int idCliente = 0;

            String sqlCliente = """
                SELECT idCliente
                FROM cliente
                WHERE dni = ?
            """;

            java.sql.PreparedStatement psCliente =
                    cn.prepareStatement(sqlCliente);

            psCliente.setString(
                    1,
                    txtDniCliente.getText()
            );

            java.sql.ResultSet rsCliente =
                    psCliente.executeQuery();

            if(rsCliente.next()){

                idCliente =
                        rsCliente.getInt("idCliente");

            } else {

                JOptionPane.showMessageDialog(
                        null,
                        "Cliente no encontrado"
                );

                return;
            }

            //---------------------------------------------------
            // INSERT PEDIDO
            //---------------------------------------------------
            String sqlPedido = """
                INSERT INTO pedido
                (
                    tipoDocumento,
                    numDoc,
                    fechaVenta,
                    tipoOrden,
                    tipoPago,
                    total,
                    estado,
                    idMesa,
                    idCliente,
                    idUsuario
                )
                VALUES (?, ?, NOW(), ?, ?, ?, ?, ?, ?, ?)
            """;

            java.sql.PreparedStatement psPedido =
                    cn.prepareStatement(
                            sqlPedido,
                            java.sql.Statement.RETURN_GENERATED_KEYS
                    );

            psPedido.setString(
                    1,
                    cbTipoDocumento
                            .getSelectedItem()
                            .toString()
            );

            psPedido.setString(
                    2,
                    txtNumDoc.getText()
            );

            psPedido.setString(
                    3,
                    cbTipoOrden
                            .getSelectedItem()
                            .toString()
            );

            psPedido.setString(
                    4,
                    cbTipoPago
                            .getSelectedItem()
                            .toString()
            );

            psPedido.setDouble(
                    5,
                    pedido.calcularTotal()
            );

            psPedido.setString(
                    6,
                    "Pagado"
            );

            //---------------------------------------------------
            // ID MESA
            //---------------------------------------------------
            String mesa =
                    cbMesa.getSelectedItem()
                            .toString();

            int idMesa =
                    Integer.parseInt(
                            mesa.split("-")[0].trim()
                    );

            psPedido.setInt(
                    7,
                    idMesa
            );

            //---------------------------------------------------
            // ID CLIENTE
            //---------------------------------------------------
            psPedido.setInt(
                    8,
                    idCliente
            );

            //---------------------------------------------------
            // ID USUARIO
            //---------------------------------------------------
            psPedido.setInt(
                    9,
                    Sesion.idUsuario
            );

            psPedido.executeUpdate();

            //---------------------------------------------------
            // OBTENER ID PEDIDO
            //---------------------------------------------------
            java.sql.ResultSet rs =
                    psPedido.getGeneratedKeys();

            int idPedido = 0;

            if(rs.next()){

                idPedido = rs.getInt(1);
            }

            //---------------------------------------------------
            // INSERTAR DETALLES
            //---------------------------------------------------
            for(
                    DetallePedido detalle
                    :
                    pedido.getListaDetalles()
            ){

                String sqlDetalle = """
                    INSERT INTO detallepedido
                    (
                        cantidad,
                        precioUnitario,
                        subtotal,
                        idPedido,
                        idMenu
                    )
                    VALUES (?, ?, ?, ?, ?)
                """;

                java.sql.PreparedStatement psDetalle =
                        cn.prepareStatement(
                                sqlDetalle
                        );

                psDetalle.setInt(
                        1,
                        detalle.getCantidad()
                );

                psDetalle.setDouble(
                        2,
                        detalle.getPrecioUnitario()
                );

                psDetalle.setDouble(
                        3,
                        detalle.getSubtotal()
                );

                psDetalle.setInt(
                        4,
                        idPedido
                );

                psDetalle.setInt(
                        5,
                        detalle.getMenu()
                                .getIdMenu()
                );

                psDetalle.executeUpdate();
            }

            //---------------------------------------------------
            // MENSAJE
            //---------------------------------------------------
            JOptionPane.showMessageDialog(
                    null,
                    "Pedido registrado correctamente"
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

        txtNumDoc.setText("");

        txtDniCliente.setText("");

        txtIdMenu.setText("");

        txtCantidad.setText("");

        txtPrecioTotal.setText("0.0");

        areaDetalles.setText("");

        pedido = new Pedido();
    }
}