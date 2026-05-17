import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class MenuVerForm extends JFrame {

    //---------------------------------------------------
    // COMPONENTES
    //---------------------------------------------------
    private JComboBox<String> cbProductos =
            new JComboBox<>();

    private JTable tabla =
            new JTable();

    private DefaultTableModel modelo =
            new DefaultTableModel();

    //---------------------------------------------------
    // CONSTRUCTOR
    //---------------------------------------------------
    public MenuVerForm() {

        setTitle("Ver Productos");

        setSize(850,500);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        setLayout(new BorderLayout());

        //---------------------------------------------------
        // TITULO
        //---------------------------------------------------
        JLabel lblTitulo = new JLabel(
                "PRODUCTOS REGISTRADOS",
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
        cbProductos.setEnabled(false);

        JPanel panelSuperior =
                new JPanel(new BorderLayout());

        panelSuperior.setBorder(
                BorderFactory.createTitledBorder(
                        "Productos"
                )
        );

        panelSuperior.add(
                cbProductos,
                BorderLayout.CENTER
        );

        add(panelSuperior, BorderLayout.SOUTH);

        //---------------------------------------------------
        // TABLA
        //---------------------------------------------------
        modelo.addColumn("ID");

        modelo.addColumn("Nombre");

        modelo.addColumn("Categoria");

        modelo.addColumn("Descripcion");

        modelo.addColumn("Precio");

        modelo.addColumn("Stock");

        modelo.addColumn("Estado");

        tabla.setModel(modelo);

        JScrollPane scroll =
                new JScrollPane(tabla);

        add(scroll, BorderLayout.CENTER);

        //---------------------------------------------------
        // CARGAR DATOS
        //---------------------------------------------------
        cargarProductos();

        //---------------------------------------------------
        // MOSTRAR
        //---------------------------------------------------
        setVisible(true);
    }

    //---------------------------------------------------
    // CARGAR PRODUCTOS
    //---------------------------------------------------
    private void cargarProductos() {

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
                FROM menu
            """;

            PreparedStatement ps =
                    cn.prepareStatement(sql);

            ResultSet rs =
                    ps.executeQuery();

            //---------------------------------------------------
            // LIMPIAR
            //---------------------------------------------------
            modelo.setRowCount(0);

            cbProductos.removeAllItems();

            //---------------------------------------------------
            // RECORRER
            //---------------------------------------------------
            while (rs.next()) {

                //---------------------------------------------------
                // COMBOBOX
                //---------------------------------------------------
                cbProductos.addItem(
                        rs.getString("nombre")
                );

                //---------------------------------------------------
                // TABLA
                //---------------------------------------------------
                modelo.addRow(
                        new Object[]{
                                rs.getInt("idMenu"),
                                rs.getString("nombre"),
                                rs.getString("categoria"),
                                rs.getString("descripcion"),
                                rs.getDouble("precio"),
                                rs.getInt("stock"),
                                rs.getBoolean("estado")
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