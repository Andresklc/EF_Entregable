import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class MesaVerForm extends JFrame {

    //---------------------------------------------------
    // COMPONENTES
    //---------------------------------------------------
    private JComboBox<String> cbMesas =
            new JComboBox<>();

    private JTable tabla =
            new JTable();

    private DefaultTableModel modelo =
            new DefaultTableModel();

    //---------------------------------------------------
    // CONSTRUCTOR
    //---------------------------------------------------
    public MesaVerForm() {

        setTitle("Ver Mesas");

        setSize(700,450);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        setLayout(new BorderLayout());

        //---------------------------------------------------
        // TITULO
        //---------------------------------------------------
        JLabel lblTitulo = new JLabel(
                "MESAS REGISTRADAS",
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
        // COMBOBOX
        //---------------------------------------------------
        cbMesas.setEnabled(false);

        JPanel panelSuperior =
                new JPanel(new BorderLayout());

        panelSuperior.setBorder(
                BorderFactory.createTitledBorder(
                        "Mesas"
                )
        );

        panelSuperior.add(
                cbMesas,
                BorderLayout.CENTER
        );

        add(panelSuperior, BorderLayout.SOUTH);

        //---------------------------------------------------
        // TABLA
        //---------------------------------------------------
        modelo.addColumn("ID");

        modelo.addColumn("Numero");

        modelo.addColumn("Capacidad");

        modelo.addColumn("Estado");

        tabla.setModel(modelo);

        JScrollPane scroll =
                new JScrollPane(tabla);

        add(scroll, BorderLayout.CENTER);

        //---------------------------------------------------
        // CARGAR DATOS
        //---------------------------------------------------
        cargarMesas();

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
                SELECT *
                FROM mesa
            """;

            PreparedStatement ps =
                    cn.prepareStatement(sql);

            ResultSet rs =
                    ps.executeQuery();

            //---------------------------------------------------
            // LIMPIAR
            //---------------------------------------------------
            modelo.setRowCount(0);

            cbMesas.removeAllItems();

            //---------------------------------------------------
            // RECORRER
            //---------------------------------------------------
            while (rs.next()) {

                //---------------------------------------------------
                // COMBOBOX
                //---------------------------------------------------
                cbMesas.addItem(
                        rs.getString("numero")
                );

                //---------------------------------------------------
                // TABLA
                //---------------------------------------------------
                modelo.addRow(
                        new Object[]{
                                rs.getInt("idMesa"),
                                rs.getString("numero"),
                                rs.getString("capacidad"),
                                rs.getString("estado")
                        }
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