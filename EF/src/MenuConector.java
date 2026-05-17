import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;

public class MenuConector {

    //---------------------------------------------------
    // CONEXION
    //---------------------------------------------------
    private Connection cn;

    //---------------------------------------------------
    // CONSTRUCTOR
    //---------------------------------------------------
    public MenuConector(Connection cn) {

        this.cn = cn;
    }

    //---------------------------------------------------
    // INSERTAR MENU
    //---------------------------------------------------
    public void insertar(Menu menu) {

        //---------------------------------------------------
        // VALIDAR NOMBRE
        //---------------------------------------------------
        String verificar = """
            SELECT nombre
            FROM menu
            WHERE nombre = ?
        """;

        //---------------------------------------------------
        // INSERTAR
        //---------------------------------------------------
        String sql = """
            INSERT INTO menu
            (
                nombre,
                categoria,
                descripcion,
                precio,
                stock,
                estado
            )
            VALUES (?, ?, ?, ?, ?, ?)
        """;

        try {

            //---------------------------------------------------
            // VERIFICAR SI EXISTE
            //---------------------------------------------------
            PreparedStatement psVerificar =
                    cn.prepareStatement(verificar);

            psVerificar.setString(
                    1,
                    menu.getNombre()
            );

            ResultSet rs =
                    psVerificar.executeQuery();

            if (rs.next()) {

                JOptionPane.showMessageDialog(
                        null,
                        "El producto ya existe"
                );

                return;
            }

            //---------------------------------------------------
            // INSERTAR MENU
            //---------------------------------------------------
            PreparedStatement ps =
                    cn.prepareStatement(sql);

            ps.setString(
                    1,
                    menu.getNombre()
            );

            ps.setString(
                    2,
                    menu.getCategoria()
            );

            ps.setString(
                    3,
                    menu.getDescripcion()
            );

            ps.setDouble(
                    4,
                    menu.getPrecio()
            );

            ps.setInt(
                    5,
                    menu.getStock()
            );

            ps.setBoolean(
                    6,
                    menu.isEstado()
            );

            ps.executeUpdate();

            JOptionPane.showMessageDialog(
                    null,
                    "Producto registrado"
            );

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    null,
                    e.getMessage()
            );
        }
    }
}