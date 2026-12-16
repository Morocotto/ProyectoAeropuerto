package aeropuertoSucre;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Image;
import java.awt.Insets;
import java.awt.Toolkit;
import java.awt.Window;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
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

    private static final String URL =
            "jdbc:sqlserver://localhost:1433;databaseName=AeropuertoSucre;encrypt=true;trustServerCertificate=true;";
    private static final String USER = "Gestor_Sucre";
    private static final String PASSWORD = "GestorAeropuerto@Usuario";

    private JTextField txtNombreUsuario;
    private JPasswordField txtContrasenia;
    private JButton btnIniciarSesion;
    private JLabel lblBienvenidoAlInicio;
    private JLabel lblUsuario;
    private JLabel lblContrasenia;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                try {
                    JFrame ventana = new JFrame("Inicio de Sesión - Aeropuerto Sucre");
                    ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                    Image icono = Toolkit.getDefaultToolkit().getImage(
                            "C:\\Users\\Shinobu\\git\\ProyectoAeropuerto\\ProyectoAeropuerto\\Imagenes\\Avion.png"
                    );
                    ventana.setIconImage(icono);
                    ventana.setSize(1180, 600);
                    ventana.setExtendedState(JFrame.MAXIMIZED_BOTH);
                    ventana.setLocationRelativeTo(null);

                    PanelLogin panelLogin = new PanelLogin();
                    ventana.setContentPane(panelLogin);
                    ventana.getRootPane().setDefaultButton(panelLogin.btnIniciarSesion);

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

        lblUsuario = new JLabel("Usuario");
        lblUsuario.setFont(new Font("Dialog", Font.BOLD, 15));
        lblUsuario.setForeground(Color.WHITE);
        GridBagConstraints gbc_lblUsuario = new GridBagConstraints();
        gbc_lblUsuario.insets = new Insets(0, 0, 5, 0);
        gbc_lblUsuario.gridx = 0;
        gbc_lblUsuario.gridy = 0;
        panelogueo.add(lblUsuario, gbc_lblUsuario);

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

        lblContrasenia = new JLabel("Contraseña");
        lblContrasenia.setForeground(Color.WHITE);
        lblContrasenia.setFont(new Font("Dialog", Font.BOLD, 14));
        GridBagConstraints gbc_lblContrasenia = new GridBagConstraints();
        gbc_lblContrasenia.insets = new Insets(0, 0, 5, 0);
        gbc_lblContrasenia.gridx = 0;
        gbc_lblContrasenia.gridy = 2;
        panelogueo.add(lblContrasenia, gbc_lblContrasenia);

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

        btnIniciarSesion = new JButton("Iniciar Sesion");
        btnIniciarSesion.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnIniciarSesion.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                autenticarConBaseDatos();
            }
        });
        btnIniciarSesion.setForeground(UIManager.getColor("CheckBoxMenuItem.acceleratorForeground"));
        btnIniciarSesion.setBackground(Color.WHITE);
        btnIniciarSesion.setPreferredSize(new Dimension(160, 38));
        GridBagConstraints gbc_btnIniciarSesion = new GridBagConstraints();
        gbc_btnIniciarSesion.gridx = 0;
        gbc_btnIniciarSesion.gridy = 4;
        panelogueo.add(btnIniciarSesion, gbc_btnIniciarSesion);
    }

    private void autenticarConBaseDatos() {
        String usuario = txtNombreUsuario.getText().trim();
        char[] claveChars = txtContrasenia.getPassword();
        String contrasenia = new String(claveChars);

        try {
            if (usuario.isEmpty() || contrasenia.isEmpty()) {
                JOptionPane.showMessageDialog(
                        this,
                        "Ingresa tu usuario y contraseña.",
                        "Campos vacíos",
                        JOptionPane.WARNING_MESSAGE
                );
                return;
            }

            if (validarCredencialesEnSqlServer(usuario, contrasenia)) {
                abrirPanelPrincipal();
            } else {
                JOptionPane.showMessageDialog(
                        this,
                        "Usuario o contraseña incorrectos.",
                        "Acceso denegado",
                        JOptionPane.ERROR_MESSAGE
                );
                txtContrasenia.setText("");
                txtContrasenia.requestFocusInWindow();
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Error al conectar con SQL Server: " + ex.getMessage(),
                    "Error de conexión",
                    JOptionPane.ERROR_MESSAGE
            );
        } finally {
            Arrays.fill(claveChars, '\0');
        }
    }

    private boolean validarCredencialesEnSqlServer(String USER, String PASSWORD) throws SQLException {
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD)) {
            return conn != null && !conn.isClosed();
        }
    }

    private void abrirPanelPrincipal() {
        InterfazMain main = new InterfazMain();
        main.setVisible(true);

        Window ventanaPadre = SwingUtilities.getWindowAncestor(this);
        if (ventanaPadre != null) {
            ventanaPadre.dispose();
        }
    }
}