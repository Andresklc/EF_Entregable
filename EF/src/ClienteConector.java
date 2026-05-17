import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.swing.JOptionPane;

public class ClienteConector {

    private Connection cn;

    public ClienteConector(Connection cn) {
        this.cn = cn;
    }

        public void insertar(Cliente cliente) {

        //---------------------------------------------------
        // VERIFICAR SI EL DNI YA EXISTE
        //---------------------------------------------------
        String verificar = """
            SELECT dni
            FROM cliente
            WHERE dni = ?
        """;

        //---------------------------------------------------
        // INSERTAR
        //---------------------------------------------------
        String sql = """
            INSERT INTO cliente
            (nombres, apellidos, dni, telefono, correo, fechaRegistro)
            VALUES (?, ?, ?, ?, ?, ?)
        """;

        try {

            //---------------------------------------------------
            // VALIDAR DNI
            //---------------------------------------------------
            PreparedStatement psVerificar =
                    cn.prepareStatement(verificar);

            psVerificar.setString(
                    1,
                    cliente.getDni()
            );

            ResultSet rs =
                    psVerificar.executeQuery();

            //---------------------------------------------------
            // SI EXISTE
            //---------------------------------------------------
            if (rs.next()) {

                JOptionPane.showMessageDialog(
                        null,
                        "El DNI ya esta registrado"
                );

                return;
            }

            //---------------------------------------------------
            // INSERTAR CLIENTE
            //---------------------------------------------------
            PreparedStatement ps =
                    cn.prepareStatement(sql);

            ps.setString(1, cliente.getNombres());

            ps.setString(2, cliente.getApellidos());

            ps.setString(3, cliente.getDni());

            ps.setString(4, cliente.getTelefono());

            ps.setString(5, cliente.getCorreo());

            ps.setDate(
                    6,
                    java.sql.Date.valueOf(
                            cliente.getFechaRegistro()
                    )
            );

            ps.executeUpdate();

            JOptionPane.showMessageDialog(
                    null,
                    "Cliente registrado"
            );

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    null,
                    e.getMessage()
            );
        }
    }
    //---------------------------------------------------
// BUSCAR CLIENTE
//---------------------------------------------------
public Cliente buscarCliente(String dni) {

    Cliente cliente = null;

    String sql = """
        SELECT *
        FROM cliente
        WHERE dni = ?
    """;

    try {

        PreparedStatement ps =
                cn.prepareStatement(sql);

        ps.setString(1, dni);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {

            cliente = new Cliente(
                    rs.getInt("idCliente"),
                    rs.getString("nombres"),
                    rs.getString("apellidos"),
                    rs.getString("dni"),
                    rs.getString("telefono"),
                    rs.getString("correo"),
                    rs.getDate("fechaRegistro")
                      .toLocalDate()
            );
        }

    } catch (Exception e) {

        System.out.println(e.getMessage());
    }

    return cliente;
}

//---------------------------------------------------
// ACTUALIZAR CLIENTE
//---------------------------------------------------
public boolean actualizarCliente(Cliente cliente) {

    String sql = """
        UPDATE cliente
        SET nombres = ?,
            apellidos = ?,
            telefono = ?,
            correo = ?
        WHERE dni = ?
    """;

    try {

        PreparedStatement ps =
                cn.prepareStatement(sql);

        ps.setString(1, cliente.getNombres());

        ps.setString(2, cliente.getApellidos());

        ps.setString(3, cliente.getTelefono());

        ps.setString(4, cliente.getCorreo());

        ps.setString(5, cliente.getDni());

        int filas = ps.executeUpdate();

        return filas > 0;

    } catch (Exception e) {

        System.out.println(e.getMessage());
    }

    return false;
}
}