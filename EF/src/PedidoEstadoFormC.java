import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class PedidoEstadoFormC extends JFrame {

    //---------------------------------------------------
    // COMPONENTES
    //---------------------------------------------------
    private JTextField txtIdPedido =
            new JTextField();

    private JComboBox<String> cbEstado =
            new JComboBox<>();

    //---------------------------------------------------
    // BOTONES
    //---------------------------------------------------
    private JButton btnActualizar =
            new JButton("Actualizar Estado");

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
    public PedidoEstadoFormC() {

        setTitle("Cambiar Estado Pedido");

        setSize(500,320);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        setLayout(new BorderLayout());

        //---------------------------------------------------
        // TITULO
        //---------------------------------------------------
        JLabel lblTitulo = new JLabel(
                "ACTUALIZAR ESTADO PEDIDO",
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
        JPanel panelCentro =
                new JPanel();

        panelCentro.setBorder(
                BorderFactory.createEmptyBorder(
                        20,
                        20,
                        20,
                        20
                )
        );

        panelCentro.setLayout(
                new GridLayout(2,2,10,15)
        );

        //---------------------------------------------------
        // COMBO ESTADOS
        //---------------------------------------------------
        cbEstado.addItem("Pendiente");

        cbEstado.addItem("Preparando");

        cbEstado.addItem("Entregado");

        cbEstado.addItem("Pagado");

        cbEstado.addItem("Cancelado");

        //---------------------------------------------------
        // CAMPOS
        //---------------------------------------------------
        panelCentro.add(
                new JLabel("ID Pedido:")
        );

        panelCentro.add(txtIdPedido);

        panelCentro.add(
                new JLabel("Nuevo Estado:")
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

        panelBotones.add(btnActualizar);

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
        btnActualizar.addActionListener(
                e -> actualizarEstado()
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
    // ACTUALIZAR ESTADO
    //---------------------------------------------------
    private void actualizarEstado() {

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
            // SQL
            //---------------------------------------------------
            String sql = """
                UPDATE pedido
                SET estado = ?
                WHERE idPedido = ?
            """;

            PreparedStatement ps =
                    cn.prepareStatement(sql);

            ps.setString(
                    1,
                    cbEstado.getSelectedItem()
                            .toString()
            );

            ps.setInt(
                    2,
                    Integer.parseInt(
                            txtIdPedido.getText()
                    )
            );

            //---------------------------------------------------
            // EJECUTAR
            //---------------------------------------------------
            int filas =
                    ps.executeUpdate();

            //---------------------------------------------------
            // VALIDAR
            //---------------------------------------------------
            if (filas > 0) {

                lblEstado.setText(
                        "Estado actualizado"
                );

                JOptionPane.showMessageDialog(
                        null,
                        "Pedido actualizado"
                );

                limpiar();

            } else {

                JOptionPane.showMessageDialog(
                        null,
                        "Pedido no encontrado"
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

        txtIdPedido.setText("");

        cbEstado.setSelectedIndex(0);

        lblEstado.setText("Listo");
    }
}