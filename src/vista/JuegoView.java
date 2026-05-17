package vista;

import javax.swing.*;
import java.awt.*;
import java.sql.Time;

import controlador.JuegoController;
import basedatos.BaseDatosHelper;

public class JuegoView extends JFrame {

    private JuegoController controller;
    private TableroPanel tableroPanel;
    private String nombreJugador;
    private BaseDatosHelper dbHelper;
    private JLabel lblMovimientos;

    public JuegoView() {
        // Mostrar dialogo de inicia (RnF02)

        InicioDialog dialogo = new InicioDialog(this);
        dialogo.setVisible(true);

        if (!dialogo.isAceptado()) {
            System.exit(0);
        }

        nombreJugador = dialogo.getNombreJugador();

        //=====================  OjO ===
        controller = new JuegoController();
        dbHelper = new BaseDatosHelper();

        setTitle("Come Solo -- Jugador " + nombreJugador);
        setSize(550, 650);
        setLayout(new BorderLayout());

        // Panel superior con informacion
        JPanel panelInfo = new JPanel(new FlowLayout());
        JLabel lblPuntuacion = new JLabel("Puntuacion " + controller.getPuntuacion());
        JLabel lblNombre = new JLabel("Jugador : " + nombreJugador);
        JLabel lblMovimientos = new JLabel(" | Movimientos: 0");
        
        panelInfo.add(lblNombre);
        panelInfo.add(lblPuntuacion);
        panelInfo.add(lblMovimientos);
        add(panelInfo, BorderLayout.NORTH);

        // ============================= 
        // Panel del tablero Actualicion
        tableroPanel = new TableroPanel(controller);
        add(tableroPanel, BorderLayout.CENTER);

        // Boton guardar puntuacion (RNF02
        JPanel panelInferior = new JPanel();
        JButton btnGuardar = new JButton("Guardar Puntuacion");
        btnGuardar.addActionListener(e -> guardarPuntuacion());
        panelInferior.add(btnGuardar);
        add(panelInferior, BorderLayout.SOUTH);

        //=====================================
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);

        // Timer para actualizar puntuacion 
        new Timer(500, e -> actualizarPuntuacion()).start();
    }

    private void actualizarPuntuacion() {
        // actualizacion de titulo 
        setTitle("Come Solo -- Jugador : " + nombreJugador + " | Piezas "
                + controller.getPuntuacion()+ " | Movimientos: " + controller.getContadorMovimientos());
        
        

    }

    // RNF02 Guardar en base de datos 
    private void guardarPuntuacion() {
        int puntuacion = controller.getPuntuacion();
        if (dbHelper.guardarPuntuacion(nombreJugador, puntuacion)) {
            JOptionPane.showMessageDialog(this, "Puntuacion Guardada : \n " + nombreJugador + " - "
                    + puntuacion + "piezas restantes"
            );

            // mostrar mejores puntuaciones();
            mostrarMejoresPuntuaciones();

        } else {
            JOptionPane.showMessageDialog(this, "Error al guardar la puntuacion");
        }
    }

    private void mostrarMejoresPuntuaciones() {
        // 1. Obtener las 4 mejores puntuaciones
        var mejores = dbHelper.obtenerMejoresPuntuaciones(4);

        StringBuilder sb = new StringBuilder("===  MEJORES PUNTUACIONES ==== \n\n");
        for (String[] registro : mejores) {
            sb.append(registro[0]).append(" : ").append(registro[1])
                    .append(" piezas (").append(registro[2]).append(")\n");
        }

        // Separador visual en la misma ventana emergente
        sb.append("\n-----------------------------------------------\n");

        // 2. Obtener el último registro agregado (la partida actual)
        String[] ultimo = dbHelper.obtenerUltimoPuntaje();

        if (ultimo != null) {
            sb.append("   ESTA ES TU PUNTUACIÓN   \n\n");
            sb.append("Jugador: ").append(ultimo[0]).append("\n");
            sb.append("Piezas restantes: ").append(ultimo[1]).append("\n");
            sb.append("Fecha: ").append(ultimo[2]).append("\n");
        } else {
            sb.append("No se encontró el último registro.");
        }

        // 3. Mostrar todo junto en un solo cuadro de diálogo ordenado
        JOptionPane.showMessageDialog(this, sb.toString(), "Historial y Resultados", JOptionPane.INFORMATION_MESSAGE);
    }
}
