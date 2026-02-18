package proyectofinal;

import javax.swing.*;
import java.awt.*;

public class StartWindow extends JFrame {

    public StartWindow() {
        setTitle("Gestor de Productos");
        setSize(400,300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // centrar ventana
        setLayout(new BorderLayout());

        
        JLabel lblTitulo = new JLabel("GESTOR DE PRODUCTOS", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 28));
        lblTitulo.setForeground(new Color(25, 25, 112));

       
        JButton btnInicio = new JButton("Inicio");
        btnInicio.setFont(new Font("Arial", Font.BOLD, 18));
        btnInicio.setBackground(new Color(135, 206, 250));

        
        JPanel panelBoton = new JPanel();
        panelBoton.add(btnInicio);

        add(lblTitulo, BorderLayout.CENTER);
        add(panelBoton, BorderLayout.SOUTH);

        
        btnInicio.addActionListener(e -> {
            new MainWindow().setVisible(true);
            dispose(); // cerrar la ventana de inicio
        });
    }
}
