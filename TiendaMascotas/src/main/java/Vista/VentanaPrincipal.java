/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vista;

/**
 *
 * @author Abraham
 */
//import Vista.Cliente.ClienteGUI;
import Vista.Cliente.ClienteGUI;
import Vista.Mascota.MascotaGUI;
import Vista.Vendedor.VendedorGUI;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class VentanaPrincipal extends JFrame {

    private JPanel panelLateral;
    private JPanel panelPrincipal;
    private JButton btnRegistrarMascota;
    private JButton btnRegistrarCliente;
    private JButton btnRegistrarVendedor;
    private JButton btnRegistrarVenta;
    private JButton btnRegistrarConsulta;
    private JButton btnReporte;
    private JButton btnSalir;

    public VentanaPrincipal() {
        setTitle("Veterinaria Mundo Animal");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        initComponentes();
    }

    private void initComponentes() {
        // PANEL LATERAL
        panelLateral = new JPanel();
        panelLateral.setBackground(new Color(41, 128, 185));
        panelLateral.setPreferredSize(new Dimension(250, getHeight()));
        panelLateral.setLayout(new GridLayout(7, 1, 10, 10));
        panelLateral.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        btnRegistrarMascota = crearBoton("Registrar Mascota");
        btnRegistrarCliente = crearBoton("Registrar Cliente");
        btnRegistrarVendedor = crearBoton("Registrar Vendedor");
        btnRegistrarVenta = crearBoton("Registrar Venta");
        btnRegistrarConsulta = crearBoton("Registrar Consulta");
        btnReporte = crearBoton("Reportes");
        btnSalir = crearBoton("Salir");

        panelLateral.add(btnRegistrarMascota);
        panelLateral.add(btnRegistrarCliente);
        panelLateral.add(btnRegistrarVendedor);
        panelLateral.add(btnRegistrarVenta);
        panelLateral.add(btnRegistrarConsulta);
        panelLateral.add(btnReporte);
        panelLateral.add(btnSalir);

        add(panelLateral, BorderLayout.WEST);

        // PANEL PRINCIPAL
        panelPrincipal = new JPanel();
        panelPrincipal.setBackground(Color.WHITE);
        panelPrincipal.setLayout(new BorderLayout());

        JLabel titulo = new JLabel("VETERINARIA MUNDO ANIMAL", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 28));
        titulo.setForeground(new Color(52, 73, 94));

        panelPrincipal.add(titulo, BorderLayout.NORTH);

        JLabel bienvenida = new JLabel("<html><center>Bienvenido al sistema de gestión de la veterinaria.<br>Seleccione una opción del menú.</center></html>");
        bienvenida.setFont(new Font("Arial", Font.PLAIN, 18));
        bienvenida.setHorizontalAlignment(SwingConstants.CENTER);

        panelPrincipal.add(bienvenida, BorderLayout.CENTER);

        add(panelPrincipal, BorderLayout.CENTER);

        btnRegistrarMascota.addActionListener(e -> {
            MascotaGUI registrarMascota = new MascotaGUI();
            registrarMascota.setVisible(true);
        });

        btnRegistrarCliente.addActionListener(e -> {
            ClienteGUI registrarCliente = new ClienteGUI();
            registrarCliente.setVisible(true);
        });

        btnRegistrarVendedor.addActionListener(e -> {
            VendedorGUI registrarVendedor = new VendedorGUI();
            registrarVendedor.setVisible(true);
        });

        //btnRegistrarCliente.addActionListener(e -> {
        //    ClienteGUI registrarCliente = new ClienteGUI();
        //    registrarCliente.setVisible(true);
        //});
        // EVENTO SALIR
        btnSalir.addActionListener(e -> System.exit(0));
    }

    private JButton crearBoton(String texto) {
        JButton boton = new JButton(texto);
        boton.setFocusPainted(false);
        boton.setBackground(new Color(52, 152, 219));
        boton.setForeground(Color.WHITE);
        boton.setFont(new Font("Arial", Font.BOLD, 16));
        boton.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        boton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                boton.setBackground(new Color(41, 128, 185));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                boton.setBackground(new Color(52, 152, 219));
            }
        });

        return boton;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new VentanaPrincipal().setVisible(true));
    }

}
