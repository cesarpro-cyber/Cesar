package proyectofinal;

import java.sql.*;

public class CategoriaDAO {

    public boolean insertar(Categoria c) {
        String sql = "INSERT INTO categoria(nombre_categoria) VALUES (?)";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, c.getNombreCategoria());
            ps.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.out.println("Error insertando categoría: " + e.getMessage());
            return false;
        }
    }

    public LinkedList<Categoria> listar() {
        LinkedList<Categoria> lista = new LinkedList<>();
        String sql = "SELECT * FROM categoria";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Categoria c = new Categoria(
                        rs.getInt("id_categoria"),
                        rs.getString("nombre_categoria")
                );
                lista.add(c);
            }

        } catch (SQLException e) {
            System.out.println("Error listando categorías: " + e.getMessage());
        }

        return lista;
    }

    public Categoria buscarPorId(int id) {
        String sql = "SELECT * FROM categoria WHERE id_categoria = ?";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Categoria(
                        rs.getInt("id_categoria"),
                        rs.getString("nombre_categoria")
                );
            }

        } catch (SQLException e) {
            System.out.println("Error buscando categoría: " + e.getMessage());
        }

        return null;
    }
}
