import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class HistorialPedidosForm extends JFrame {

    //---------------------------------------------------
    // COMPONENTES
    //---------------------------------------------------
    private JTextField txtCliente =
            new JTextField();

    private JButton btnBuscar =
            new JButton("Buscar");

    //---------------------------------------------------
    // TABLA
    //---------------------------------------------------
    private JTable tabla =
            new JTable();

    private DefaultTableModel modelo =
            new DefaultTableModel();

    //---------------------------------------------------
    // LABEL
    //---------------------------------------------------
    private JLabel lblEstado =
            new JLabel("Listo");

    //---------------------------------------------------
    // CONSTRUCTOR
    //---------------------------------------------------
    public HistorialPedidosForm() {

        setTitle("Historial de Pedidos");

        setSize(950,500);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        setLayout(new BorderLayout());

        //---------------------------------------------------
        // TITULO
        //---------------------------------------------------
        JLabel lblTitulo = new JLabel(
                "HISTORIAL DE PEDIDOS",
                SwingConstants.CENTER
        );

        lblTitulo.setFont(
                new Font(
                        "Calibri",
                        Font.BOLD,
                        24
                )
        );

        lblTitulo.setOpaque(true);

        lblTitulo.setBackground(
                new Color(6,90,130)
        );

        lblTitulo.setForeground(Color.WHITE);

        lblTitulo.setPreferredSize(
                new Dimension(0,55)
        );

        add(lblTitulo, BorderLayout.NORTH);

        //---------------------------------------------------
        // PANEL BUSQUEDA
        //---------------------------------------------------
        JPanel panelBusqueda =
                new JPanel(
                        new GridLayout(1,3,10,10)
                );

        panelBusqueda.setBorder(
                BorderFactory.createEmptyBorder(
                        15,
                        15,
                        15,
                        15
                )
        );

        panelBusqueda.add(
                new JLabel("Nombre Cliente:")
        );

        panelBusqueda.add(txtCliente);

        panelBusqueda.add(btnBuscar);

        add(panelBusqueda, BorderLayout.SOUTH);

        //---------------------------------------------------
        // TABLA
        //---------------------------------------------------
        modelo.addColumn("ID Pedido");

        modelo.addColumn("Cliente");

        modelo.addColumn("Documento");

        modelo.addColumn("Fecha");

        modelo.addColumn("Tipo Orden");

        modelo.addColumn("Tipo Pago");

        modelo.addColumn("Estado");

        modelo.addColumn("Total");

        tabla.setModel(modelo);

        JScrollPane scroll =
                new JScrollPane(tabla);

        add(scroll, BorderLayout.CENTER);

        //---------------------------------------------------
        // LABEL ESTADO
        //---------------------------------------------------
        lblEstado.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        add(lblEstado, BorderLayout.WEST);

        //---------------------------------------------------
        // EVENTOS
        //---------------------------------------------------
        btnBuscar.addActionListener(
                e -> buscarPedidos()
        );

        //---------------------------------------------------
        // MOSTRAR
        //---------------------------------------------------
        setVisible(true);
    }

    //---------------------------------------------------
    // BUSCAR PEDIDOS
    //---------------------------------------------------
    private void buscarPedidos() {

        try {

            //---------------------------------------------------
            // LIMPIAR TABLA
            //---------------------------------------------------
            modelo.setRowCount(0);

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
            // SQL
            //---------------------------------------------------
            String sql = """
                SELECT
                    p.idPedido,
                    c.nombres,
                    p.tipoDocumento,
                    p.fechaVenta,
                    p.tipoOrden,
                    p.tipoPago,
                    p.estado,
                    p.total
                FROM pedido p
                INNER JOIN cliente c
                ON p.idCliente = c.idCliente
                WHERE c.nombres LIKE ?
            """;

            PreparedStatement ps =
                    cn.prepareStatement(sql);

            ps.setString(
                    1,
                    "%" + txtCliente.getText() + "%"
            );

            ResultSet rs =
                    ps.executeQuery();

            //---------------------------------------------------
            // RECORRER
            //---------------------------------------------------
            boolean encontrado = false;

            while (rs.next()) {

                encontrado = true;

                modelo.addRow(
                        new Object[]{

                                rs.getInt("idPedido"),

                                rs.getString("nombres"),

                                rs.getString("tipoDocumento"),

                                rs.getTimestamp("fechaVenta"),

                                rs.getString("tipoOrden"),

                                rs.getString("tipoPago"),

                                rs.getString("estado"),

                                rs.getDouble("total")
                        }
                );
            }

            //---------------------------------------------------
            // MENSAJE
            //---------------------------------------------------
            if (encontrado) {

                lblEstado.setText(
                        "Pedidos encontrados"
                );

            } else {

                lblEstado.setText(
                        "No existen pedidos"
                );

                JOptionPane.showMessageDialog(
                        null,
                        "No se encontraron pedidos"
                );
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    null,
                    e.getMessage()
            );
        }
    }
}