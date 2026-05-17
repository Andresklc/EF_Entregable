import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;

public class MesaConector {

    //---------------------------------------------------
    // CONEXION
    //---------------------------------------------------
    private Connection cn;

    //---------------------------------------------------
    // CONSTRUCTOR
    //---------------------------------------------------
    public MesaConector(Connection cn) {

        this.cn = cn;
    }

    //---------------------------------------------------
    // INSERTAR MESA
    //---------------------------------------------------
    public void insertar(Mesa mesa) {

        //---------------------------------------------------
        // VALIDAR NUMERO
        //---------------------------------------------------
        String verificar = """
            SELECT numero
            FROM mesa
            WHERE numero = ?
        """;

        //---------------------------------------------------
        // INSERTAR
        //---------------------------------------------------
        String sql = """
            INSERT INTO mesa
            (
                numero,
                capacidad,
                estado
            )
            VALUES (?, ?, ?)
        """;

        try {

            PreparedStatement psVerificar =
                    cn.prepareStatement(verificar);

            psVerificar.setString(
                    1,
                    mesa.getNumero()
            );

            ResultSet rs =
                    psVerificar.executeQuery();

            if (rs.next()) {

                JOptionPane.showMessageDialog(
                        null,
                        "La mesa ya existe"
                );

                return;
            }

            PreparedStatement ps =
                    cn.prepareStatement(sql);

            ps.setString(
                    1,
                    mesa.getNumero()
            );

            ps.setString(
                    2,
                    mesa.getCapacidad()
            );

            ps.setString(
                    3,
                    mesa.getEstado()
            );

            ps.executeUpdate();

            JOptionPane.showMessageDialog(
                    null,
                    "Mesa registrada"
            );

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    null,
                    e.getMessage()
            );
        }
    }

    //---------------------------------------------------
    // CARGAR MESAS EN COMBOBOX
    //---------------------------------------------------
    public void cargarMesas(
            JComboBox<String> combo
    ) {

        String sql = """
            SELECT numero
            FROM mesa
            WHERE estado = 'Disponible'
        """;

        try {

            PreparedStatement ps =
                    cn.prepareStatement(sql);

            ResultSet rs =
                    ps.executeQuery();

            combo.removeAllItems();

            while (rs.next()) {

                combo.addItem(
                        rs.getString("numero")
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