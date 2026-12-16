package aeropuertoSucre;

import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;

public class PanelAviones extends JPanel {

	private static final long serialVersionUID = 1L;

	private JTextField txtMatricula;
	private JTextField txtAerolinea;
	private JTextField txtTipoAvion;
	private JTextField txtCapacidad;
	private JTextField txtModelo;
	private JTextField txtEstado;
	private JTextField txtIdEditar;
	private JTextField txtIdEliminar;
	private JTable tablaAviones;

	/**
	 * Create the panel.
	 */
	public PanelAviones() {
		Color fondoPrincipal = new Color(18, 23, 34);
		Color fondoTarjeta = new Color(25, 32, 46);
		Color fondoCampo = new Color(36, 45, 65);
		Color colorBorde = new Color(55, 68, 95);
		Color textoPrincipal = new Color(240, 244, 248);
		Color textoSecundario = new Color(165, 178, 200);
		Color acentoAzul = new Color(37, 99, 235);
		Color botonNeutro = new Color(51, 65, 85);
		Color botonPeligro = new Color(153, 27, 27);

		setBackground(fondoPrincipal);
		setPreferredSize(new Dimension(1120, 560));
		setLayout(new GridBagLayout());

		JLabel lblTitulo = new JLabel("GESTIÓN DE AVIONES");
		lblTitulo.setForeground(textoPrincipal);
		lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 20));

		GridBagConstraints gbcTitulo = new GridBagConstraints();
		gbcTitulo.gridx = 0;
		gbcTitulo.gridy = 0;
		gbcTitulo.gridwidth = 2;
		gbcTitulo.anchor = GridBagConstraints.WEST;
		gbcTitulo.weightx = 1.0;
		gbcTitulo.weighty = 0.0;
		gbcTitulo.insets = new Insets(16, 20, 12, 20);
		add(lblTitulo, gbcTitulo);

		JPanel panelFormulario = new JPanel(new GridBagLayout());
		panelFormulario.setBackground(fondoTarjeta);
		panelFormulario.setMinimumSize(new Dimension(340, 0));
		TitledBorder bordeFormulario = BorderFactory.createTitledBorder(
				BorderFactory.createLineBorder(colorBorde),
				"Datos del Avión",
				TitledBorder.LEFT,
				TitledBorder.TOP,
				new Font("SansSerif", Font.PLAIN, 12),
				textoSecundario
		);
		panelFormulario.setBorder(BorderFactory.createCompoundBorder(
				bordeFormulario,
				BorderFactory.createEmptyBorder(14, 14, 14, 14)
		));

		txtMatricula = new JTextField();
		estilizarCampoTexto(txtMatricula, fondoCampo, textoPrincipal, colorBorde);

		txtAerolinea = new JTextField();
		estilizarCampoTexto(txtAerolinea, fondoCampo, textoPrincipal, colorBorde);

		txtTipoAvion = new JTextField();
		estilizarCampoTexto(txtTipoAvion, fondoCampo, textoPrincipal, colorBorde);

		txtCapacidad = new JTextField();
		estilizarCampoTexto(txtCapacidad, fondoCampo, textoPrincipal, colorBorde);

		txtModelo = new JTextField();
		estilizarCampoTexto(txtModelo, fondoCampo, textoPrincipal, colorBorde);

		txtEstado = new JTextField();
		estilizarCampoTexto(txtEstado, fondoCampo, textoPrincipal, colorBorde);

		agregarFilaFormulario(panelFormulario, 0, "Matrícula:", txtMatricula, textoSecundario, 0.0);
		agregarFilaFormulario(panelFormulario, 1, "Aerolínea:", txtAerolinea, textoSecundario, 0.0);
		agregarFilaFormulario(panelFormulario, 2, "Tipo de Avión:", txtTipoAvion, textoSecundario, 0.0);
		agregarFilaFormulario(panelFormulario, 3, "Capacidad:", txtCapacidad, textoSecundario, 0.0);
		agregarFilaFormulario(panelFormulario, 4, "Modelo:", txtModelo, textoSecundario, 0.0);
		agregarFilaFormulario(panelFormulario, 5, "Estado:", txtEstado, textoSecundario, 1.0);

		JPanel panelBotonesForm = new JPanel(new GridLayout(1, 1, 0, 0));
		panelBotonesForm.setBackground(fondoTarjeta);

		JButton btnGuardar = new JButton("Guardar");
		btnGuardar.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				String matricula = txtMatricula.getText().trim();
				String aerolinea = txtAerolinea.getText().trim();
				String tipoAvion = txtTipoAvion.getText().trim();
				String capacidad = txtCapacidad.getText().trim();
				String modelo = txtModelo.getText().trim();
				String estado = txtEstado.getText().trim();

				// Aquí puedes validar o usar estos datos
			}
		});
		estilizarBoton(btnGuardar, acentoAzul, textoPrincipal);

		panelBotonesForm.add(btnGuardar);

		GridBagConstraints gbcBotonesForm = new GridBagConstraints();
		gbcBotonesForm.gridx = 0;
		gbcBotonesForm.gridy = 6;
		gbcBotonesForm.gridwidth = 2;
		gbcBotonesForm.weightx = 1.0;
		gbcBotonesForm.weighty = 0.0;
		gbcBotonesForm.fill = GridBagConstraints.HORIZONTAL;
		gbcBotonesForm.insets = new Insets(12, 0, 0, 0);
		panelFormulario.add(panelBotonesForm, gbcBotonesForm);

		GridBagConstraints gbcLeft = new GridBagConstraints();
		gbcLeft.gridx = 0;
		gbcLeft.gridy = 1;
		gbcLeft.weightx = 0.30;
		gbcLeft.weighty = 1.0;
		gbcLeft.fill = GridBagConstraints.BOTH;
		gbcLeft.insets = new Insets(4, 20, 20, 10);
		add(panelFormulario, gbcLeft);

		JPanel panelTabla = new JPanel(new GridBagLayout());
		panelTabla.setBackground(fondoTarjeta);
		panelTabla.setMinimumSize(new Dimension(520, 0));
		TitledBorder bordeTabla = BorderFactory.createTitledBorder(
				BorderFactory.createLineBorder(colorBorde),
				"Listado de Aviones",
				TitledBorder.LEFT,
				TitledBorder.TOP,
				new Font("SansSerif", Font.PLAIN, 12),
				textoSecundario
		);
		panelTabla.setBorder(BorderFactory.createCompoundBorder(
				bordeTabla,
				BorderFactory.createEmptyBorder(10, 12, 12, 12)
		));

		String[] columnas = { "ID", "Matrícula", "Aerolínea", "Tipo de Avión", "Capacidad", "Modelo", "Estado" };
		DefaultTableModel modeloTabla = new DefaultTableModel(new Object[][] {}, columnas);
		tablaAviones = new JTable(modeloTabla);
		tablaAviones.setFillsViewportHeight(true);
		tablaAviones.setBackground(fondoTarjeta);
		tablaAviones.setForeground(textoPrincipal);
		tablaAviones.setGridColor(colorBorde);
		tablaAviones.setRowHeight(26);
		tablaAviones.setFont(new Font("SansSerif", Font.PLAIN, 12));
		tablaAviones.getTableHeader().setBackground(fondoPrincipal);
		tablaAviones.getTableHeader().setForeground(textoPrincipal);
		tablaAviones.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 12));

		JScrollPane scrollPane = new JScrollPane(tablaAviones);
		scrollPane.getViewport().setBackground(fondoTarjeta);
		scrollPane.setBorder(BorderFactory.createLineBorder(colorBorde));

		GridBagConstraints gbcScroll = new GridBagConstraints();
		gbcScroll.gridx = 0;
		gbcScroll.gridy = 0;
		gbcScroll.weightx = 1.0;
		gbcScroll.weighty = 1.0;
		gbcScroll.fill = GridBagConstraints.BOTH;
		gbcScroll.insets = new Insets(0, 0, 12, 0);
		panelTabla.add(scrollPane, gbcScroll);

		JPanel panelBotonesTabla = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
		panelBotonesTabla.setBackground(fondoTarjeta);

		JLabel lblIdEditar = new JLabel("ID:");
		lblIdEditar.setForeground(textoSecundario);
		lblIdEditar.setFont(new Font("SansSerif", Font.PLAIN, 12));

		txtIdEditar = new JTextField();
		estilizarCampoTexto(txtIdEditar, fondoCampo, textoPrincipal, colorBorde);
		txtIdEditar.setPreferredSize(new Dimension(65, 30));

		JButton btnEditar = new JButton("Editar");
		estilizarBoton(btnEditar, botonNeutro, textoPrincipal);
		btnEditar.setPreferredSize(new Dimension(80, 30));

		JLabel lblIdEliminar = new JLabel("ID:");
		lblIdEliminar.setForeground(textoSecundario);
		lblIdEliminar.setFont(new Font("SansSerif", Font.PLAIN, 12));

		txtIdEliminar = new JTextField();
		estilizarCampoTexto(txtIdEliminar, fondoCampo, textoPrincipal, colorBorde);
		txtIdEliminar.setPreferredSize(new Dimension(65, 30));

		JButton btnEliminar = new JButton("Eliminar");
		estilizarBoton(btnEliminar, botonPeligro, textoPrincipal);
		btnEliminar.setPreferredSize(new Dimension(88, 30));

		panelBotonesTabla.add(lblIdEditar);
		panelBotonesTabla.add(txtIdEditar);
		panelBotonesTabla.add(btnEditar);
		panelBotonesTabla.add(lblIdEliminar);
		panelBotonesTabla.add(txtIdEliminar);
		panelBotonesTabla.add(btnEliminar);

		GridBagConstraints gbcBotonesTabla = new GridBagConstraints();
		gbcBotonesTabla.gridx = 0;
		gbcBotonesTabla.gridy = 1;
		gbcBotonesTabla.weightx = 1.0;
		gbcBotonesTabla.weighty = 0.0;
		gbcBotonesTabla.fill = GridBagConstraints.HORIZONTAL;
		panelTabla.add(panelBotonesTabla, gbcBotonesTabla);

		GridBagConstraints gbcRight = new GridBagConstraints();
		gbcRight.gridx = 1;
		gbcRight.gridy = 1;
		gbcRight.weightx = 0.70;
		gbcRight.weighty = 1.0;
		gbcRight.fill = GridBagConstraints.BOTH;
		gbcRight.insets = new Insets(4, 10, 20, 20);
		add(panelTabla, gbcRight);
	}

	private void agregarFilaFormulario(JPanel panel, int fila, String etiqueta,
			Component campo, Color colorTexto, double weightyFila) {
		GridBagConstraints gbcEtiqueta = new GridBagConstraints();
		gbcEtiqueta.gridx = 0;
		gbcEtiqueta.gridy = fila;
		gbcEtiqueta.weightx = 0.0;
		gbcEtiqueta.weighty = weightyFila;
		gbcEtiqueta.anchor = GridBagConstraints.NORTHWEST;
		gbcEtiqueta.insets = new Insets(7, 0, 7, 10);

		JLabel lbl = new JLabel(etiqueta);
		lbl.setForeground(colorTexto);
		lbl.setFont(new Font("SansSerif", Font.PLAIN, 12));
		panel.add(lbl, gbcEtiqueta);

		GridBagConstraints gbcCampo = new GridBagConstraints();
		gbcCampo.gridx = 1;
		gbcCampo.gridy = fila;
		gbcCampo.weightx = 1.0;
		gbcCampo.weighty = weightyFila;
		gbcCampo.anchor = GridBagConstraints.NORTH;
		gbcCampo.fill = GridBagConstraints.HORIZONTAL;
		gbcCampo.insets = new Insets(7, 0, 7, 0);
		panel.add(campo, gbcCampo);
	}

	private void estilizarCampoTexto(JTextField campo, Color fondo, Color texto, Color borde) {
		campo.setBackground(fondo);
		campo.setForeground(texto);
		campo.setCaretColor(texto);
		campo.setPreferredSize(new Dimension(180, 30));
		campo.setFont(new Font("SansSerif", Font.PLAIN, 12));
		campo.setBorder(BorderFactory.createLineBorder(borde));
	}

	private void estilizarBoton(JButton boton, Color fondo, Color texto) {
		boton.setBackground(fondo);
		boton.setForeground(texto);
		boton.setFont(new Font("SansSerif", Font.BOLD, 12));
		boton.setFocusPainted(false);
		boton.setPreferredSize(new Dimension(120, 32));
		boton.setBorder(BorderFactory.createEmptyBorder(6, 12, 6, 12));
	}
}