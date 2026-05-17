/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import controlador.JuegoController;

public class TableroPanel extends JPanel {

    private JuegoController controller;
    private int selF = -1, selC = -1; //variable que guarda la piezza seleccionada
        private boolean seleccionandoHueco = true;

    // RF!! para sugerencia de movimeinto
    private int sugerenciaF= -1,sugerenciaC = -1;
    private int sugerenciaDestF = -1, sugerenciaDestC = -1;
    private Timer sugerenciaTimer;

    // Botones de control
    private JButton btnReiniciar , btnDeshacer, btnSugerir, btnPuntajes;


    public TableroPanel(JuegoController c) {
        this.controller = c;
        setLayout(new BorderLayout());

        setPreferredSize(new Dimension(500,550));
        setBackground(Color.WHITE);
        
        // panel de Botones 
        
        JPanel panelBotones = new JPanel(new FlowLayout());
        btnReiniciar = new JButton("Reiniciar");
        btnDeshacer  = new JButton("Deshacer");
        btnSugerir   = new JButton("Sugerir");
        btnPuntajes  = new JButton("Puntajes");
        
        panelBotones.add(btnReiniciar);
        panelBotones.add(btnDeshacer);
        panelBotones.add(btnSugerir);
        panelBotones.add(btnPuntajes);
        
        add(panelBotones, BorderLayout.NORTH);
        // Panel del tablero  para el dibujo 
        
        JPanel tableroDraw = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                dibujarTablero(g);
            }
        };
        tableroDraw.setPreferredSize(new Dimension(500, 500));
        tableroDraw.setBackground(Color.WHITE);
        add(tableroDraw, BorderLayout.CENTER);

          // Eventos del mouse en el tablero

        tableroDraw.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                detectarClick(e.getX(), e.getY()); 
                tableroDraw.repaint();
            }
        });
    
         // Eventos de Botones
        btnReiniciar.addActionListener(e -> reiniciarJuego());
        btnDeshacer.addActionListener(e -> deshacerMovimiento());
        btnSugerir.addActionListener(e -> sugerirMovimiento());
        btnPuntajes.addActionListener(e -> mostrarTablaPuntajes());

    }




    private void detectarClick(int mouseX, int mouseY) {

        int size = 5;
        int spacing = 50;
        int radio = 20;

        for (int i = 0; i < size; i++) {
            for (int j = 0; j <= i; j++) {

                int x = (getWidth()/2) - (i * spacing / 2) + (j * spacing);
                int y = 50 + i * spacing;

                double distancia = Math.sqrt(
                    Math.pow(mouseX - x, 2) + Math.pow(mouseY - y, 2)
                );

                if (distancia <= radio) {
                    manejarClick(i, j);
                    return;
                }
            }
        }
    }


    private void limpiarSugerencia(){
        sugerenciaF = -1;
        sugerenciaC = -1;
        sugerenciaDestF = -1;
        sugerenciaDestC = -1;
        if (sugerenciaTimer != null){
            sugerenciaTimer.stop();
            sugerenciaTimer = null;
        }
        


    }

    private void manejarClick(int f, int c) {

        limpiarSugerencia();

        // Modo seleccion de hueco (RF02)

        if (seleccionandoHueco) {
            controller.inicializarHueco(f, c);
            seleccionandoHueco = false;
            repaint();
            return;
        }

// =================  Modo normal de Juego 

        if (selF == -1) {
 // Solo permite seleccionar si hay pieza (ocupada=true)
            if (!controller.getJuego().tablero.matriz[f][c].ocupada) return;

            selF = f;  //guarda la pieza seleccionada
            selC = c;

        } else {
// ya hay una pieza seleccionada, intenta mover
            if (controller.mover(selF, selC, f, c)) {
                 if (controller.isJuegoTerminado()){
                    mostrarFinJuego();
                 }
            
            }
 // movimiento exitoso
            selF = -1;
        }

        repaint();
    }

 
