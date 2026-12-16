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
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;

public class PanelVuelos extends JPanel {

	private static final long serialVersionUID = 1L;

	private JTextField txtNumeroVuelo;
	private JTextField txtCodigoIata;
	private JTextField txtAerolinea;
	private JTextField txtAvion;
	private JTextField txtFechaSalida;
	private JTextField txtFechaLlegada;
	private JTextField txtTripulacion;
	private JTextField txtEstado;
	private JTextField txtIdEditar;
	private JTextField txtIdEliminar;
	private JTable tablaVuelos;

	public PanelVuelos() {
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
		setPreferredSize(new Dimension(1180, 600));
		setLayout(new GridBagLayout());

		JLabel lblTitulo = new JLabel("GESTIÓN DE VUELOS");
		lblTitulo.setForeground(textoPrincipal);
		lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 18));

		GridBagConstraints gbcTitulo = new GridBagConstraints();
		gbcTitulo.gridx = 0;
		gbcTitulo.gridy = 0;
		gbcTitulo.gridwidth = 2;
		gbcTitulo.anchor = GridBagConstraints.WEST;
		gbcTitulo.weightx = 1.0;
		gbcTitulo.weighty = 0.0;
		gbcTitulo.insets = new Insets(14, 20, 10, 20);
		add(lblTitulo, gbcTitulo);

		JPanel panelFormulario = new JPanel(new GridBagLayout());
		panelFormulario.setBackground(fondoTarjeta);
		panelFormulario.setMinimumSize(new Dimension(430, 0));
		TitledBorder bordeFormulario = BorderFactory.createTitledBorder(
				BorderFactory.createLineBorder(colorBorde),
				"Datos del Vuelo",
				TitledBorder.LEFT,
				TitledBorder.TOP,
				new Font("SansSerif", Font.PLAIN, 12),
				textoSecundario
		);
		panelFormulario.setBorder(BorderFactory.createCompoundBorder(
				bordeFormulario,
				BorderFactory.createEmptyBorder(14, 14, 14, 14)
		));

		txtNumeroVuelo = new JTextField();
		estilizarCampoTexto(txtNumeroVuelo, fondoCampo, textoPrincipal, colorBorde);

		txtCodigoIata = new JTextField();
		estilizarCampoTexto(txtCodigoIata, fondoCampo, textoPrincipal, colorBorde);

		txtAerolinea = new JTextField();
		estilizarCampoTexto(txtAerolinea, fondoCampo, textoPrincipal, colorBorde);

		txtAvion = new JTextField();
		estilizarCampoTexto(txtAvion, fondoCampo, textoPrincipal, colorBorde);

		txtFechaSalida = new JTextField();
		estilizarCampoTexto(txtFechaSalida, fondoCampo, textoPrincipal, colorBorde);

		txtFechaLlegada = new JTextField();
		estilizarCampoTexto(txtFechaLlegada, fondoCampo, textoPrincipal, colorBorde);

		txtTripulacion = new JTextField();
		estilizarCampoTexto(txtTripulacion, fondoCampo, textoPrincipal, colorBorde);

		txtEstado = new JTextField();
		estilizarCampoTexto(txtEstado, fondoCampo, textoPrincipal, colorBorde);

		agregarCeldaCampo(panelFormulario, 0, 0, "Número Vuelo:", txtNumeroVuelo, textoSecundario, 0.0);
		agregarCeldaCampo(panelFormulario, 0, 1, "Código IATA:", txtCodigoIata, textoSecundario, 0.0);

		agregarCeldaCampo(panelFormulario, 1, 0, "Aerolínea:", txtAerolinea, textoSecundario, 0.0);
		agregarCeldaCampo(panelFormulario, 1, 1, "Avión:", txtAvion, textoSecundario, 0.0);

		agregarCeldaCampo(panelFormulario, 2, 0, "Fecha Salida:", txtFechaSalida, textoSecundario, 0.0);
		agregarCeldaCampo(panelFormulario, 2, 1, "Fecha Llegada:", txtFechaLlegada, textoSecundario, 0.0);

		agregarCeldaCampo(panelFormulario, 3, 0, "Tripulación:", txtTripulacion, textoSecundario, 1.0);
		agregarCeldaCampo(panelFormulario, 3, 1, "Estado:", txtEstado, textoSecundario, 1.0);

		JPanel panelBotonesForm = new JPanel(new GridLayout(1, 1, 0, 0));
		panelBotonesForm.setBackground(fondoTarjeta);

		JButton btnGuardar = new JButton("Guardar");
		btnGuardar.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				String numero_vuelo = txtNumeroVuelo.getText().trim();
				String codigo_IATA = txtCodigoIata.getText().trim();
				String nombre_aerolinea = txtAerolinea.getText().trim();
				String matricula_avion = txtAvion.getText().trim();
				String fecha_salida = txtFechaSalida.getText().trim();
				String fecha_llegada = txtFechaLlegada.getText().trim();
				String estado_vuelo = txtEstado.getText().trim();
				String tripulacion_vuelo = txtTripulacion.getText().trim();

				if (numero_vuelo.isEmpty() || codigo_IATA.isEmpty() || nombre_aerolinea.isEmpty()
						|| matricula_avion.isEmpty() || fecha_salida.isEmpty()
						|| fecha_llegada.isEmpty() || estado_vuelo.isEmpty() || tripulacion_vuelo.isEmpty()) {
					JOptionPane.showMessageDialog(
							PanelVuelos.this,
							"Por favor completa todos los campos.",
							"Campos incompletos",
							JOptionPane.WARNING_MESSAGE
					);
					return;
				}

				LocalDate fecha_salida_vuelo;
				LocalDate fecha_llegada_vuelo;
				try {
					fecha_salida_vuelo = LocalDate.parse(fecha_salida);
					fecha_llegada_vuelo = LocalDate.parse(fecha_llegada);
				} catch (DateTimeParseException err) {
					JOptionPane.showMessageDialog(
							PanelVuelos.this,
							"Fecha mal escrita. Usa AAAA-MM-DD (ej. 2026-12-15).",
							"Fecha inválida",
							JOptionPane.WARNING_MESSAGE
					);
					txtFechaSalida.requestFocusInWindow();
					return;
				}

				if (fecha_llegada_vuelo.isBefore(fecha_salida_vuelo)) {
					JOptionPane.showMessageDialog(
							PanelVuelos.this,
							"La fecha de llegada no puede ser anterior a la fecha de salida.",
							"Rango de fechas inválido",
							JOptionPane.WARNING_MESSAGE
					);
					txtFechaLlegada.requestFocusInWindow();
					return;
				}

				if (numero_vuelo.length() > 8) {
					JOptionPane.showMessageDialog(
							PanelVuelos.this,
							"El número de vuelo debe tener máximo 8 caracteres.",
							"Número de vuelo inválido",
							JOptionPane.WARNING_MESSAGE
					);
					txtNumeroVuelo.requestFocusInWindow();
					return;
				}

				if (codigo_IATA.length() != 3) {
					JOptionPane.showMessageDialog(
							PanelVuelos.this,
							"El código IATA debe tener exactamente 3 caracteres.",
							"Código IATA inválido",
							JOptionPane.WARNING_MESSAGE
					);
					txtCodigoIata.requestFocusInWindow();
					return;
				}

				if (!estado_vuelo.equalsIgnoreCase("a tiempo")
						&& !estado_vuelo.equalsIgnoreCase("cancelado")
						&& !estado_vuelo.equalsIgnoreCase("atrasado")) {
					JOptionPane.showMessageDialog(
							PanelVuelos.this,
							"Los únicos estados válidos son: 'a tiempo', 'cancelado' o 'atrasado'",
							"Estado Inválido",
							JOptionPane.WARNING_MESSAGE
					);
					txtEstado.requestFocusInWindow();
					return;
				}

				int numero;
				try {
					numero = Integer.parseInt(tripulacion_vuelo);
				} catch (NumberFormatException ex) {
					JOptionPane.showMessageDialog(
							PanelVuelos.this,
							"El campo de tripulación debe ser un número entero válido.",
							"Dato inválido",
							JOptionPane.WARNING_MESSAGE
					);
					txtTripulacion.requestFocusInWindow();
					return;
				}

				if (numero <= 0) {
					JOptionPane.showMessageDialog(
							PanelVuelos.this,
							"El número de tripulación debe ser mayor que 0.",
							"Dato inválido",
							JOptionPane.WARNING_MESSAGE
					);
					txtTripulacion.requestFocusInWindow();
					return;
				}

				guardarVueloEnBaseDatos(numero_vuelo, codigo_IATA, nombre_aerolinea, matricula_avion,
						fecha_llegada_vuelo, fecha_salida_vuelo, estado_vuelo, numero);
			}
		});
		estilizarBoton(btnGuardar, acentoAzul, textoPrincipal);

		panelBotonesForm.add(btnGuardar);

		GridBagConstraints gbcBotonesForm = new GridBagConstraints();
		gbcBotonesForm.gridx = 0;
		gbcBotonesForm.gridy = 4;
		gbcBotonesForm.gridwidth = 2;
		gbcBotonesForm.weightx = 1.0;
		gbcBotonesForm.weighty = 0.0;
		gbcBotonesForm.fill = GridBagConstraints.HORIZONTAL;
		gbcBotonesForm.insets = new Insets(14, 0, 0, 0);
		panelFormulario.add(panelBotonesForm, gbcBotonesForm);

		GridBagConstraints gbcLeft = new GridBagConstraints();
		gbcLeft.gridx = 0;
		gbcLeft.gridy = 1;
		gbcLeft.weightx = 0.36;
		gbcLeft.weighty = 1.0;
		gbcLeft.fill = GridBagConstraints.BOTH;
		gbcLeft.insets = new Insets(4, 20, 20, 10);
		add(panelFormulario, gbcLeft);

		JPanel panelTabla = new JPanel(new GridBagLayout());
		panelTabla.setBackground(fondoTarjeta);
		panelTabla.setMinimumSize(new Dimension(540, 0));
		TitledBorder bordeTabla = BorderFactory.createTitledBorder(
				BorderFactory.createLineBorder(colorBorde),
				"Listado de Vuelos",
				TitledBorder.LEFT,
				TitledBorder.TOP,
				new Font("SansSerif", Font.PLAIN, 12),
				textoSecundario
		);
		panelTabla.setBorder(BorderFactory.createCompoundBorder(
				bordeTabla,
				BorderFactory.createEmptyBorder(10, 12, 12, 12)
		));

		String[] columnas = {
				"ID", "Número", "Código IATA", "Aerolínea", "Avión",
				"Fecha Llegada", "Fecha Salida", "Tripulación", "Estado"
		};
		DefaultTableModel modeloTabla = new DefaultTableModel(new Object[][] {}, columnas);
		tablaVuelos = new JTable(modeloTabla);
		tablaVuelos.setFillsViewportHeight(true);
		tablaVuelos.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
		tablaVuelos.setBackground(fondoTarjeta);
		tablaVuelos.setForeground(textoPrincipal);
		tablaVuelos.setGridColor(colorBorde);
		tablaVuelos.setRowHeight(26);
		tablaVuelos.setFont(new Font("SansSerif", Font.PLAIN, 12));
		tablaVuelos.getTableHeader().setBackground(fondoPrincipal);
		tablaVuelos.getTableHeader().setForeground(textoPrincipal);
		tablaVuelos.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 12));

		int[] anchos = { 45, 80, 90, 110, 110, 105, 105, 115, 95 };
		for (int i = 0; i < anchos.length && i < tablaVuelos.getColumnModel().getColumnCount(); i++) {
			tablaVuelos.getColumnModel().getColumn(i).setPreferredWidth(anchos[i]);
		}

		JScrollPane scrollPane = new JScrollPane(tablaVuelos);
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
		gbcRight.weightx = 0.64;
		gbcRight.weighty = 1.0;
		gbcRight.fill = GridBagConstraints.BOTH;
		gbcRight.insets = new Insets(4, 10, 20, 20);
		add(panelTabla, gbcRight);
	}

	private void agregarCeldaCampo(JPanel panel, int fila, int columna, String etiqueta,
			Component campo, Color colorTexto, double weightyFila) {
		JPanel bloque = new JPanel(new GridBagLayout());
		bloque.setBackground(panel.getBackground());

		GridBagConstraints gbcLbl = new GridBagConstraints();
		gbcLbl.gridx = 0;
		gbcLbl.gridy = 0;
		gbcLbl.weightx = 1.0;
		gbcLbl.anchor = GridBagConstraints.WEST;
		gbcLbl.insets = new Insets(0, 0, 4, 0);

		JLabel lbl = new JLabel(etiqueta);
		lbl.setForeground(colorTexto);
		lbl.setFont(new Font("SansSerif", Font.PLAIN, 12));
		bloque.add(lbl, gbcLbl);

		GridBagConstraints gbcCmp = new GridBagConstraints();
		gbcCmp.gridx = 0;
		gbcCmp.gridy = 1;
		gbcCmp.weightx = 1.0;
		gbcCmp.fill = GridBagConstraints.HORIZONTAL;

		bloque.add(campo, gbcCmp);

		GridBagConstraints gbcBloque = new GridBagConstraints();
		gbcBloque.gridx = columna;
		gbcBloque.gridy = fila;
		gbcBloque.weightx = 0.5;
		gbcBloque.weighty = weightyFila;
		gbcBloque.anchor = GridBagConstraints.NORTHWEST;
		gbcBloque.fill = GridBagConstraints.HORIZONTAL;
		gbcBloque.insets = new Insets(6, columna == 0 ? 0 : 6, 6, columna == 0 ? 6 : 0);

		panel.add(bloque, gbcBloque);
	}

	private void estilizarCampoTexto(JTextField campo, Color fondo, Color texto, Color borde) {
		campo.setBackground(fondo);
		campo.setForeground(texto);
		campo.setCaretColor(texto);
		campo.setPreferredSize(new Dimension(140, 30));
		campo.setFont(new Font("SansSerif", Font.PLAIN, 12));
		campo.setBorder(BorderFactory.createLineBorder(borde));
	}

	private void estilizarBoton(JButton boton, Color fondo, Color texto) {
		boton.setBackground(fondo);
		boton.setForeground(texto);
		boton.setFont(new Font("SansSerif", Font.BOLD, 12));
		boton.setFocusPainted(false);
		boton.setPreferredSize(new Dimension(125, 32));
		boton.setBorder(BorderFactory.createEmptyBorder(6, 12, 6, 12));
	}

	private void guardarVueloEnBaseDatos(String numero_vuelo, String codigo_IATA, String nombre_aerolinea,
			String matricula_avion, LocalDate fecha_llegada_vuelo, LocalDate fecha_salida_vuelo,
			String estado_vuelo, int tripulacion_vuelo) {
		Connection conexion = null;
		try {
			conexion = ConexionSQL.getConnection();
			conexion.setAutoCommit(false);

			String sqlVuelo = "INSERT INTO dbo.vuelos (numero_vuelo, estado_vuelo, codigo_IATA, tripulacion_vuelo, "
					+ "nombre_aerolinea, fecha_llegada_vuelo, fecha_salida_vuelo, matricula_avion, id_terminal) "
					+ "VALUES (?,?,?,?,?,?,?,?,?)";
			PreparedStatement ps1 = conexion.prepareStatement(sqlVuelo, Statement.RETURN_GENERATED_KEYS);
			ps1.setString(1, numero_vuelo);
			ps1.setString(2, estado_vuelo);
			ps1.setString(3, codigo_IATA);
			ps1.setInt(4, tripulacion_vuelo);
			ps1.setString(5, nombre_aerolinea);
			ps1.setDate(6, java.sql.Date.valueOf(fecha_llegada_vuelo));
			ps1.setDate(7, java.sql.Date.valueOf(fecha_salida_vuelo));
			ps1.setString(8, matricula_avion);
			ps1.setInt(9, 1);

			ps1.executeUpdate();

			int idVueloGenerado = -1;
			try (ResultSet rs = ps1.getGeneratedKeys()) {
				if (rs.next()) {
					idVueloGenerado = rs.getInt(1);
				}
			}

			conexion.commit();

			DefaultTableModel modelo = (DefaultTableModel) tablaVuelos.getModel();
			modelo.addRow(new Object[] {
					idVueloGenerado > 0 ? idVueloGenerado : null,
					numero_vuelo,
					codigo_IATA,
					nombre_aerolinea,
					matricula_avion,
					fecha_llegada_vuelo,
					fecha_salida_vuelo,
					tripulacion_vuelo,
					estado_vuelo
			});

			JOptionPane.showMessageDialog(this, "Vuelo guardado correctamente (ID: " + idVueloGenerado + ").");
		} catch (SQLException e) {
			if (conexion != null) {
				try {
					conexion.rollback();
				} catch (SQLException exRollback) {
				}
			}
			JOptionPane.showMessageDialog(this, "Error de conexión o SQL: " + e.getMessage());
		} finally {
			if (conexion != null) {
				try {
					conexion.setAutoCommit(true);
					conexion.close();
				} catch (SQLException exClose) {
				}
			}
		}
	}
}