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

public class PanelTerminales extends JPanel {

	private static final long serialVersionUID = 1L;

	private JTextField txtNombreTerminal;
	private JTextField txtUbicacion;
	private JTextField txtCapacidad;
	private JTextField txtServicio;
	private JTextField txtEstado;
	private JTextField txtIdEditar;
	private JTextField txtIdEliminar;
	private JTable tablaTerminales;

	public PanelTerminales() {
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

		JLabel lblTitulo = new JLabel("GESTIÓN DE TERMINALES");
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
				"Datos de la Terminal",
				TitledBorder.LEFT,
				TitledBorder.TOP,
				new Font("SansSerif", Font.PLAIN, 12),
				textoSecundario
		);
		panelFormulario.setBorder(BorderFactory.createCompoundBorder(
				bordeFormulario,
				BorderFactory.createEmptyBorder(14, 14, 14, 14)
		));

		txtNombreTerminal = new JTextField();
		estilizarCampoTexto(txtNombreTerminal, fondoCampo, textoPrincipal, colorBorde);

		txtUbicacion = new JTextField();
		estilizarCampoTexto(txtUbicacion, fondoCampo, textoPrincipal, colorBorde);

		txtCapacidad = new JTextField();
		estilizarCampoTexto(txtCapacidad, fondoCampo, textoPrincipal, colorBorde);

		txtServicio = new JTextField();
		estilizarCampoTexto(txtServicio, fondoCampo, textoPrincipal, colorBorde);

		txtEstado = new JTextField();
		estilizarCampoTexto(txtEstado, fondoCampo, textoPrincipal, colorBorde);

		agregarFilaFormulario(panelFormulario, 0, "Nombre Terminal:", txtNombreTerminal, textoSecundario, 0.0);
		agregarFilaFormulario(panelFormulario, 1, "Ubicación:", txtUbicacion, textoSecundario, 0.0);
		agregarFilaFormulario(panelFormulario, 2, "Capacidad:", txtCapacidad, textoSecundario, 0.0);
		agregarFilaFormulario(panelFormulario, 3, "Servicio:", txtServicio, textoSecundario, 0.0);
		agregarFilaFormulario(panelFormulario, 4, "Estado:", txtEstado, textoSecundario, 1.0);

		JPanel panelBotonesForm = new JPanel(new GridLayout(1, 1, 0, 0));
		panelBotonesForm.setBackground(fondoTarjeta);

