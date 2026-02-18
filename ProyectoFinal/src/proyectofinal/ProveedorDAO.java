package proyectofinal;

import java.sql.*;
import java.util.ArrayList;

public class ProveedorDAO {

    public boolean insertar(Proveedor p) {
        String sql = "INSERT INTO proveedor(nombre_proveedor) VALUES (?)";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, p.getNombreProveedor());
            ps.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.out.println("Error insertando proveedor: " + e.getMessage());
            return false;
        }
    }

    public ArrayList<Proveedor> listar() {
        ArrayList<Proveedor> lista = new ArrayList<>();
        String sql = "SELECT * FROM proveedor";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Proveedor p = new Proveedor(
                    rs.getInt("id_proveedor"),
                    rs.getString("nombre_proveedor")
                );
                lista.add(p);
            }

        } catch (SQLException e) {
            System.out.println("Error listando proveedores: " + e.getMessage());
        }

        return lista;
    }

    public Proveedor buscarPorId(int id) {
        String sql = "SELECT * FROM proveedor WHERE id_proveedor = ?";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Proveedor(
                    rs.getInt("id_proveedor"),
                    rs.getString("nombre_proveedor")
                );
            }

        } catch (SQLException e) {
            System.out.println("Error buscando proveedor: " + e.getMessage());
        }

        return null;
    }
}
