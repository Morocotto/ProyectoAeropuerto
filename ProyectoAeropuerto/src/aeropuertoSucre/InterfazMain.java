package aeropuertoSucre;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.Insets;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.ImageIcon;
import javax.swing.JDesktopPane;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JToggleButton;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

public class InterfazMain extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private static JPanel contenido;
	private static JDesktopPane desktopPaneRef;
	private static final Color BG_TOPBAR = new Color(28, 36, 51);
	private static final Color TAB_ACTIVE = new Color(56, 72, 96);

	private ImageIcon iconoBienvenidaOriginal;
	private JLabel ImagenAeropuerto;

	private static void MostrarPaneles(JPanel p) {
		try {
			if (desktopPaneRef != null) {
				contenido.setBounds(0, 0, desktopPaneRef.getWidth(), desktopPaneRef.getHeight());
			}

			contenido.removeAll();

			GridBagConstraints gbc = new GridBagConstraints();
			gbc.gridx = 0;
			gbc.gridy = 0;
			gbc.weightx = 1.0;
			gbc.weighty = 1.0;
			gbc.fill = GridBagConstraints.BOTH;

			contenido.add(p, gbc);
			contenido.revalidate();
			contenido.repaint();
		} catch (Exception e) {
			JOptionPane.showMessageDialog(null, e);
		}
	}

	private void actualizarTamanoBienvenida() {
		if (iconoBienvenidaOriginal == null || ImagenAeropuerto == null || contenido == null) {
			return;
		}
		int anchoContenedor = contenido.getWidth();
		int altoContenedor = contenido.getHeight();
		if (anchoContenedor <= 0 || altoContenedor <= 0) {
			return;
		}

		int maxAncho = Math.min(520, anchoContenedor - 80);
		int maxAlto = Math.min(360, (int) (altoContenedor * 0.72));
		if (maxAncho <= 0 || maxAlto <= 0) {
			return;
		}

		int origW = iconoBienvenidaOriginal.getIconWidth();
		int origH = iconoBienvenidaOriginal.getIconHeight();
		if (origW <= 0 || origH <= 0) {
			return;
		}

		double escala = Math.min((double) maxAncho / origW, (double) maxAlto / origH);
		int nuevoW = Math.max(1, (int) (origW * escala));
		int nuevoH = Math.max(1, (int) (origH * escala));

		Image imagenEscalada = iconoBienvenidaOriginal.getImage().getScaledInstance(nuevoW, nuevoH, Image.SCALE_SMOOTH);
		ImagenAeropuerto.setIcon(new ImageIcon(imagenEscalada));
		ImagenAeropuerto.revalidate();
		ImagenAeropuerto.repaint();
	}

	private JToggleButton crearTab(String texto, ButtonGroup grupo, ActionListener accion) {
		JToggleButton boton = new JToggleButton(texto);
		boton.addActionListener(accion);
		boton.setFont(new Font("Dialog", Font.BOLD, 12));
		boton.setForeground(Color.WHITE);
		boton.setBackground(BG_TOPBAR);
		boton.setBorder(BorderFactory.createEmptyBorder());
		boton.setBorderPainted(false);
		boton.setFocusPainted(false);
		boton.setContentAreaFilled(false);
		boton.setOpaque(true);
		boton.setMargin(new Insets(0, 0, 0, 0));
		boton.addChangeListener(e -> boton.setBackground(boton.isSelected() ? TAB_ACTIVE : BG_TOPBAR));
		grupo.add(boton);
		return boton;
	}

	public InterfazMain() {
		setIconImage(Toolkit.getDefaultToolkit().getImage(
				"C:\\Users\\Shinobu\\git\\ProyectoAeropuerto\\ProyectoAeropuerto\\Imagenes\\Avion.png"));
		setFont(new Font("Dialog", Font.PLAIN, 8));
		setTitle("Aeropuerto Sucre");
		setBackground(Color.DARK_GRAY);
		setForeground(Color.DARK_GRAY);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 648, 417);
		setExtendedState(JFrame.MAXIMIZED_BOTH);

		contentPane = new JPanel();
		contentPane.setBackground(Color.DARK_GRAY);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));

		JDesktopPane desktopPane = new JDesktopPane();
		desktopPaneRef = desktopPane;
		desktopPane.setBackground(new Color(18, 23, 34));
		contentPane.add(desktopPane, BorderLayout.CENTER);

		contenido = new JPanel();
		contenido.setBackground(new Color(18, 23, 34));
		contenido.setBounds(0, 0, 628, 339);
		desktopPane.add(contenido);

		GridBagLayout gbl_contenido = new GridBagLayout();
		gbl_contenido.columnWidths = new int[] { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 };
		gbl_contenido.rowHeights = new int[] { 20, 20, 0, 20, 0, 0, 0, 0 };
		gbl_contenido.columnWeights = new double[] { 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 1.0, Double.MIN_VALUE };
		gbl_contenido.rowWeights = new double[] { 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 1.0, Double.MIN_VALUE };
		contenido.setLayout(gbl_contenido);

		JLabel LabelTitulo = new JLabel("Bienvenido al Panel de Control");
		LabelTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		LabelTitulo.setFont(new Font("Bahnschrift", Font.BOLD, 60));
		LabelTitulo.setForeground(new Color(255, 255, 255));
		GridBagConstraints gbc_LabelTitulo = new GridBagConstraints();
		gbc_LabelTitulo.weightx = 1.0;
		gbc_LabelTitulo.anchor = GridBagConstraints.CENTER;
		gbc_LabelTitulo.insets = new Insets(10, 0, 5, 0);
		gbc_LabelTitulo.gridx = 10;
		gbc_LabelTitulo.gridy = 2;
		contenido.add(LabelTitulo, gbc_LabelTitulo);

		JLabel LabelSubtitulo = new JLabel("Monitoreo y Gestion del Aeropuerto");
		LabelSubtitulo.setHorizontalAlignment(SwingConstants.CENTER);
		LabelSubtitulo.setFont(new Font("Bahnschrift", Font.PLAIN, 40));
		LabelSubtitulo.setForeground(new Color(192, 192, 192));
		GridBagConstraints gbc_LabelSubtitulo = new GridBagConstraints();
		gbc_LabelSubtitulo.insets = new Insets(0, 0, 10, 0);
		gbc_LabelSubtitulo.weightx = 1.0;
		gbc_LabelSubtitulo.anchor = GridBagConstraints.CENTER;
		gbc_LabelSubtitulo.gridx = 10;
		gbc_LabelSubtitulo.gridy = 4;
		contenido.add(LabelSubtitulo, gbc_LabelSubtitulo);

		iconoBienvenidaOriginal = new ImageIcon(
				"C:\\Users\\Shinobu\\git\\ProyectoAeropuerto\\ProyectoAeropuerto\\Imagenes\\Bienvenida.png");

		ImagenAeropuerto = new JLabel("");
		ImagenAeropuerto.setHorizontalAlignment(SwingConstants.CENTER);
		ImagenAeropuerto.setIcon(iconoBienvenidaOriginal);
		ImagenAeropuerto.setForeground(new Color(255, 255, 255));
		GridBagConstraints gbc_imagenAeropuerto = new GridBagConstraints();
		gbc_imagenAeropuerto.insets = new Insets(5, 0, 10, 0);
		gbc_imagenAeropuerto.weightx = 1.0;
		gbc_imagenAeropuerto.weighty = 1.0;
		gbc_imagenAeropuerto.anchor = GridBagConstraints.CENTER;
		gbc_imagenAeropuerto.gridx = 10;
		gbc_imagenAeropuerto.gridy = 6;
		contenido.add(ImagenAeropuerto, gbc_imagenAeropuerto);

		actualizarTamanoBienvenida();

		desktopPane.addComponentListener(new ComponentAdapter() {
			@Override
			public void componentResized(ComponentEvent e) {
				contenido.setBounds(0, 0, desktopPane.getWidth(), desktopPane.getHeight());
				actualizarTamanoBienvenida();
				contenido.revalidate();
				contenido.repaint();
			}
		});

		JPanel panel = new JPanel();
		panel.setPreferredSize(new Dimension(0, 39));
		panel.setBackground(BG_TOPBAR);
		panel.setLayout(new BorderLayout(0, 0));
		contentPane.add(panel, BorderLayout.NORTH);

		JLabel lblAeropuertoSucre = new JLabel("✈ AEROPUERTO SUCRE");
		lblAeropuertoSucre.setFont(new Font("Dialog", Font.BOLD, 10));
		lblAeropuertoSucre.setForeground(Color.WHITE);
		lblAeropuertoSucre.setBorder(new EmptyBorder(0, 14, 0, 14));
		panel.add(lblAeropuertoSucre, BorderLayout.WEST);

		JPanel panelTabs = new JPanel(new GridLayout(1, 0, 0, 0));
		panelTabs.setBackground(BG_TOPBAR);
		panel.add(panelTabs, BorderLayout.CENTER);

		ButtonGroup grupoTabs = new ButtonGroup();

		panelTabs.add(crearTab("Terminales", grupoTabs, e -> MostrarPaneles(new PanelTerminales())));
		panelTabs.add(crearTab("Vuelos", grupoTabs, e -> MostrarPaneles(new PanelVuelos())));
		panelTabs.add(crearTab("Aviones", grupoTabs, e -> MostrarPaneles(new PanelAviones())));
		panelTabs.add(crearTab("Pasajeros", grupoTabs, e -> MostrarPaneles(new PanelPasajeros())));
		panelTabs.add(crearTab("Boletos", grupoTabs, e -> MostrarPaneles(new PanelBoletos())));
	}
}