		JButton btnGuardar = new JButton("Guardar");
		btnGuardar.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				DatosTerminalValidados datos = validarFormularioTerminal();
				if (datos != null) {
					guardarTerminalEnBaseDatos(datos);
				}
			}
		});
		estilizarBoton(btnGuardar, acentoAzul, textoPrincipal);

		panelBotonesForm.add(btnGuardar);

		GridBagConstraints gbcBotonesForm = new GridBagConstraints();
		gbcBotonesForm.gridx = 0;
		gbcBotonesForm.gridy = 5;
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
				"Listado de Terminales",
				TitledBorder.LEFT,
				TitledBorder.TOP,
				new Font("SansSerif", Font.PLAIN, 12),
				textoSecundario
		);
		panelTabla.setBorder(BorderFactory.createCompoundBorder(
				bordeTabla,
				BorderFactory.createEmptyBorder(10, 12, 12, 12)
		));

		String[] columnas = { "ID", "Nombre Terminal", "Ubicación", "Capacidad", "Servicio", "Estado" };
		DefaultTableModel modeloTabla = new DefaultTableModel(new Object[][] {}, columnas) {
			private static final long serialVersionUID = 1L;

			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};
		tablaTerminales = new JTable(modeloTabla);
		tablaTerminales.setFillsViewportHeight(true);
		tablaTerminales.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
		tablaTerminales.setDragEnabled(false);
		tablaTerminales.setBackground(fondoTarjeta);
		tablaTerminales.setForeground(textoPrincipal);
		tablaTerminales.setGridColor(colorBorde);
		tablaTerminales.setRowHeight(26);
		tablaTerminales.setFont(new Font("SansSerif", Font.PLAIN, 12));
		tablaTerminales.getTableHeader().setReorderingAllowed(false);
		tablaTerminales.getTableHeader().setResizingAllowed(false);
		tablaTerminales.getTableHeader().setBackground(fondoPrincipal);
		tablaTerminales.getTableHeader().setForeground(textoPrincipal);
		tablaTerminales.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 12));

		int[] anchos = { 50, 150, 150, 95, 150, 110 };
		for (int i = 0; i < anchos.length && i < tablaTerminales.getColumnModel().getColumnCount(); i++) {
			tablaTerminales.getColumnModel().getColumn(i).setPreferredWidth(anchos[i]);
		}

		JScrollPane scrollPane = new JScrollPane(tablaTerminales);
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
				manejarEditarTerminal();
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
				manejarEliminarTerminal();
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
		gbcRight.weightx = 0.70;
		gbcRight.weighty = 1.0;
		gbcRight.fill = GridBagConstraints.BOTH;
		gbcRight.insets = new Insets(4, 10, 20, 20);
		add(panelTabla, gbcRight);

		cargarTerminalesEnTabla();
	}

	private static class DatosTerminalValidados {
		final String nombreTerminal;
		final String ubicacionTerminal;
		final int capacidadTerminal;
		final String servicioTerminal;
		final String estadoTerminal;

		DatosTerminalValidados(String nombreTerminal, String ubicacionTerminal, int capacidadTerminal,
				String servicioTerminal, String estadoTerminal) {
			this.nombreTerminal = nombreTerminal;
			this.ubicacionTerminal = ubicacionTerminal;
			this.capacidadTerminal = capacidadTerminal;
			this.servicioTerminal = servicioTerminal;
			this.estadoTerminal = estadoTerminal;
		}
	}

	private DatosTerminalValidados validarFormularioTerminal() {
		String nombreTerminal = txtNombreTerminal.getText().trim();
		String ubicacion = txtUbicacion.getText().trim();
		String capacidadTexto = txtCapacidad.getText().trim();
		String servicio = txtServicio.getText().trim();
		String estado = txtEstado.getText().trim();

		if (nombreTerminal.isEmpty() || ubicacion.isEmpty() || capacidadTexto.isEmpty()
				|| servicio.isEmpty() || estado.isEmpty()) {
			JOptionPane.showMessageDialog(
					PanelTerminales.this,
					"Por favor completa todos los campos.",
					"Campos incompletos",
					JOptionPane.WARNING_MESSAGE
			);
			return null;
		}

		if (nombreTerminal.length() > 100) {
			JOptionPane.showMessageDialog(
					PanelTerminales.this,
					"El nombre de la terminal debe tener máximo 100 caracteres.",
					"Nombre inválido",
					JOptionPane.WARNING_MESSAGE
			);
			txtNombreTerminal.requestFocusInWindow();
			return null;
		}

		if (ubicacion.length() > 120) {
			JOptionPane.showMessageDialog(
					PanelTerminales.this,
					"La ubicación debe tener máximo 120 caracteres.",
					"Ubicación inválida",
					JOptionPane.WARNING_MESSAGE
			);
			txtUbicacion.requestFocusInWindow();
			return null;
		}

		if (servicio.length() > 120) {
			JOptionPane.showMessageDialog(
					PanelTerminales.this,
					"El servicio debe tener máximo 120 caracteres.",
					"Servicio inválido",
					JOptionPane.WARNING_MESSAGE
			);
			txtServicio.requestFocusInWindow();
			return null;
		}

		int capacidad;
		try {
			capacidad = Integer.parseInt(capacidadTexto);
		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(
					PanelTerminales.this,
					"La capacidad debe ser un número entero válido.",
					"Capacidad inválida",
					JOptionPane.WARNING_MESSAGE
			);
			txtCapacidad.requestFocusInWindow();
			return null;
		}

		if (capacidad <= 0) {
			JOptionPane.showMessageDialog(
					PanelTerminales.this,
					"La capacidad debe ser mayor que 0.",
					"Capacidad inválida",
					JOptionPane.WARNING_MESSAGE
			);
			txtCapacidad.requestFocusInWindow();
			return null;
		}

		String estadoNormalizado;
		if (estado.equalsIgnoreCase("activo")) {
			estadoNormalizado = "activo";
		} else if (estado.equalsIgnoreCase("inactivo")) {
			estadoNormalizado = "inactivo";
		} else if (estado.equalsIgnoreCase("mantenimiento")) {
			estadoNormalizado = "mantenimiento";
		} else {
			JOptionPane.showMessageDialog(
					PanelTerminales.this,
					"Los únicos estados válidos son: 'activo', 'inactivo' o 'mantenimiento'.",
					"Estado inválido",
					JOptionPane.WARNING_MESSAGE
			);
			txtEstado.requestFocusInWindow();
			return null;
		}

		return new DatosTerminalValidados(nombreTerminal, ubicacion, capacidad, servicio, estadoNormalizado);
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
		return txtNombreTerminal.getText().trim().isEmpty()
				&& txtUbicacion.getText().trim().isEmpty()
				&& txtCapacidad.getText().trim().isEmpty()
				&& txtServicio.getText().trim().isEmpty()
				&& txtEstado.getText().trim().isEmpty();
	}

	private void limpiarFormulario() {
		txtNombreTerminal.setText("");
		txtUbicacion.setText("");
		txtCapacidad.setText("");
		txtServicio.setText("");
		txtEstado.setText("");
	}

	private void guardarTerminalEnBaseDatos(DatosTerminalValidados datos) {
		Connection conexion = null;
		try {
			conexion = ConexionSQL.getConnection();
			conexion.setAutoCommit(false);

			String sqlInsert = "INSERT INTO dbo.terminales (nombre_terminal, ubicacion_terminal, "
					+ "capacidad_terminal, servicio_terminal, estado_terminal, id_aeropuerto) "
					+ "VALUES (?,?,?,?,?,?)";
			PreparedStatement ps = conexion.prepareStatement(sqlInsert, Statement.RETURN_GENERATED_KEYS);
			ps.setString(1, datos.nombreTerminal);
			ps.setString(2, datos.ubicacionTerminal);
			ps.setInt(3, datos.capacidadTerminal);
			ps.setString(4, datos.servicioTerminal);
			ps.setString(5, datos.estadoTerminal);
			ps.setInt(6, 1);

			ps.executeUpdate();

			int idGenerado = -1;
			try (ResultSet rs = ps.getGeneratedKeys()) {
				if (rs.next()) {
					idGenerado = rs.getInt(1);
				}
			}

			conexion.commit();

			DefaultTableModel modelo = (DefaultTableModel) tablaTerminales.getModel();
			modelo.addRow(new Object[] {
					idGenerado > 0 ? idGenerado : null,
					datos.nombreTerminal,
					datos.ubicacionTerminal,
					datos.capacidadTerminal,
					datos.servicioTerminal,
					datos.estadoTerminal
			});

			limpiarFormulario();
			JOptionPane.showMessageDialog(this, "Terminal guardada correctamente (ID: " + idGenerado + ").");
		} catch (SQLException e) {
			if (conexion != null) {
				try {
					conexion.rollback();
				} catch (SQLException exRollback) {
				}
			}
			JOptionPane.showMessageDialog(this, "Error de conexión o SQL al guardar: " + e.getMessage());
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

	private void manejarEditarTerminal() {
		Integer idTerminal = parsearIdPositivo(txtIdEditar.getText(), txtIdEditar, "editar");
		if (idTerminal == null) {
			return;
		}

		if (formularioEstaVacio()) {
			cargarTerminalEnFormulario(idTerminal);
			return;
		}

		DatosTerminalValidados datos = validarFormularioTerminal();
		if (datos == null) {
			return;
		}

		Connection conexion = null;
		try {
			conexion = ConexionSQL.getConnection();
			conexion.setAutoCommit(false);

			String sqlUpdate = "UPDATE dbo.terminales SET nombre_terminal = ?, ubicacion_terminal = ?, "
					+ "capacidad_terminal = ?, servicio_terminal = ?, estado_terminal = ? "
					+ "WHERE id_terminal = ?";
			PreparedStatement ps = conexion.prepareStatement(sqlUpdate);
			ps.setString(1, datos.nombreTerminal);
			ps.setString(2, datos.ubicacionTerminal);
			ps.setInt(3, datos.capacidadTerminal);
			ps.setString(4, datos.servicioTerminal);
			ps.setString(5, datos.estadoTerminal);
			ps.setInt(6, idTerminal);

			int filasAfectadas = ps.executeUpdate();
			if (filasAfectadas == 0) {
				conexion.rollback();
				JOptionPane.showMessageDialog(
						this,
						"No se encontró ninguna terminal con el ID " + idTerminal + ".",
						"Registro no encontrado",
						JOptionPane.WARNING_MESSAGE
				);
				return;
			}

			conexion.commit();

			DefaultTableModel modelo = (DefaultTableModel) tablaTerminales.getModel();
			for (int fila = 0; fila < modelo.getRowCount(); fila++) {
				Object valorId = modelo.getValueAt(fila, 0);
				if (valorId != null && Integer.parseInt(valorId.toString()) == idTerminal) {
					modelo.setValueAt(datos.nombreTerminal, fila, 1);
					modelo.setValueAt(datos.ubicacionTerminal, fila, 2);
					modelo.setValueAt(datos.capacidadTerminal, fila, 3);
					modelo.setValueAt(datos.servicioTerminal, fila, 4);
					modelo.setValueAt(datos.estadoTerminal, fila, 5);
					break;
				}
			}

			limpiarFormulario();
			JOptionPane.showMessageDialog(this, "Terminal actualizada correctamente (ID: " + idTerminal + ").");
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

	private void cargarTerminalEnFormulario(int idTerminal) {
		String sqlSelect = "SELECT nombre_terminal, ubicacion_terminal, capacidad_terminal, "
				+ "servicio_terminal, estado_terminal FROM dbo.terminales WHERE id_terminal = ?";
		try (Connection conexion = ConexionSQL.getConnection();
				PreparedStatement ps = conexion.prepareStatement(sqlSelect)) {
			ps.setInt(1, idTerminal);
			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					txtNombreTerminal.setText(rs.getString("nombre_terminal"));
					txtUbicacion.setText(rs.getString("ubicacion_terminal"));
					txtCapacidad.setText(String.valueOf(rs.getInt("capacidad_terminal")));
					txtServicio.setText(rs.getString("servicio_terminal"));
					txtEstado.setText(rs.getString("estado_terminal"));

					JOptionPane.showMessageDialog(
							this,
							"Datos de la terminal #" + idTerminal
									+ " cargados en el formulario. Modifícalos y pulsa Editar de nuevo."
					);
				} else {
					JOptionPane.showMessageDialog(
							this,
							"No se encontró ninguna terminal con el ID " + idTerminal + ".",
							"Registro no encontrado",
							JOptionPane.WARNING_MESSAGE
					);
				}
			}
		} catch (SQLException e) {
			JOptionPane.showMessageDialog(this, "Error al consultar la terminal: " + e.getMessage());
		}
	}

	private void manejarEliminarTerminal() {
		Integer idTerminal = parsearIdPositivo(txtIdEliminar.getText(), txtIdEliminar, "eliminar");
		if (idTerminal == null) {
			return;
		}

		int confirmacion = JOptionPane.showConfirmDialog(
				this,
				"¿Estás seguro de que deseas eliminar la terminal con ID " + idTerminal
						+ " y sus registros asociados (vuelos, aviones, pasajeros y boletos)?",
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

			// 1. Borrar boletos de pasajeros de vuelos asignados a esta terminal
			String sqlDeleteBoletos = "DELETE FROM dbo.boletos WHERE id_pasajero IN "
					+ "(SELECT id_pasajero FROM dbo.pasajeros WHERE id_vuelo IN "
					+ "(SELECT id_vuelo FROM dbo.vuelos WHERE id_terminal = ?))";
			try (PreparedStatement psBoletos = conexion.prepareStatement(sqlDeleteBoletos)) {
				psBoletos.setInt(1, idTerminal);
				psBoletos.executeUpdate();
			}

			// 2. Borrar pasajeros de vuelos asignados a esta terminal
			String sqlDeletePasajeros = "DELETE FROM dbo.pasajeros WHERE id_vuelo IN "
					+ "(SELECT id_vuelo FROM dbo.vuelos WHERE id_terminal = ?)";
			try (PreparedStatement psPasajeros = conexion.prepareStatement(sqlDeletePasajeros)) {
				psPasajeros.setInt(1, idTerminal);
				psPasajeros.executeUpdate();
			}

			// 3. Borrar aviones asignados a vuelos de esta terminal
			String sqlDeleteAviones = "DELETE FROM dbo.aviones WHERE id_vuelo IN "
					+ "(SELECT id_vuelo FROM dbo.vuelos WHERE id_terminal = ?)";
			try (PreparedStatement psAviones = conexion.prepareStatement(sqlDeleteAviones)) {
				psAviones.setInt(1, idTerminal);
				psAviones.executeUpdate();
			}

			// 4. Borrar vuelos asignados a esta terminal
			String sqlDeleteVuelos = "DELETE FROM dbo.vuelos WHERE id_terminal = ?";
			try (PreparedStatement psVuelos = conexion.prepareStatement(sqlDeleteVuelos)) {
				psVuelos.setInt(1, idTerminal);
				psVuelos.executeUpdate();
			}

			// 5. Borrar la terminal
			String sqlDeleteTerminal = "DELETE FROM dbo.terminales WHERE id_terminal = ?";
			int filasAfectadas;
			try (PreparedStatement psTerminal = conexion.prepareStatement(sqlDeleteTerminal)) {
				psTerminal.setInt(1, idTerminal);
				filasAfectadas = psTerminal.executeUpdate();
			}

			if (filasAfectadas == 0) {
				conexion.rollback();
				JOptionPane.showMessageDialog(
						this,
						"No se encontró ninguna terminal con el ID " + idTerminal + ".",
						"Registro no encontrado",
						JOptionPane.WARNING_MESSAGE
				);
				return;
			}

			conexion.commit();

			DefaultTableModel modelo = (DefaultTableModel) tablaTerminales.getModel();
			for (int fila = 0; fila < modelo.getRowCount(); fila++) {
				Object valorId = modelo.getValueAt(fila, 0);
				if (valorId != null && Integer.parseInt(valorId.toString()) == idTerminal) {
					modelo.removeRow(fila);
					break;
				}
			}

			txtIdEliminar.setText("");
			if (txtIdEditar.getText().trim().equals(String.valueOf(idTerminal))) {
				txtIdEditar.setText("");
			}

			JOptionPane.showMessageDialog(this, "Terminal eliminada correctamente (ID: " + idTerminal + ").");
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

	private void cargarTerminalesEnTabla() {
		String sql = "SELECT id_terminal, nombre_terminal, ubicacion_terminal, capacidad_terminal, "
				+ "servicio_terminal, estado_terminal FROM dbo.terminales ORDER BY id_terminal DESC";
		try (Connection conexion = ConexionSQL.getConnection();
				PreparedStatement ps = conexion.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {
			DefaultTableModel modelo = (DefaultTableModel) tablaTerminales.getModel();
			modelo.setRowCount(0);
			while (rs.next()) {
				modelo.addRow(new Object[] {
						rs.getInt("id_terminal"),
						rs.getString("nombre_terminal"),
						rs.getString("ubicacion_terminal"),
						rs.getInt("capacidad_terminal"),
						rs.getString("servicio_terminal"),
						rs.getString("estado_terminal")
				});
			}
		} catch (SQLException e) {
			JOptionPane.showMessageDialog(this, "Error al cargar las terminales: " + e.getMessage());
		}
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
		boton.setPreferredSize(new Dimension(130, 32));
		boton.setBorder(BorderFactory.createEmptyBorder(6, 12, 6, 12));
	}
}