import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;

public class PedidoConector {

    //---------------------------------------------------
    // CONEXION
    //---------------------------------------------------
    private Connection cn;

    //---------------------------------------------------
    // CONSTRUCTOR
    //---------------------------------------------------
    public PedidoConector(Connection cn) {

        this.cn = cn;
    }

    //---------------------------------------------------
    // INSERTAR PEDIDO + DETALLES
    //---------------------------------------------------
    public void insertar(Pedido pedido) {

        //---------------------------------------------------
        // SQL PEDIDO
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
                estado
            )
            VALUES (?, ?, ?, ?, ?, ?, ?)
        """;

        //---------------------------------------------------
        // SQL DETALLE
        //---------------------------------------------------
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

        try {

            //---------------------------------------------------
            // INSERTAR PEDIDO
            //---------------------------------------------------
            PreparedStatement psPedido =
                    cn.prepareStatement(
                            sqlPedido,
                            PreparedStatement.RETURN_GENERATED_KEYS
                    );

            psPedido.setString(
                    1,
                    pedido.getTipoDocumento()
            );

            psPedido.setString(
                    2,
                    pedido.getNumDoc()
            );

            psPedido.setTimestamp(
                    3,
                    java.sql.Timestamp.valueOf(
                            pedido.getFechaVenta()
                    )
            );

            psPedido.setString(
                    4,
                    pedido.getTipoOrden()
            );

            psPedido.setString(
                    5,
                    pedido.getTipoPago()
            );

            psPedido.setDouble(
                    6,
                    pedido.getTotal()
            );

            psPedido.setString(
                    7,
                    pedido.getEstado()
            );

            psPedido.executeUpdate();

            //---------------------------------------------------
            // OBTENER ID PEDIDO
            //---------------------------------------------------
            ResultSet rs =
                    psPedido.getGeneratedKeys();

            int idPedido = 0;

            if (rs.next()) {

                idPedido = rs.getInt(1);
            }

            //---------------------------------------------------
            // INSERTAR DETALLES
            //---------------------------------------------------
            for (
                    DetallePedido detalle
                    : pedido.getListaDetalles()
            ) {

                PreparedStatement psDetalle =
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
                        detalle.getMenu().getIdMenu()
                );

                psDetalle.executeUpdate();
            }

            JOptionPane.showMessageDialog(
                    null,
                    "Pedido registrado con detalles"
            );

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    null,
                    e.getMessage()
            );
        }
    }
}