import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class RolesVerForm extends JFrame {

    //---------------------------------------------------
    // COMPONENTES
    //---------------------------------------------------
    private JTable tabla =
            new JTable();

    private DefaultTableModel modelo =
            new DefaultTableModel();

    //---------------------------------------------------
    // CONSTRUCTOR
    //---------------------------------------------------
    public RolesVerForm() {

        setTitle("Ver Roles");

        setSize(600,400);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        setLayout(new BorderLayout());

        //---------------------------------------------------
        // TITULO
        //---------------------------------------------------
        JLabel lblTitulo = new JLabel(
                "ROLES REGISTRADOS",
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
        // TABLA
        //---------------------------------------------------
        modelo.addColumn("ID");

        modelo.addColumn("Nombre");

        modelo.addColumn("Descripcion");

        tabla.setModel(modelo);

        JScrollPane scroll =
                new JScrollPane(tabla);

        add(scroll, BorderLayout.CENTER);

        //---------------------------------------------------
        // CARGAR DATOS
        //---------------------------------------------------
        cargarRoles();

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
                SELECT *
                FROM roles
            """;

            PreparedStatement ps =
                    cn.prepareStatement(sql);

            ResultSet rs =
                    ps.executeQuery();

            modelo.setRowCount(0);

            while (rs.next()) {

                modelo.addRow(
                        new Object[]{
                                rs.getInt("idRol"),
                                rs.getString("nombre"),
                                rs.getString("descripcion")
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