package proyectofinal;

import javax.swing.*;
import java.awt.*;

public class MainWindow extends JFrame {

    private Inventario inventario;
    private DefaultListModel<ValeCompra> modeloAlmacen;
    private DefaultListModel<ValeCompra> modeloExhibicion;

    private JList<ValeCompra> listaAlmacen;
    private JList<ValeCompra> listaExhibicion;

    private JButton btnAgregar;
    private JButton btnModificar;
    private JButton btnEliminar;
    private JButton btnPasar;
    private JButton btnDevolver;
    private JButton btnUltimos5;

    public MainWindow() {

        setPreferredSize(new Dimension(900, 600));
        pack();
        setLocationRelativeTo(null);

        inventario = new Inventario();
        modeloAlmacen = new DefaultListModel<>();
        modeloExhibicion = new DefaultListModel<>();

        cargarDesdeBaseDeDatos();

        setTitle("Gestor de Inventario - Cafetería");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // PANEL PRINCIPAL DE LISTAS
        JPanel panelListas = new JPanel(new GridLayout(1, 2));

        // PANEL IZQUIERDO (ALMACÉN)
        JPanel panelAlmacen = new JPanel(new BorderLayout());
        JLabel lblAlmacen = new JLabel("ALMACÉN", SwingConstants.CENTER);
        lblAlmacen.setFont(new Font("Arial", Font.BOLD, 18));
        panelAlmacen.add(lblAlmacen, BorderLayout.NORTH);

        listaAlmacen = new JList<>(modeloAlmacen);
        listaAlmacen.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        listaAlmacen.clearSelection(); // ⭐ evita selección inicial
        panelAlmacen.add(new JScrollPane(listaAlmacen), BorderLayout.CENTER);

        // PANEL DERECHO (EXHIBICIÓN)
        JPanel panelExhibicion = new JPanel(new BorderLayout());
        JLabel lblExhibicion = new JLabel("EXHIBICIÓN", SwingConstants.CENTER);
        lblExhibicion.setFont(new Font("Arial", Font.BOLD, 18));
        panelExhibicion.add(lblExhibicion, BorderLayout.NORTH);

        listaExhibicion = new JList<>(modeloExhibicion);
        listaExhibicion.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        listaExhibicion.clearSelection(); // ⭐ evita selección inicial
        panelExhibicion.add(new JScrollPane(listaExhibicion), BorderLayout.CENTER);

        // AGREGAR AMBOS PANELES
        panelListas.add(panelAlmacen);
        panelListas.add(panelExhibicion);

        add(panelListas, BorderLayout.CENTER);

        // PANEL DE BOTONES
        JPanel panelBotones = new JPanel(new FlowLayout());

        btnAgregar = new JButton("Agregar");
        btnModificar = new JButton("Modificar");
        btnEliminar = new JButton("Eliminar");
        btnPasar = new JButton("→ Pasar a Exhibición");
        btnDevolver = new JButton("← Devolver a Almacén");
        btnUltimos5 = new JButton("Últimos 5");

        panelBotones.add(btnAgregar);
        panelBotones.add(btnModificar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnPasar);
        panelBotones.add(btnDevolver);
        panelBotones.add(btnUltimos5);

        add(panelBotones, BorderLayout.SOUTH);

        configurarEventos();

        // ⭐ sincronizar listas: al seleccionar en una, limpiar la otra
        listaAlmacen.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                listaExhibicion.clearSelection();
            }
        });

        listaExhibicion.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                listaAlmacen.clearSelection();
            }
        });

        setVisible(true);
    }

    private void cargarDesdeBaseDeDatos() {
        ProductoDAO dao = new ProductoDAO();
        LinkedList<Producto> lista = dao.listar();

        for (int i = 0; i < lista.size(); i++) {
            Producto p = lista.get(i);
            Proveedor prov = new Proveedor(0, "Desconocido");

            if (p.getCantidadAlmacen() > 0) {
                ValeCompra valeAlm = new ValeCompra(
                        "BD" + p.getIdProducto(),
                        p,
                        prov,
                        (p.getFechaHora() == null ? "Sin registro" : p.getFechaHora()),
                        p.getCantidadAlmacen()
                );
                inventario.getAlmacen().add(valeAlm);
                modeloAlmacen.addElement(valeAlm);
                inventario.getUltimos5().push(valeAlm);
            }

            if (p.getCantidadExhibicion() > 0) {
                ValeCompra valeEx = new ValeCompra(
                        "EX" + p.getIdProducto(),
                        p,
                        prov,
                        (p.getFechaHora() == null ? "Sin registro" : p.getFechaHora()),
                        p.getCantidadExhibicion()
                );
                inventario.getExhibicion().add(valeEx);
                modeloExhibicion.addElement(valeEx);
            }
        }
        inventario.getUltimos5().limitar5();
    }

