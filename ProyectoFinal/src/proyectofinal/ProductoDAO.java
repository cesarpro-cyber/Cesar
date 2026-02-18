package proyectofinal;

import java.sql.*;

public class ProductoDAO {

    private Connection conectar() {
        return Conexion.getConexion();
    }

    
    public LinkedList<Producto> listar() {
        LinkedList<Producto> lista = new LinkedList<>();
        String sql = "SELECT id_producto, nombre, id_categoria, cantidad_almacen, cantidad_exhibicion, fecha_hora FROM producto ORDER BY id_producto";

        try (Connection conn = conectar();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Producto p = new Producto(
                        rs.getInt("id_producto"),
                        rs.getString("nombre"),
                        rs.getInt("id_categoria"),
                        rs.getInt("cantidad_almacen"),
                        rs.getInt("cantidad_exhibicion")
                );
                p.setFechaHora(rs.getString("fecha_hora"));
                lista.add(p); // usa tu LinkedList.add()
            }

        } catch (SQLException e) {
            System.out.println("Error al listar productos: " + e.getMessage());
        }
        return lista;
    }

    
    public void insertar(Producto p) {
        String sql = "INSERT INTO producto(nombre, id_categoria, cantidad_almacen, cantidad_exhibicion, fecha_hora) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = conectar();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, p.getNombre());
            ps.setInt(2, p.getIdCategoria());
            ps.setInt(3, p.getCantidadAlmacen());
            ps.setInt(4, p.getCantidadExhibicion());
            ps.setString(5, p.getFechaHora());

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                p.setIdProducto(rs.getInt(1));
            }

        } catch (SQLException e) {
            System.out.println("Error al insertar producto: " + e.getMessage());
        }
    }

    
    public void actualizar(Producto p) {
        String sql = "UPDATE producto SET nombre=?, id_categoria=?, cantidad_almacen=?, cantidad_exhibicion=?, fecha_hora=? WHERE id_producto=?";

        try (Connection conn = conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, p.getNombre());
            ps.setInt(2, p.getIdCategoria());
            ps.setInt(3, p.getCantidadAlmacen());
            ps.setInt(4, p.getCantidadExhibicion());
            ps.setString(5, p.getFechaHora());
            ps.setInt(6, p.getIdProducto());

            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Error al actualizar producto: " + e.getMessage());
        }
    }

    
    public void actualizarCantidades(int id, int almacen, int exhibicion) {
        String sql = "UPDATE producto SET cantidad_almacen=?, cantidad_exhibicion=? WHERE id_producto=?";

        try (Connection conn = conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, almacen);
            ps.setInt(2, exhibicion);
            ps.setInt(3, id);

            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Error al actualizar cantidades: " + e.getMessage());
        }
    }

    
    public void eliminar(int id) {
        String sql = "DELETE FROM producto WHERE id_producto=?";

        try (Connection conn = conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Error al eliminar producto: " + e.getMessage());
        }
    }
}
