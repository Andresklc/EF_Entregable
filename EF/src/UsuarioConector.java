import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;

public class UsuarioConector {

    //---------------------------------------------------
    // CONEXION
    //---------------------------------------------------
    private Connection cn;

    //---------------------------------------------------
    // CONSTRUCTOR
    //---------------------------------------------------
    public UsuarioConector(Connection cn) {

        this.cn = cn;
    }

    //---------------------------------------------------
    // INSERTAR USUARIO
    //---------------------------------------------------
    public void insertar(Usuario usuario) {

        //---------------------------------------------------
        // VALIDAR USUARIO
        //---------------------------------------------------
        String verificar = """
            SELECT usuario
            FROM usuario
            WHERE usuario = ?
        """;

        //---------------------------------------------------
        // INSERTAR
        //---------------------------------------------------
        String sql = """
            INSERT INTO usuario
            (
                nombre,
                usuario,
                contraseña,
                estado,
                idRol
            )
            VALUES (?, ?, ?, ?, ?)
        """;

        try {

            PreparedStatement psVerificar =
                    cn.prepareStatement(verificar);

            psVerificar.setString(
                    1,
                    usuario.getUsuario()
            );

            ResultSet rs =
                    psVerificar.executeQuery();

            if (rs.next()) {

                JOptionPane.showMessageDialog(
                        null,
                        "El usuario ya existe"
                );

                return;
            }

            PreparedStatement ps =
                    cn.prepareStatement(sql);

            ps.setString(
                    1,
                    usuario.getNombre()
            );

            ps.setString(
                    2,
                    usuario.getUsuario()
            );

            ps.setString(
                    3,
                    usuario.getContraseña()
            );

            ps.setString(
                    4,
                    usuario.getEstado()
            );

            ps.setInt(
                    5,
                    usuario.getRol().getIdRol()
            );

            ps.executeUpdate();

            JOptionPane.showMessageDialog(
                    null,
                    "Usuario registrado"
            );

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    null,
                    e.getMessage()
            );
        }
    }
}