package proyectofinal;

import java.sql.*;

public class CompraDAO {

    public boolean insertar(Compra c) {
        String sql = "INSERT INTO compra(comprobante, fecha_compra, id_producto, id_proveedor) "
                + "VALUES (?, ?, ?, ?)";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, c.getComprobante());
            ps.setDate(2, c.getFechaCompra());
            ps.setInt(3, c.getIdProducto());
            ps.setInt(4, c.getIdProveedor());

            ps.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.out.println("Error insertando compra: " + e.getMessage());
            return false;
        }
    }

    public LinkedList<Compra> listar() {
        LinkedList<Compra> lista = new LinkedList<>();
        String sql = "SELECT * FROM compra";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Compra c = new Compra(
                        rs.getInt("id_compra"),
                        rs.getString("comprobante"),
                        rs.getDate("fecha_compra"),
                        rs.getInt("id_producto"),
                        rs.getInt("id_proveedor")
                );
                lista.add(c);
            }

        } catch (SQLException e) {
            System.out.println("Error listando compras: " + e.getMessage());
        }

        return lista;
    }
}
