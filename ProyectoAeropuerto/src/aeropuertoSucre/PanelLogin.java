package aeropuertoSucre;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.Window;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Arrays;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class PanelLogin extends JPanel {

    private static final long serialVersionUID = 1L;

    private JTextField txtNombreUsuario;
    private JPasswordField txtContrasenia;
    private JButton btnIniciarSecion;
    private JLabel lblBienvenidoAlInicio;
    private JLabel lblNewLabel;
    private JLabel lblContrasea;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                try {
                    JFrame ventana = new JFrame("Inicio de Sesión - Aeropuerto Sucre");
                    ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                    ventana.setSize(1180, 600);
                    ventana.setExtendedState(JFrame.MAXIMIZED_BOTH);
                    ventana.setLocationRelativeTo(null);

                    PanelLogin panelLogin = new PanelLogin();
                    ventana.setContentPane(panelLogin);
                    ventana.getRootPane().setDefaultButton(panelLogin.btnIniciarSecion);

                    ventana.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public PanelLogin() {

        Color fondoPrincipal = new Color(18, 23, 34);
        Color fondoTarjeta = new Color(28, 36, 51);
        Color colorBorde = new Color(55, 68, 95);

        setBackground(fondoPrincipal);
        setPreferredSize(new Dimension(1180, 600));
        setLayout(new GridBagLayout());

        lblBienvenidoAlInicio = new JLabel("Bienvenido al Inicio de sesion");
        lblBienvenidoAlInicio.setFont(new Font("Dialog", Font.BOLD, 23));
        lblBienvenidoAlInicio.setForeground(Color.WHITE);
        GridBagConstraints gbc_lblBienvenidoAlInicio = new GridBagConstraints();
        gbc_lblBienvenidoAlInicio.insets = new Insets(0, 0, 12, 0);
        gbc_lblBienvenidoAlInicio.gridx = 0;
        gbc_lblBienvenidoAlInicio.gridy = 0;
        add(lblBienvenidoAlInicio, gbc_lblBienvenidoAlInicio);

        JPanel panelogueo = new JPanel(new GridBagLayout());
        panelogueo.setBackground(fondoTarjeta);
        panelogueo.setPreferredSize(new Dimension(440, 330));
        panelogueo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(colorBorde),
                BorderFactory.createEmptyBorder(25, 30, 25, 30)
        ));

        GridBagConstraints gbcPanel = new GridBagConstraints();
        gbcPanel.gridx = 0;
        gbcPanel.gridy = 1;
        gbcPanel.insets = new Insets(0, 0, 0, 0);
        add(panelogueo, gbcPanel);

        lblNewLabel = new JLabel("Usuario");
        lblNewLabel.setFont(new Font("Dialog", Font.BOLD, 15));
        lblNewLabel.setForeground(Color.WHITE);
        GridBagConstraints gbc_lblNewLabel = new GridBagConstraints();
        gbc_lblNewLabel.insets = new Insets(0, 0, 5, 0);
        gbc_lblNewLabel.gridx = 0;
        gbc_lblNewLabel.gridy = 0;
        panelogueo.add(lblNewLabel, gbc_lblNewLabel);

        txtNombreUsuario = new JTextField();
        txtNombreUsuario.setHorizontalAlignment(SwingConstants.CENTER);
        txtNombreUsuario.setForeground(UIManager.getColor("CheckBoxMenuItem.acceleratorForeground"));
        txtNombreUsuario.setBackground(Color.WHITE);
        txtNombreUsuario.setCaretColor(Color.BLACK);
        txtNombreUsuario.setFont(new Font("SansSerif", Font.PLAIN, 15));
        txtNombreUsuario.setPreferredSize(new Dimension(360, 48));
        txtNombreUsuario.setBorder(BorderFactory.createLineBorder(colorBorde));

        GridBagConstraints gbcUsuario = new GridBagConstraints();
        gbcUsuario.gridx = 0;
        gbcUsuario.gridy = 1;
        gbcUsuario.weightx = 1.0;
        gbcUsuario.fill = GridBagConstraints.HORIZONTAL;
        gbcUsuario.insets = new Insets(8, 0, 15, 0);
        panelogueo.add(txtNombreUsuario, gbcUsuario);

        lblContrasea = new JLabel("Contraseña");
        lblContrasea.setForeground(Color.WHITE);
        lblContrasea.setFont(new Font("Dialog", Font.BOLD, 14));
        GridBagConstraints gbc_lblContrasea = new GridBagConstraints();
        gbc_lblContrasea.insets = new Insets(0, 0, 5, 0);
        gbc_lblContrasea.gridx = 0;
        gbc_lblContrasea.gridy = 2;
        panelogueo.add(lblContrasea, gbc_lblContrasea);

        txtContrasenia = new JPasswordField();
        txtContrasenia.setHorizontalAlignment(SwingConstants.CENTER);
        txtContrasenia.setForeground(UIManager.getColor("CheckBoxMenuItem.acceleratorForeground"));
        txtContrasenia.setBackground(Color.WHITE);
        txtContrasenia.setCaretColor(Color.BLACK);
        txtContrasenia.setFont(new Font("SansSerif", Font.PLAIN, 15));
        txtContrasenia.setPreferredSize(new Dimension(360, 48));
        txtContrasenia.setBorder(BorderFactory.createLineBorder(colorBorde));

        GridBagConstraints gbcContrasenia = new GridBagConstraints();
        gbcContrasenia.gridx = 0;
        gbcContrasenia.gridy = 3;
        gbcContrasenia.weightx = 1.0;
        gbcContrasenia.fill = GridBagConstraints.HORIZONTAL;
        gbcContrasenia.insets = new Insets(8, 0, 18, 0);
        panelogueo.add(txtContrasenia, gbcContrasenia);

        btnIniciarSecion = new JButton("Iniciar Sesion");
        btnIniciarSecion.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnIniciarSecion.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                validarIngreso();
            }
        });
        btnIniciarSecion.setForeground(UIManager.getColor("CheckBoxMenuItem.acceleratorForeground"));
        btnIniciarSecion.setBackground(Color.WHITE);
        btnIniciarSecion.setPreferredSize(new Dimension(160, 38));
        GridBagConstraints gbc_btnIniciarSecion = new GridBagConstraints();
        gbc_btnIniciarSecion.gridx = 0;
        gbc_btnIniciarSecion.gridy = 4;
        panelogueo.add(btnIniciarSecion, gbc_btnIniciarSecion);
    }

    private void validarIngreso() {
        String usuario = txtNombreUsuario.getText().trim();
        char[] passwordChars = txtContrasenia.getPassword();
        String contrasenia = new String(passwordChars);
        Arrays.fill(passwordChars, '\0');

        if (usuario.isEmpty() && contrasenia.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Por favor, ingresa tu usuario y contraseña.",
                    "Campos vacíos",
                    JOptionPane.WARNING_MESSAGE
            );
            txtNombreUsuario.requestFocusInWindow();
            return;
        } else if (usuario.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Por favor, ingresa tu usuario.",
                    "Usuario requerido",
                    JOptionPane.WARNING_MESSAGE
            );
            txtNombreUsuario.requestFocusInWindow();
            return;
        } else if (contrasenia.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Por favor, ingresa tu contraseña.",
                    "Contraseña requerida",
                    JOptionPane.WARNING_MESSAGE
            );
            txtContrasenia.requestFocusInWindow();
            return;
        }

        btnIniciarSecion.setEnabled(false);
        try {
            if (ConexionSQL.validarUsuario(usuario, contrasenia)) {
                InterfazMain main = new InterfazMain();
                main.setVisible(true);

                Window ventanaPadre = SwingUtilities.getWindowAncestor(this);
                if (ventanaPadre != null) {
                    ventanaPadre.dispose();
                }
            } else {
                JOptionPane.showMessageDialog(
                        this,
                        "Datos Invalidos.",
                        "Ingrese datos validos",
                        JOptionPane.WARNING_MESSAGE
                );
                txtContrasenia.setText("");
                txtContrasenia.requestFocusInWindow();
            }
        } finally {
            btnIniciarSecion.setEnabled(true);
        }
    }
}