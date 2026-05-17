package vista;

import javax.swing.*;
import java.awt.*;



public class InicioDialog extends JDialog {
    private JTextField txtNombre;
    private JButton btnIniciar;
    private String nombreJugador;
    private boolean aceptado = false;
    
    public InicioDialog(JFrame parent) {
        super(parent, "Bienvenido a ComeSolo", true);
        setSize(350, 200);
        setLocationRelativeTo(parent);
        setLayout(new BorderLayout());
        
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        
        JLabel lblInstruccion = new JLabel("Ingresa tu nombre para comenzar:");
        lblInstruccion.setFont(new Font("Arial", Font.BOLD, 12));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(lblInstruccion, gbc);
        
        JLabel lblNombre = new JLabel("Nombre:");
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        panel.add(lblNombre, gbc);
        
        txtNombre = new JTextField(15);
        gbc.gridx = 1;
        gbc.gridy = 1;
        panel.add(txtNombre, gbc);
        
        btnIniciar = new JButton("Iniciar Juego");
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        panel.add(btnIniciar, gbc);
        
        add(panel, BorderLayout.CENTER);
        
        btnIniciar.addActionListener(e -> {
            nombreJugador = txtNombre.getText().trim();
            if (nombreJugador.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Por favor ingresa un nombre");
            } else {
                aceptado = true;
                setVisible(false);
            }
        });
    }
    
    public boolean isAceptado() {
        return aceptado;
    }
    
    public String getNombreJugador() {
        return nombreJugador;
    }
}
