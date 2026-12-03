package aeropuertoSucre;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.EventQueue;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Insets;
import java.awt.Toolkit;
import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JDesktopPane;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JToggleButton;
import javax.swing.border.EmptyBorder;
import java.awt.Toolkit;

public class InterfazMain extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	private static final Color BG_TOPBAR = new Color(28, 36, 51);
	private static final Color TAB_ACTIVE = new Color(56, 72, 96);

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					InterfazMain frame = new InterfazMain();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 * 
	 */
	public InterfazMain() {
		setIconImage(Toolkit.getDefaultToolkit().getImage("/home/jeremias/Documentos/DeberesS2/Lenguajes de programacion 1/proyecto/prototipo/Avion.png"));
		setFont(new Font("Dialog", Font.PLAIN, 8));
		setTitle("Aeropuerto Sucre");
		setBackground(Color.DARK_GRAY);
		setForeground(Color.DARK_GRAY);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 648, 417);

		contentPane = new JPanel();
		contentPane.setBackground(Color.DARK_GRAY);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));

		JDesktopPane desktopPane = new JDesktopPane();
		desktopPane.setBackground(new Color(18, 23, 34));
		contentPane.add(desktopPane, BorderLayout.CENTER);

		JPanel panel = new JPanel();
		panel.setPreferredSize(new Dimension(0, 39));
		panel.setBackground(BG_TOPBAR);
		panel.setLayout(new FlowLayout(FlowLayout.LEFT, 0, 0));
		contentPane.add(panel, BorderLayout.NORTH);

		JLabel lblAeropuertoSucre = new JLabel("✈ AEROPUERTO SUCRE");
		lblAeropuertoSucre.setFont(new Font("Dialog", Font.BOLD, 10));
		lblAeropuertoSucre.setForeground(Color.WHITE);
		lblAeropuertoSucre.setBorder(new EmptyBorder(0, 14, 0, 14));
		panel.add(lblAeropuertoSucre);

		ButtonGroup grupoTabs = new ButtonGroup();

		JToggleButton tglbtnNewToggleButton = new JToggleButton("Vuelos");
		tglbtnNewToggleButton.setFont(new Font("Dialog", Font.PLAIN, 12));
		tglbtnNewToggleButton.setForeground(Color.WHITE);
		tglbtnNewToggleButton.setBackground(new Color(28, 36, 51));
		tglbtnNewToggleButton.setPreferredSize(new Dimension(74, 39));
		tglbtnNewToggleButton.setBorder(BorderFactory.createEmptyBorder());
		tglbtnNewToggleButton.setBorderPainted(false);
		tglbtnNewToggleButton.setFocusPainted(false);
		tglbtnNewToggleButton.setContentAreaFilled(false);
		tglbtnNewToggleButton.setOpaque(true);
		tglbtnNewToggleButton.setMargin(new Insets(0, 0, 0, 0));
		tglbtnNewToggleButton.addChangeListener(e -> tglbtnNewToggleButton.setBackground(tglbtnNewToggleButton.isSelected() ? TAB_ACTIVE : BG_TOPBAR));
		grupoTabs.add(tglbtnNewToggleButton);
		panel.add(tglbtnNewToggleButton);

		JToggleButton tglbtnTerminales = new JToggleButton("Terminales");
		tglbtnTerminales.setFont(new Font("Dialog", Font.PLAIN, 12));
		tglbtnTerminales.setForeground(Color.WHITE);
		tglbtnTerminales.setBackground(BG_TOPBAR);
		tglbtnTerminales.setPreferredSize(new Dimension(106, 39));
		tglbtnTerminales.setBorder(BorderFactory.createEmptyBorder());
		tglbtnTerminales.setBorderPainted(false);
		tglbtnTerminales.setFocusPainted(false);
		tglbtnTerminales.setContentAreaFilled(false);
		tglbtnTerminales.setOpaque(true);
		tglbtnTerminales.setMargin(new Insets(0, 0, 0, 0));
		tglbtnTerminales.addChangeListener(e -> tglbtnTerminales.setBackground(tglbtnTerminales.isSelected() ? TAB_ACTIVE : BG_TOPBAR));
		grupoTabs.add(tglbtnTerminales);
		panel.add(tglbtnTerminales);

		JToggleButton tglbtnEquipaje = new JToggleButton("Equipaje");
		tglbtnEquipaje.setFont(new Font("Dialog", Font.PLAIN, 12));
		tglbtnEquipaje.setForeground(Color.WHITE);
		tglbtnEquipaje.setBackground(BG_TOPBAR);
		tglbtnEquipaje.setPreferredSize(new Dimension(87, 39));
		tglbtnEquipaje.setBorder(BorderFactory.createEmptyBorder());
		tglbtnEquipaje.setBorderPainted(false);
		tglbtnEquipaje.setFocusPainted(false);
		tglbtnEquipaje.setContentAreaFilled(false);
		tglbtnEquipaje.setOpaque(true);
		tglbtnEquipaje.setMargin(new Insets(0, 0, 0, 0));
		tglbtnEquipaje.addChangeListener(e -> tglbtnEquipaje.setBackground(tglbtnEquipaje.isSelected() ? TAB_ACTIVE : BG_TOPBAR));
		grupoTabs.add(tglbtnEquipaje);
		panel.add(tglbtnEquipaje);

		JToggleButton tglbtnBoletos = new JToggleButton("Boletos");
		tglbtnBoletos.setFont(new Font("Dialog", Font.PLAIN, 12));
		tglbtnBoletos.setForeground(Color.WHITE);
		tglbtnBoletos.setBackground(BG_TOPBAR);
		tglbtnBoletos.setPreferredSize(new Dimension(93, 39));
		tglbtnBoletos.setBorder(BorderFactory.createEmptyBorder());
		tglbtnBoletos.setBorderPainted(false);
		tglbtnBoletos.setFocusPainted(false);
		tglbtnBoletos.setContentAreaFilled(false);
		tglbtnBoletos.setOpaque(true);
		tglbtnBoletos.setMargin(new Insets(0, 0, 0, 0));
		tglbtnBoletos.addChangeListener(e -> tglbtnBoletos.setBackground(tglbtnBoletos.isSelected() ? TAB_ACTIVE : BG_TOPBAR));
		grupoTabs.add(tglbtnBoletos);
		panel.add(tglbtnBoletos);

		JToggleButton tglbtnAviones = new JToggleButton("Aviones");
		tglbtnAviones.setFont(new Font("Dialog", Font.PLAIN, 12));
		tglbtnAviones.setForeground(Color.WHITE);
		tglbtnAviones.setBackground(BG_TOPBAR);
		tglbtnAviones.setPreferredSize(new Dimension(87, 39));
		tglbtnAviones.setBorder(BorderFactory.createEmptyBorder());
		tglbtnAviones.setBorderPainted(false);
		tglbtnAviones.setFocusPainted(false);
		tglbtnAviones.setContentAreaFilled(false);
		tglbtnAviones.setOpaque(true);
		tglbtnAviones.setMargin(new Insets(0, 0, 0, 0));
		tglbtnAviones.addChangeListener(e -> tglbtnAviones.setBackground(tglbtnAviones.isSelected() ? TAB_ACTIVE : BG_TOPBAR));
		grupoTabs.add(tglbtnAviones);
		panel.add(tglbtnAviones);
	}
}