private void dibujarTablero(Graphics g) {  // dibuja cada celda
    //super.paintComponent(g);

    int size = 5;
    int spacing = 50;

    for (int i = 0; i < size; i++) {
        for (int j = 0; j <= i; j++) {

            int x = (getWidth()/2) - (i * spacing / 2) + (j * spacing);
            int y = 50 + i * spacing;

            
            // Resaltar sugerencia (RF11)
                if (sugerenciaF == i && sugerenciaC == j ) {
                    g.setColor(new Color(255, 200, 100));
                    g.fillOval(x - 5, y - 5, 30, 30);
                }
                // Resaltar destino sugerido
                else if (sugerenciaDestF == i && sugerenciaDestC == j ) {
                    g.setColor(new Color(255, 150, 50));
                    g.fillOval(x - 5, y - 5, 30, 30);
                }
                // Pieza seleccionada (Solo cuando no estamo seleccionadnod Hueco)
                
                
   //==========================================  ATENCION =============

                else if (!seleccionandoHueco && i == selF && j == selC) {  // Modificacion M4rc
                    g.setColor(Color.YELLOW);
                    g.fillOval(x - 5, y - 5, 30, 30);
                }
                // Destinos válidos solo en modo juego )

                else if (!seleccionandoHueco && selF != -1 && 
                    controller.getJuego().tablero.validarMovimiento(selF, selC, i, j)) {
                    g.setColor(Color.GREEN);
                    g.fillOval(x - 5, y - 5, 30, 30);
                }
                
                // Dibujar pieza o hueco
                if (controller.getJuego().tablero.matriz[i][j].ocupada) {
                    g.setColor(Color.BLACK);
                    g.fillOval(x, y, 20, 20);
                } else {
                    g.setColor(Color.GRAY);
                    g.drawOval(x, y, 20, 20);
                }
            }
        }
    
        //mensaje de instruccion si ssta selecionado hueco
        if (seleccionandoHueco){
            g.setColor(Color.BLUE);
            g.setFont(new Font ("Arial",Font.BOLD,14));
            g.drawString("haz click en una ficha para crear un hueco inicial", 50  , 30);
        }
    
    
    
    
    }


    private void reiniciarJuego(){
        int confirm = JOptionPane.showConfirmDialog(this, "¿Estas seguro de querer reiniciar la partida?",
            "Reniciar",JOptionPane.YES_NO_OPTION
        );
        if (confirm == JOptionPane.YES_OPTION){
            controller.reiniciar();
            seleccionandoHueco = true;  // volvemos a pedir el hueco
            selF = -1;
            limpiarSugerencia();
            repaint();

        }
    }

    private void deshacerMovimiento(){
        if (controller.deshacer()){
            selF = -1;
            limpiarSugerencia();
            repaint();
            JOptionPane.showMessageDialog(this, "Movimiento desHecho");

        } else {
            JOptionPane.showMessageDialog(this, "No hay movimientos para deshacer ");
        }
    }
    

    private void sugerirMovimiento(){
        int[] sugerencia = controller.sugerirMovimiento();
        if (sugerencia != null){
            sugerenciaF = sugerencia[0];
            sugerenciaC = sugerencia[1];
            sugerenciaDestF = sugerencia[2];
            sugerenciaDestC = sugerencia[3];
            repaint();

            /*sugerenciaTimer = new Timer(800, e-> {
                    limpiarSugerencia();
                    repaint();
            });
        
        sugerenciaTimer.setRepeats(false);
        sugerenciaTimer.start();*/
       
        } else {
            JOptionPane.showMessageDialog(this, "No hay movimientos disponibles");
        }
    }
    private void mostrarFinJuego(){
        int puntuacion = controller.getPuntuacion();
        if (puntuacion == 1 ){
            JOptionPane.showMessageDialog(this, "Juego Terminado!! \n Puntuacion Final :" + puntuacion+
            "piezas_restantes" + "CAlificasion:: MAestro del come solo "
                    
        );
        }
        else if (puntuacion == 2){
            JOptionPane.showMessageDialog(this, "Juego Terminado!! \n Puntuacion Final :" + puntuacion+
            "piezas_restantes" + "CAlificasion:: un paso para ser maestro "
        );
        }
        else if (puntuacion == 3){
        JOptionPane.showMessageDialog(this, "Juego Terminado!! \n Puntuacion Final :" + puntuacion+
            "piezas_restantes" + "CAlificasion:: Cabo  sigue aprendiendo" 
        );
        }
        else {
        JOptionPane.showMessageDialog(this, "Juego Terminado!! \n Puntuacion Final :" + puntuacion+
            "piezas_restantes" + "CAlificasion:: Novato siguelo intentando "
        );
        }
        
    }
private void mostrarTablaPuntajes() {
  
    java.util.List<String[]> datosPuntajes = controller.obtenerTodosLosPuntajes();
    
   
    String[] columnas = {"Nombre del Jugador", "Piezas Restantes", "Fecha de Partida"};
    
    // Crear el modelo de la tabla (evitando que las celdas sean editables por el usuario)
    javax.swing.table.DefaultTableModel modelo = new javax.swing.table.DefaultTableModel(columnas, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    
    
    for (String[] fila : datosPuntajes) {
        modelo.addRow(fila);
    }
    
    
    JTable tabla = new JTable(modelo);
    tabla.setFillsViewportHeight(true);
    
    
    tabla.setPreferredScrollableViewportSize(new Dimension(450, 250));
    
    
    JScrollPane scrollPane = new JScrollPane(tabla);
    
   
    JOptionPane.showMessageDialog(this, scrollPane, "Historial Global de Puntajes", JOptionPane.PLAIN_MESSAGE);
}

}