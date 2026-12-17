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
import java.sql.Date;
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
				DatosVueloValidados datos = validarFormularioVuelo();
				if (datos != null) {
					guardarVueloEnBaseDatos(
							datos.numeroVuelo,
							datos.codigoIata,
							datos.nombreAerolinea,
							datos.matriculaAvion,
							datos.fechaLlegada,
							datos.fechaSalida,
							datos.estadoVuelo,
							datos.tripulacion
					);
				}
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
		DefaultTableModel modeloTabla = new DefaultTableModel(new Object[][] {}, columnas) {
			private static final long serialVersionUID = 1L;

			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};
		tablaVuelos = new JTable(modeloTabla);
		tablaVuelos.setFillsViewportHeight(true);
		tablaVuelos.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
		tablaVuelos.setDragEnabled(false);
		tablaVuelos.setBackground(fondoTarjeta);
		tablaVuelos.setForeground(textoPrincipal);
		tablaVuelos.setGridColor(colorBorde);
		tablaVuelos.setRowHeight(26);
		tablaVuelos.setFont(new Font("SansSerif", Font.PLAIN, 12));
		tablaVuelos.getTableHeader().setReorderingAllowed(false);
		tablaVuelos.getTableHeader().setResizingAllowed(false);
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
		btnEditar.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				manejarEditarVuelo();
			}
		});

		JLabel lblIdEliminar = new JLabel("ID:");
		lblIdEliminar.setForeground(textoSecundario);
		lblIdEliminar.setFont(new Font("SansSerif", Font.PLAIN, 12));

		txtIdEliminar = new JTextField();
		estilizarCampoTexto(txtIdEliminar, fondoCampo, textoPrincipal, colorBorde);
		txtIdEliminar.setPreferredSize(new Dimension(65, 30));

		JButton btnEliminar = new JButton("Eliminar");
		estilizarBoton(btnEliminar, botonPeligro, textoPrincipal);
		btnEliminar.setPreferredSize(new Dimension(88, 30));
		btnEliminar.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				manejarEliminarVuelo();
			}
		});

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

		cargarVuelosEnTabla();
	}

	private static class DatosVueloValidados {
		final String numeroVuelo;
		final String codigoIata;
		final String nombreAerolinea;
		final String matriculaAvion;
		final LocalDate fechaSalida;
		final LocalDate fechaLlegada;
		final String estadoVuelo;
		final int tripulacion;

		DatosVueloValidados(String numeroVuelo, String codigoIata, String nombreAerolinea,
				String matriculaAvion, LocalDate fechaSalida, LocalDate fechaLlegada,
				String estadoVuelo, int tripulacion) {
			this.numeroVuelo = numeroVuelo;
			this.codigoIata = codigoIata;
			this.nombreAerolinea = nombreAerolinea;
			this.matriculaAvion = matriculaAvion;
			this.fechaSalida = fechaSalida;
			this.fechaLlegada = fechaLlegada;
			this.estadoVuelo = estadoVuelo;
			this.tripulacion = tripulacion;
		}
	}

	private DatosVueloValidados validarFormularioVuelo() {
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
			return null;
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
			return null;
		}

		if (fecha_llegada_vuelo.isBefore(fecha_salida_vuelo)) {
			JOptionPane.showMessageDialog(
					PanelVuelos.this,
					"La fecha de llegada no puede ser anterior a la fecha de salida.",
					"Rango de fechas inválido",
					JOptionPane.WARNING_MESSAGE
			);
			txtFechaLlegada.requestFocusInWindow();
			return null;
		}

		if (numero_vuelo.length() > 8) {
			JOptionPane.showMessageDialog(
					PanelVuelos.this,
					"El número de vuelo debe tener máximo 8 caracteres.",
					"Número de vuelo inválido",
					JOptionPane.WARNING_MESSAGE
			);
			txtNumeroVuelo.requestFocusInWindow();
			return null;
		}

		if (codigo_IATA.length() != 3) {
			JOptionPane.showMessageDialog(
					PanelVuelos.this,
					"El código IATA debe tener exactamente 3 caracteres.",
					"Código IATA inválido",
					JOptionPane.WARNING_MESSAGE
			);
			txtCodigoIata.requestFocusInWindow();
			return null;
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
			return null;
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
			return null;
		}

		if (numero <= 0) {
			JOptionPane.showMessageDialog(
					PanelVuelos.this,
					"El número de tripulación debe ser mayor que 0.",
					"Dato inválido",
					JOptionPane.WARNING_MESSAGE
			);
			txtTripulacion.requestFocusInWindow();
			return null;
		}

		return new DatosVueloValidados(
				numero_vuelo,
				codigo_IATA,
				nombre_aerolinea,
				matricula_avion,
				fecha_salida_vuelo,
				fecha_llegada_vuelo,
				estado_vuelo,
				numero
		);
	}

	private Integer parsearIdPositivo(String textoId, JTextField campo, String accion) {
		String limpio = textoId.trim();
		if (limpio.isEmpty()) {
			JOptionPane.showMessageDialog(
					this,
					"Ingresa un ID para " + accion + ".",
					"ID requerido",
					JOptionPane.WARNING_MESSAGE
			);
			campo.requestFocusInWindow();
			return null;
		}
		try {
			int id = Integer.parseInt(limpio);
			if (id <= 0) {
				JOptionPane.showMessageDialog(
						this,
						"El ID debe ser un número entero mayor que 0.",
						"ID inválido",
						JOptionPane.WARNING_MESSAGE
				);
				campo.requestFocusInWindow();
				return null;
			}
			return id;
		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(
					this,
					"El ID debe ser un número entero válido.",
					"ID inválido",
					JOptionPane.WARNING_MESSAGE
			);
			campo.requestFocusInWindow();
			return null;
		}
	}

	private boolean formularioEstaVacio() {
		return txtNumeroVuelo.getText().trim().isEmpty()
				&& txtCodigoIata.getText().trim().isEmpty()
				&& txtAerolinea.getText().trim().isEmpty()
				&& txtAvion.getText().trim().isEmpty()
				&& txtFechaSalida.getText().trim().isEmpty()
				&& txtFechaLlegada.getText().trim().isEmpty()
				&& txtTripulacion.getText().trim().isEmpty()
				&& txtEstado.getText().trim().isEmpty();
	}

	private void limpiarFormulario() {
		txtNumeroVuelo.setText("");
		txtCodigoIata.setText("");
		txtAerolinea.setText("");
		txtAvion.setText("");
		txtFechaSalida.setText("");
		txtFechaLlegada.setText("");
		txtTripulacion.setText("");
		txtEstado.setText("");
	}

	private void manejarEditarVuelo() {
		Integer idVuelo = parsearIdPositivo(txtIdEditar.getText(), txtIdEditar, "editar");
		if (idVuelo == null) {
			return;
		}

		if (formularioEstaVacio()) {
			cargarVueloEnFormulario(idVuelo);
			return;
		}

		DatosVueloValidados datos = validarFormularioVuelo();
		if (datos == null) {
			return;
		}

		Connection conexion = null;
		try {
			conexion = ConexionSQL.getConnection();
			conexion.setAutoCommit(false);

			String sqlUpdate = "UPDATE dbo.vuelos SET numero_vuelo = ?, estado_vuelo = ?, codigo_IATA = ?, "
					+ "tripulacion_vuelo = ?, nombre_aerolinea = ?, fecha_llegada_vuelo = ?, "
					+ "fecha_salida_vuelo = ?, matricula_avion = ? WHERE id_vuelo = ?";
			PreparedStatement ps = conexion.prepareStatement(sqlUpdate);
			ps.setString(1, datos.numeroVuelo);
			ps.setString(2, datos.estadoVuelo);
			ps.setString(3, datos.codigoIata);
			ps.setInt(4, datos.tripulacion);
			ps.setString(5, datos.nombreAerolinea);
			ps.setDate(6, Date.valueOf(datos.fechaLlegada));
			ps.setDate(7, Date.valueOf(datos.fechaSalida));
			ps.setString(8, datos.matriculaAvion);
			ps.setInt(9, idVuelo);

			int filasAfectadas = ps.executeUpdate();
			if (filasAfectadas == 0) {
				conexion.rollback();
				JOptionPane.showMessageDialog(
						this,
						"No se encontró ningún vuelo con el ID " + idVuelo + ".",
						"Registro no encontrado",
						JOptionPane.WARNING_MESSAGE
				);
				return;
			}

			conexion.commit();

			DefaultTableModel modelo = (DefaultTableModel) tablaVuelos.getModel();
			for (int fila = 0; fila < modelo.getRowCount(); fila++) {
				Object valorId = modelo.getValueAt(fila, 0);
				if (valorId != null && Integer.parseInt(valorId.toString()) == idVuelo) {
					modelo.setValueAt(datos.numeroVuelo, fila, 1);
					modelo.setValueAt(datos.codigoIata, fila, 2);
					modelo.setValueAt(datos.nombreAerolinea, fila, 3);
					modelo.setValueAt(datos.matriculaAvion, fila, 4);
					modelo.setValueAt(datos.fechaLlegada, fila, 5);
					modelo.setValueAt(datos.fechaSalida, fila, 6);
					modelo.setValueAt(datos.tripulacion, fila, 7);
					modelo.setValueAt(datos.estadoVuelo, fila, 8);
					break;
				}
			}

			limpiarFormulario();
			JOptionPane.showMessageDialog(this, "Vuelo actualizado correctamente (ID: " + idVuelo + ").");
		} catch (SQLException e) {
			if (conexion != null) {
				try {
					conexion.rollback();
				} catch (SQLException exRollback) {
				}
			}
			JOptionPane.showMessageDialog(this, "Error de conexión o SQL al editar: " + e.getMessage());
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

	private void cargarVueloEnFormulario(int idVuelo) {
		String sqlSelect = "SELECT numero_vuelo, codigo_IATA, nombre_aerolinea, matricula_avion, "
				+ "fecha_salida_vuelo, fecha_llegada_vuelo, tripulacion_vuelo, estado_vuelo "
				+ "FROM dbo.vuelos WHERE id_vuelo = ?";
		try (Connection conexion = ConexionSQL.getConnection();
				PreparedStatement ps = conexion.prepareStatement(sqlSelect)) {
			ps.setInt(1, idVuelo);
			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					txtNumeroVuelo.setText(rs.getString("numero_vuelo"));
					txtCodigoIata.setText(rs.getString("codigo_IATA"));
					txtAerolinea.setText(rs.getString("nombre_aerolinea"));
					txtAvion.setText(rs.getString("matricula_avion"));

					Date salida = rs.getDate("fecha_salida_vuelo");
					Date llegada = rs.getDate("fecha_llegada_vuelo");
					txtFechaSalida.setText(salida != null ? salida.toLocalDate().toString() : "");
					txtFechaLlegada.setText(llegada != null ? llegada.toLocalDate().toString() : "");

					txtTripulacion.setText(String.valueOf(rs.getInt("tripulacion_vuelo")));
					txtEstado.setText(rs.getString("estado_vuelo"));

					JOptionPane.showMessageDialog(
							this,
							"Datos del vuelo #" + idVuelo + " cargados en el formulario. Modifícalos y pulsa Editar de nuevo."
					);
				} else {
					JOptionPane.showMessageDialog(
							this,
							"No se encontró ningún vuelo con el ID " + idVuelo + ".",
							"Registro no encontrado",
							JOptionPane.WARNING_MESSAGE
					);
				}
			}
		} catch (SQLException e) {
			JOptionPane.showMessageDialog(this, "Error al consultar el vuelo: " + e.getMessage());
		}
	}

	private void manejarEliminarVuelo() {
		Integer idVuelo = parsearIdPositivo(txtIdEliminar.getText(), txtIdEliminar, "eliminar");
		if (idVuelo == null) {
			return;
		}

		int confirmacion = JOptionPane.showConfirmDialog(
				this,
				"¿Estás seguro de que deseas eliminar el vuelo con ID " + idVuelo
						+ " y sus registros asociados (boletos, pasajeros y aviones)?",
				"Confirmar eliminación",
				JOptionPane.YES_NO_OPTION,
				JOptionPane.WARNING_MESSAGE
		);
		if (confirmacion != JOptionPane.YES_OPTION) {
			return;
		}

		Connection conexion = null;
		try {
			conexion = ConexionSQL.getConnection();
			conexion.setAutoCommit(false);

			String sqlDeleteBoletos = "DELETE FROM dbo.boletos WHERE id_pasajero IN "
					+ "(SELECT id_pasajero FROM dbo.pasajeros WHERE id_vuelo = ?)";
			try (PreparedStatement psBoletos = conexion.prepareStatement(sqlDeleteBoletos)) {
				psBoletos.setInt(1, idVuelo);
				psBoletos.executeUpdate();
			}

			String sqlDeletePasajeros = "DELETE FROM dbo.pasajeros WHERE id_vuelo = ?";
			try (PreparedStatement psPasajeros = conexion.prepareStatement(sqlDeletePasajeros)) {
				psPasajeros.setInt(1, idVuelo);
				psPasajeros.executeUpdate();
			}

			String sqlDeleteAviones = "DELETE FROM dbo.aviones WHERE id_vuelo = ?";
			try (PreparedStatement psAviones = conexion.prepareStatement(sqlDeleteAviones)) {
				psAviones.setInt(1, idVuelo);
				psAviones.executeUpdate();
			}

			String sqlDeleteVuelo = "DELETE FROM dbo.vuelos WHERE id_vuelo = ?";
			int filasAfectadas;
			try (PreparedStatement psVuelo = conexion.prepareStatement(sqlDeleteVuelo)) {
				psVuelo.setInt(1, idVuelo);
				filasAfectadas = psVuelo.executeUpdate();
			}

			if (filasAfectadas == 0) {
				conexion.rollback();
				JOptionPane.showMessageDialog(
						this,
						"No se encontró ningún vuelo con el ID " + idVuelo + ".",
						"Registro no encontrado",
						JOptionPane.WARNING_MESSAGE
				);
				return;
			}

			conexion.commit();

			DefaultTableModel modelo = (DefaultTableModel) tablaVuelos.getModel();
			for (int fila = 0; fila < modelo.getRowCount(); fila++) {
				Object valorId = modelo.getValueAt(fila, 0);
				if (valorId != null && Integer.parseInt(valorId.toString()) == idVuelo) {
					modelo.removeRow(fila);
					break;
				}
			}

			txtIdEliminar.setText("");
			if (txtIdEditar.getText().trim().equals(String.valueOf(idVuelo))) {
				txtIdEditar.setText("");
			}

			JOptionPane.showMessageDialog(this, "Vuelo eliminado correctamente (ID: " + idVuelo + ").");
		} catch (SQLException e) {
			if (conexion != null) {
				try {
					conexion.rollback();
				} catch (SQLException exRollback) {
				}
			}
			JOptionPane.showMessageDialog(this, "Error de conexión o SQL al eliminar: " + e.getMessage());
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

	private void cargarVuelosEnTabla() {
		String sql = "SELECT id_vuelo, numero_vuelo, codigo_IATA, nombre_aerolinea, matricula_avion, "
				+ "fecha_llegada_vuelo, fecha_salida_vuelo, tripulacion_vuelo, estado_vuelo "
				+ "FROM dbo.vuelos ORDER BY id_vuelo DESC";
		try (Connection conexion = ConexionSQL.getConnection();
				PreparedStatement ps = conexion.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {
			DefaultTableModel modelo = (DefaultTableModel) tablaVuelos.getModel();
			modelo.setRowCount(0);
			while (rs.next()) {
				Date llegada = rs.getDate("fecha_llegada_vuelo");
				Date salida = rs.getDate("fecha_salida_vuelo");
				modelo.addRow(new Object[] {
						rs.getInt("id_vuelo"),
						rs.getString("numero_vuelo"),
						rs.getString("codigo_IATA"),
						rs.getString("nombre_aerolinea"),
						rs.getString("matricula_avion"),
						llegada != null ? llegada.toLocalDate() : null,
						salida != null ? salida.toLocalDate() : null,
						rs.getInt("tripulacion_vuelo"),
						rs.getString("estado_vuelo")
				});
			}
		} catch (SQLException e) {
			JOptionPane.showMessageDialog(this, "Error al cargar los vuelos: " + e.getMessage());
		}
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
			ps1.setDate(6, Date.valueOf(fecha_llegada_vuelo));
			ps1.setDate(7, Date.valueOf(fecha_salida_vuelo));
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

			limpiarFormulario();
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