private void configurarEventos() {

   
    btnAgregar.addActionListener(e -> {
        FormProducto form = new FormProducto(this, null);
        form.setVisible(true);
    });

    
    btnModificar.addActionListener(e -> {
        ValeCompra seleccionado = listaAlmacen.getSelectedValue();
        if (seleccionado == null) {
            JOptionPane.showMessageDialog(this, "Seleccione un producto del almacén");
            return;
        }
        FormProducto form = new FormProducto(this, seleccionado);
        form.setVisible(true);
    });

    
    btnEliminar.addActionListener(e -> {
        ValeCompra seleccionado = listaAlmacen.getSelectedValue();
        if (seleccionado == null) {
            JOptionPane.showMessageDialog(this, "Seleccione un producto del almacén");
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(this,
                "¿Eliminar este producto?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            ProductoDAO dao = new ProductoDAO();
            dao.eliminar(seleccionado.getProducto().getIdProducto());
            inventario.getAlmacen().remove(seleccionado);
            modeloAlmacen.removeElement(seleccionado);
        }
    });

   
    btnPasar.addActionListener(e -> {
        ValeCompra seleccionado = listaAlmacen.getSelectedValue();
        if (seleccionado == null) {
            JOptionPane.showMessageDialog(this, "Seleccione un producto del almacén");
            return;
        }

        // Verificar si ya está en exhibición
        for (int i = 0; i < inventario.getExhibicion().size(); i++) {
            ValeCompra v = inventario.getExhibicion().get(i);
            if (v.getProducto().getIdProducto() == seleccionado.getProducto().getIdProducto()) {
                JOptionPane.showMessageDialog(this, "Este producto ya está en exhibición");
                return;
            }
        }

        String cantidadStr = JOptionPane.showInputDialog("Cantidad a pasar:");
        if (cantidadStr == null) return;

        int cantidad;
        try {
            cantidad = Integer.parseInt(cantidadStr);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Cantidad inválida");
            return;
        }

        if (cantidad > seleccionado.getCantidad()) {
            JOptionPane.showMessageDialog(this, "Cantidad insuficiente en almacén");
            return;
        }

        Producto p = seleccionado.getProducto();
        int nuevaAlmacen = p.getCantidadAlmacen() - cantidad;
        int nuevaExhibicion = p.getCantidadExhibicion() + cantidad;

        ProductoDAO dao = new ProductoDAO();
        dao.actualizarCantidades(p.getIdProducto(), nuevaAlmacen, nuevaExhibicion);

        p.setCantidadAlmacen(nuevaAlmacen);
        p.setCantidadExhibicion(nuevaExhibicion);

        seleccionado.setCantidad(nuevaAlmacen);
        listaAlmacen.repaint();

        ValeCompra valeEx = new ValeCompra(
                seleccionado.getIdVale(),
                p,
                seleccionado.getProveedor(),
                seleccionado.getFechaHora(),
                cantidad
        );
        inventario.getExhibicion().add(valeEx);
        modeloExhibicion.addElement(valeEx);
    });

    
    btnDevolver.addActionListener(e -> {
        ValeCompra seleccionado = listaExhibicion.getSelectedValue();
        if (seleccionado == null) {
            JOptionPane.showMessageDialog(this, "Seleccione un producto de exhibición");
            return;
        }

        String cantidadStr = JOptionPane.showInputDialog("Cantidad a devolver:");
        if (cantidadStr == null) return;

        int cantidad;
        try {
            cantidad = Integer.parseInt(cantidadStr);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Cantidad inválida");
            return;
        }

        if (cantidad > seleccionado.getCantidad()) {
            JOptionPane.showMessageDialog(this, "Cantidad insuficiente en exhibición");
            return;
        }

        Producto p = seleccionado.getProducto();
        int nuevaAlmacen = p.getCantidadAlmacen() + cantidad;
        int nuevaExhibicion = p.getCantidadExhibicion() - cantidad;

        ProductoDAO dao = new ProductoDAO();
        dao.actualizarCantidades(p.getIdProducto(), nuevaAlmacen, nuevaExhibicion);

        p.setCantidadAlmacen(nuevaAlmacen);
        p.setCantidadExhibicion(nuevaExhibicion);

        
        ValeCompra existente = null;
        for (int i = 0; i < inventario.getAlmacen().size(); i++) {
            ValeCompra v = inventario.getAlmacen().get(i);
            if (v.getProducto().getIdProducto() == p.getIdProducto()) {
                existente = v;
                break;
            }
        }

        if (existente != null) {
            existente.setCantidad(nuevaAlmacen);
            listaAlmacen.repaint();
        } else {
            ValeCompra valeAlm = new ValeCompra(
                    seleccionado.getIdVale(),
                    p,
                    seleccionado.getProveedor(),
                    seleccionado.getFechaHora(),
                    nuevaAlmacen
            );
            inventario.getAlmacen().add(valeAlm);
            modeloAlmacen.addElement(valeAlm);
        }

        // Actualizar o eliminar de exhibición
        if (nuevaExhibicion == 0) {
            inventario.getExhibicion().remove(seleccionado);
            modeloExhibicion.removeElement(seleccionado);
        } else {
            seleccionado.setCantidad(nuevaExhibicion);
            listaExhibicion.repaint();
        }
    });

   
    btnUltimos5.addActionListener(e -> {
        Pila<ValeCompra> pila = inventario.getUltimos5();
        if (pila.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No hay productos en la pila.");
            return;
        }
        java.util.ArrayList<ValeCompra> elementos = pila.getElementos();
        StringBuilder sb = new StringBuilder("Últimos 5 productos agregados:\n\n");
        for (int i = elementos.size() - 1; i >= 0; i--) {
            ValeCompra v = elementos.get(i);
            sb.append("- ").append(v.getProducto().getNombre())
              .append(" (").append(v.getCantidad()).append(" unidades)\n");
        }
        JOptionPane.showMessageDialog(this, sb.toString());
    });
}

    public void agregarProductoDesdeFormulario(Producto p, Proveedor prov, int cantidad, String hora) {
        ProductoDAO dao = new ProductoDAO();
        dao.insertar(p);

        ValeCompra vale = new ValeCompra(
                "GUI" + p.getIdProducto(),
                p,
                prov,
                hora,
                cantidad
        );

        inventario.agregarAlmacen(vale);
        modeloAlmacen.addElement(vale);
    }

    private String mapIdToCategoria(int id) {
        return switch (id) {
            case 1 -> "Bebida";
            case 2 -> "Carnico";
            case 3 -> "Aseo";
            case 4 -> "Confitura";
            default -> "Bebida";
        };
    }
}
