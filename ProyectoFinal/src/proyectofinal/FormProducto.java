
package proyectofinal;



import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class FormProducto extends JDialog {

    private JTextField txtNombre;
    private JComboBox<String> cbCategoria;
    private JTextField txtProveedor;
    private JTextField txtCantidad;

    private JButton btnGuardar;
    private JButton btnCancelar;

    private MainWindow ventana;
    private ValeCompra valeEditar;

    public FormProducto(MainWindow ventana, ValeCompra vale) {
        super(ventana, "Formulario de Producto", true);
        this.ventana = ventana;
        this.valeEditar = vale;

        setSize(400, 300);
        setLayout(new GridLayout(6, 2, 5, 5));
        setLocationRelativeTo(ventana);

        add(new JLabel("Nombre del Producto:"));
        txtNombre = new JTextField();
        add(txtNombre);

        add(new JLabel("Categoría:"));
        cbCategoria = new JComboBox<>(new String[]{"Bebida", "Carnico", "Aseo", "Confitura"});
        add(cbCategoria);

        add(new JLabel("Proveedor:"));
        txtProveedor = new JTextField();
        add(txtProveedor);

        add(new JLabel("Cantidad:"));
        txtCantidad = new JTextField();
        add(txtCantidad);

        btnGuardar = new JButton("Guardar");
        btnCancelar = new JButton("Cancelar");

        add(btnGuardar);
        add(btnCancelar);

        configurarEventos();

        if (valeEditar != null) {
            cargarDatosParaEdicion();
        }
    }

    private void cargarDatosParaEdicion() {
        txtNombre.setText(valeEditar.getProducto().getNombre());
        cbCategoria.setSelectedIndex(valeEditar.getProducto().getIdCategoria() - 1);
        txtProveedor.setText(valeEditar.getProveedor().getNombreProveedor());
        txtCantidad.setText(String.valueOf(valeEditar.getCantidad()));
    }

    private void configurarEventos() {

        btnCancelar.addActionListener(e -> dispose());

        btnGuardar.addActionListener(e -> {

            String nombre = txtNombre.getText().trim();
            String proveedorNombre = txtProveedor.getText().trim();
            String cantidadStr = txtCantidad.getText().trim();

            if (nombre.isEmpty() || proveedorNombre.isEmpty() || cantidadStr.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Complete todos los campos");
                return;
            }

            int cantidad;
            try {
                cantidad = Integer.parseInt(cantidadStr);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Cantidad inválida");
                return;
            }

            int categoria = cbCategoria.getSelectedIndex() + 1;

            if (valeEditar == null) {
                insertarNuevoProducto(nombre, proveedorNombre, categoria, cantidad);
            } else {
                modificarProducto(nombre, proveedorNombre, categoria, cantidad);
            }

            dispose();
        });
    }

    private void insertarNuevoProducto(String nombre, String proveedorNombre, int categoria, int cantidad) {

        Proveedor prov = new Proveedor(0, proveedorNombre);

        Producto p = new Producto(0, nombre, categoria, cantidad, 0);

        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String hora = dtf.format(LocalDateTime.now());

        p.setFechaHora(hora);
        
        ventana.agregarProductoDesdeFormulario(p, prov, cantidad, hora);

        JOptionPane.showMessageDialog(this, "Producto agregado correctamente");
    }

    private void modificarProducto(String nombre, String proveedorNombre, int categoria, int cantidad) {

        Producto p = valeEditar.getProducto();
        p.setNombre(nombre);
        p.setIdCategoria(categoria);
        p.setCantidadAlmacen(cantidad);
        

        Proveedor prov = valeEditar.getProveedor();
        prov.setNombreProveedor(proveedorNombre);

        ProductoDAO dao = new ProductoDAO();
        dao.actualizar(p);

        valeEditar.setCantidad(cantidad);

        JOptionPane.showMessageDialog(this, "Producto modificado correctamente");
    }
}
