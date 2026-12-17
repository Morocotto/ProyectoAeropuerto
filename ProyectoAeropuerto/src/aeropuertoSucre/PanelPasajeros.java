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
import java.math.BigDecimal;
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

public class PanelPasajeros extends JPanel {

	private static final long serialVersionUID = 1L;

	private JTextField txtPasajero;
	private JTextField txtCiPasajero;
	private JTextField txtTipoEquipaje;
	private JTextField txtPeso;
	private JTextField txtIdVuelo;
	private JTextField txtIdEditar;
	private JTextField txtIdEliminar;
	private JTable tablaPasajeros;

	public PanelPasajeros() {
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

		JLabel lblTitulo = new JLabel("GESTIÓN DE PASAJEROS");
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
				"Datos del Pasajero",
				TitledBorder.LEFT,
				TitledBorder.TOP,
				new Font("SansSerif", Font.PLAIN, 12),
				textoSecundario
		);
		panelFormulario.setBorder(BorderFactory.createCompoundBorder(
				bordeFormulario,
				BorderFactory.createEmptyBorder(14, 14, 14, 14)
		));

		txtPasajero = new JTextField();
		estilizarCampoTexto(txtPasajero, fondoCampo, textoPrincipal, colorBorde);

		txtCiPasajero = new JTextField();
		estilizarCampoTexto(txtCiPasajero, fondoCampo, textoPrincipal, colorBorde);

		txtTipoEquipaje = new JTextField();
		estilizarCampoTexto(txtTipoEquipaje, fondoCampo, textoPrincipal, colorBorde);

		txtPeso = new JTextField();
		estilizarCampoTexto(txtPeso, fondoCampo, textoPrincipal, colorBorde);

		txtIdVuelo = new JTextField();
		estilizarCampoTexto(txtIdVuelo, fondoCampo, textoPrincipal, colorBorde);

		agregarFilaFormulario(panelFormulario, 0, "Pasajero:", txtPasajero, textoSecundario, 0.0);
		agregarFilaFormulario(panelFormulario, 1, "CI Pasajero:", txtCiPasajero, textoSecundario, 0.0);
		agregarFilaFormulario(panelFormulario, 2, "Tipo Equipaje:", txtTipoEquipaje, textoSecundario, 0.0);
		agregarFilaFormulario(panelFormulario, 3, "Peso (kg):", txtPeso, textoSecundario, 0.0);
		agregarFilaFormulario(panelFormulario, 4, "ID Vuelo:", txtIdVuelo, textoSecundario, 1.0);

		JPanel panelBotonesForm = new JPanel(new GridLayout(1, 1, 0, 0));
		panelBotonesForm.setBackground(fondoTarjeta);

		JButton btnGuardar = new JButton("Guardar");
		btnGuardar.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				DatosPasajeroValidados datos = validarFormularioPasajero();
				if (datos != null) {
					guardarPasajeroEnBaseDatos(datos);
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
				"Listado de Pasajeros",
				TitledBorder.LEFT,
				TitledBorder.TOP,
				new Font("SansSerif", Font.PLAIN, 12),
				textoSecundario
		);
		panelTabla.setBorder(BorderFactory.createCompoundBorder(
				bordeTabla,
				BorderFactory.createEmptyBorder(10, 12, 12, 12)
		));

		String[] columnas = { "ID", "Pasajero", "CI Pasajero", "Tipo Equipaje", "Peso (kg)", "ID Vuelo" };
		DefaultTableModel modeloTabla = new DefaultTableModel(new Object[][] {}, columnas) {
			private static final long serialVersionUID = 1L;

			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};
		tablaPasajeros = new JTable(modeloTabla);
		tablaPasajeros.setFillsViewportHeight(true);
		tablaPasajeros.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
		tablaPasajeros.setDragEnabled(false);
		tablaPasajeros.setBackground(fondoTarjeta);
		tablaPasajeros.setForeground(textoPrincipal);
		tablaPasajeros.setGridColor(colorBorde);
		tablaPasajeros.setRowHeight(26);
		tablaPasajeros.setFont(new Font("SansSerif", Font.PLAIN, 12));
		tablaPasajeros.getTableHeader().setReorderingAllowed(false);
		tablaPasajeros.getTableHeader().setResizingAllowed(false);
		tablaPasajeros.getTableHeader().setBackground(fondoPrincipal);
		tablaPasajeros.getTableHeader().setForeground(textoPrincipal);
		tablaPasajeros.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 12));

		int[] anchos = { 50, 170, 120, 140, 100, 80 };
		for (int i = 0; i < anchos.length && i < tablaPasajeros.getColumnModel().getColumnCount(); i++) {
			tablaPasajeros.getColumnModel().getColumn(i).setPreferredWidth(anchos[i]);
		}

		JScrollPane scrollPane = new JScrollPane(tablaPasajeros);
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
				manejarEditarPasajero();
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
				manejarEliminarPasajero();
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

		cargarPasajerosEnTabla();
	}

	private static class DatosPasajeroValidados {
		final String nombresPasajero;
		final String cedulaPasajero;
		final String tipoEquipaje;
		final BigDecimal pesoEquipaje;
		final int idVuelo;

		DatosPasajeroValidados(String nombresPasajero, String cedulaPasajero, String tipoEquipaje,
				BigDecimal pesoEquipaje, int idVuelo) {
			this.nombresPasajero = nombresPasajero;
			this.cedulaPasajero = cedulaPasajero;
			this.tipoEquipaje = tipoEquipaje;
			this.pesoEquipaje = pesoEquipaje;
			this.idVuelo = idVuelo;
		}
	}

	private DatosPasajeroValidados validarFormularioPasajero() {
		String pasajero = txtPasajero.getText().trim();
		String ciPasajero = txtCiPasajero.getText().trim();
		String tipoEquipaje = txtTipoEquipaje.getText().trim();
		String pesoTexto = txtPeso.getText().trim();
		String idVueloTexto = txtIdVuelo.getText().trim();

		if (pasajero.isEmpty() || ciPasajero.isEmpty() || tipoEquipaje.isEmpty()
				|| pesoTexto.isEmpty() || idVueloTexto.isEmpty()) {
			JOptionPane.showMessageDialog(
					PanelPasajeros.this,
					"Por favor completa todos los campos.",
					"Campos incompletos",
					JOptionPane.WARNING_MESSAGE
			);
			return null;
		}

		if (pasajero.length() > 120) {
			JOptionPane.showMessageDialog(
					PanelPasajeros.this,
					"El nombre del pasajero debe tener máximo 120 caracteres.",
					"Nombre inválido",
					JOptionPane.WARNING_MESSAGE
			);
			txtPasajero.requestFocusInWindow();
			return null;
		}

		if (ciPasajero.length() > 25) {
			JOptionPane.showMessageDialog(
					PanelPasajeros.this,
					"La cédula debe tener máximo 25 caracteres.",
					"Cédula inválida",
					JOptionPane.WARNING_MESSAGE
			);
			txtCiPasajero.requestFocusInWindow();
			return null;
		}

		if (tipoEquipaje.length() > 50) {
			JOptionPane.showMessageDialog(
					PanelPasajeros.this,
					"El tipo de equipaje debe tener máximo 50 caracteres.",
					"Equipaje inválido",
					JOptionPane.WARNING_MESSAGE
			);
			txtTipoEquipaje.requestFocusInWindow();
			return null;
		}

		BigDecimal peso;
		try {
			peso = new BigDecimal(pesoTexto.replace(',', '.'));
		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(
					PanelPasajeros.this,
					"El peso debe ser un número válido (ej. 15.50).",
					"Peso inválido",
					JOptionPane.WARNING_MESSAGE
			);
			txtPeso.requestFocusInWindow();
			return null;
		}

		if (peso.compareTo(BigDecimal.ZERO) < 0 || peso.compareTo(new BigDecimal("9999.99")) > 0) {
			JOptionPane.showMessageDialog(
					PanelPasajeros.this,
					"El peso debe estar entre 0 y 9999.99 kg.",
					"Peso fuera de rango",
					JOptionPane.WARNING_MESSAGE
			);
			txtPeso.requestFocusInWindow();
			return null;
		}

		int idVuelo;
		try {
			idVuelo = Integer.parseInt(idVueloTexto);
		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(
					PanelPasajeros.this,
					"El ID de vuelo debe ser un número entero válido.",
					"ID de vuelo inválido",
					JOptionPane.WARNING_MESSAGE
			);
			txtIdVuelo.requestFocusInWindow();
			return null;
		}

		if (idVuelo <= 0) {
			JOptionPane.showMessageDialog(
					PanelPasajeros.this,
					"El ID de vuelo debe ser mayor que 0.",
					"ID de vuelo inválido",
					JOptionPane.WARNING_MESSAGE
			);
			txtIdVuelo.requestFocusInWindow();
			return null;
		}

		return new DatosPasajeroValidados(pasajero, ciPasajero, tipoEquipaje, peso, idVuelo);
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
		return txtPasajero.getText().trim().isEmpty()
				&& txtCiPasajero.getText().trim().isEmpty()
				&& txtTipoEquipaje.getText().trim().isEmpty()
				&& txtPeso.getText().trim().isEmpty()
				&& txtIdVuelo.getText().trim().isEmpty();
	}

	private void limpiarFormulario() {
		txtPasajero.setText("");
		txtCiPasajero.setText("");
		txtTipoEquipaje.setText("");
		txtPeso.setText("");
		txtIdVuelo.setText("");
	}

	private void guardarPasajeroEnBaseDatos(DatosPasajeroValidados datos) {
		Connection conexion = null;
		try {
			conexion = ConexionSQL.getConnection();
			conexion.setAutoCommit(false);

			String sqlInsert = "INSERT INTO dbo.pasajeros (nombres_pasajero, cedula_pasajero, "
					+ "tipo_equipaje_pasajero, peso_equipaje_pasajero, id_vuelo) VALUES (?,?,?,?,?)";
			PreparedStatement ps = conexion.prepareStatement(sqlInsert, Statement.RETURN_GENERATED_KEYS);
			ps.setString(1, datos.nombresPasajero);
			ps.setString(2, datos.cedulaPasajero);
			ps.setString(3, datos.tipoEquipaje);
			ps.setBigDecimal(4, datos.pesoEquipaje);
			ps.setInt(5, datos.idVuelo);

			ps.executeUpdate();

			int idGenerado = -1;
			try (ResultSet rs = ps.getGeneratedKeys()) {
				if (rs.next()) {
					idGenerado = rs.getInt(1);
				}
			}

			conexion.commit();

			DefaultTableModel modelo = (DefaultTableModel) tablaPasajeros.getModel();
			modelo.addRow(new Object[] {
					idGenerado > 0 ? idGenerado : null,
					datos.nombresPasajero,
					datos.cedulaPasajero,
					datos.tipoEquipaje,
					datos.pesoEquipaje,
					datos.idVuelo
			});

			limpiarFormulario();
			JOptionPane.showMessageDialog(this, "Pasajero guardado correctamente (ID: " + idGenerado + ").");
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

	private void manejarEditarPasajero() {
		Integer idPasajero = parsearIdPositivo(txtIdEditar.getText(), txtIdEditar, "editar");
		if (idPasajero == null) {
			return;
		}

		if (formularioEstaVacio()) {
			cargarPasajeroEnFormulario(idPasajero);
			return;
		}

		DatosPasajeroValidados datos = validarFormularioPasajero();
		if (datos == null) {
			return;
		}

		Connection conexion = null;
		try {
			conexion = ConexionSQL.getConnection();
			conexion.setAutoCommit(false);

			String sqlUpdate = "UPDATE dbo.pasajeros SET nombres_pasajero = ?, cedula_pasajero = ?, "
					+ "tipo_equipaje_pasajero = ?, peso_equipaje_pasajero = ?, id_vuelo = ? "
					+ "WHERE id_pasajero = ?";
			PreparedStatement ps = conexion.prepareStatement(sqlUpdate);
			ps.setString(1, datos.nombresPasajero);
			ps.setString(2, datos.cedulaPasajero);
			ps.setString(3, datos.tipoEquipaje);
			ps.setBigDecimal(4, datos.pesoEquipaje);
			ps.setInt(5, datos.idVuelo);
			ps.setInt(6, idPasajero);

			int filasAfectadas = ps.executeUpdate();
			if (filasAfectadas == 0) {
				conexion.rollback();
				JOptionPane.showMessageDialog(
						this,
						"No se encontró ningún pasajero con el ID " + idPasajero + ".",
						"Registro no encontrado",
						JOptionPane.WARNING_MESSAGE
				);
				return;
			}

			conexion.commit();

			DefaultTableModel modelo = (DefaultTableModel) tablaPasajeros.getModel();
			for (int fila = 0; fila < modelo.getRowCount(); fila++) {
				Object valorId = modelo.getValueAt(fila, 0);
				if (valorId != null && Integer.parseInt(valorId.toString()) == idPasajero) {
					modelo.setValueAt(datos.nombresPasajero, fila, 1);
					modelo.setValueAt(datos.cedulaPasajero, fila, 2);
					modelo.setValueAt(datos.tipoEquipaje, fila, 3);
					modelo.setValueAt(datos.pesoEquipaje, fila, 4);
					modelo.setValueAt(datos.idVuelo, fila, 5);
					break;
				}
			}

			limpiarFormulario();
			JOptionPane.showMessageDialog(this, "Pasajero actualizado correctamente (ID: " + idPasajero + ").");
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

	private void cargarPasajeroEnFormulario(int idPasajero) {
		String sqlSelect = "SELECT nombres_pasajero, cedula_pasajero, tipo_equipaje_pasajero, "
				+ "peso_equipaje_pasajero, id_vuelo FROM dbo.pasajeros WHERE id_pasajero = ?";
		try (Connection conexion = ConexionSQL.getConnection();
				PreparedStatement ps = conexion.prepareStatement(sqlSelect)) {
			ps.setInt(1, idPasajero);
			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					txtPasajero.setText(rs.getString("nombres_pasajero"));
					txtCiPasajero.setText(rs.getString("cedula_pasajero"));
					txtTipoEquipaje.setText(rs.getString("tipo_equipaje_pasajero"));
					BigDecimal peso = rs.getBigDecimal("peso_equipaje_pasajero");
					txtPeso.setText(peso != null ? peso.toString() : "");
					txtIdVuelo.setText(String.valueOf(rs.getInt("id_vuelo")));

					JOptionPane.showMessageDialog(
							this,
							"Datos del pasajero #" + idPasajero
									+ " cargados en el formulario. Modifícalos y pulsa Editar de nuevo."
					);
				} else {
					JOptionPane.showMessageDialog(
							this,
							"No se encontró ningún pasajero con el ID " + idPasajero + ".",
							"Registro no encontrado",
							JOptionPane.WARNING_MESSAGE
					);
				}
			}
		} catch (SQLException e) {
			JOptionPane.showMessageDialog(this, "Error al consultar el pasajero: " + e.getMessage());
		}
	}

	private void manejarEliminarPasajero() {
		Integer idPasajero = parsearIdPositivo(txtIdEliminar.getText(), txtIdEliminar, "eliminar");
		if (idPasajero == null) {
			return;
		}

		int confirmacion = JOptionPane.showConfirmDialog(
				this,
				"¿Estás seguro de que deseas eliminar el pasajero con ID " + idPasajero
						+ " y sus boletos asociados?",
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

			String sqlDeleteBoletos = "DELETE FROM dbo.boletos WHERE id_pasajero = ?";
			try (PreparedStatement psBoletos = conexion.prepareStatement(sqlDeleteBoletos)) {
				psBoletos.setInt(1, idPasajero);
				psBoletos.executeUpdate();
			}

			String sqlDeletePasajero = "DELETE FROM dbo.pasajeros WHERE id_pasajero = ?";
			int filasAfectadas;
			try (PreparedStatement psPasajero = conexion.prepareStatement(sqlDeletePasajero)) {
				psPasajero.setInt(1, idPasajero);
				filasAfectadas = psPasajero.executeUpdate();
			}

			if (filasAfectadas == 0) {
				conexion.rollback();
				JOptionPane.showMessageDialog(
						this,
						"No se encontró ningún pasajero con el ID " + idPasajero + ".",
						"Registro no encontrado",
						JOptionPane.WARNING_MESSAGE
				);
				return;
			}

			conexion.commit();

			DefaultTableModel modelo = (DefaultTableModel) tablaPasajeros.getModel();
			for (int fila = 0; fila < modelo.getRowCount(); fila++) {
				Object valorId = modelo.getValueAt(fila, 0);
				if (valorId != null && Integer.parseInt(valorId.toString()) == idPasajero) {
					modelo.removeRow(fila);
					break;
				}
			}

			txtIdEliminar.setText("");
			if (txtIdEditar.getText().trim().equals(String.valueOf(idPasajero))) {
				txtIdEditar.setText("");
			}

			JOptionPane.showMessageDialog(this, "Pasajero eliminado correctamente (ID: " + idPasajero + ").");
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

	private void cargarPasajerosEnTabla() {
		String sql = "SELECT id_pasajero, nombres_pasajero, cedula_pasajero, tipo_equipaje_pasajero, "
				+ "peso_equipaje_pasajero, id_vuelo FROM dbo.pasajeros ORDER BY id_pasajero DESC";
		try (Connection conexion = ConexionSQL.getConnection();
				PreparedStatement ps = conexion.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {
			DefaultTableModel modelo = (DefaultTableModel) tablaPasajeros.getModel();
			modelo.setRowCount(0);
			while (rs.next()) {
				modelo.addRow(new Object[] {
						rs.getInt("id_pasajero"),
						rs.getString("nombres_pasajero"),
						rs.getString("cedula_pasajero"),
						rs.getString("tipo_equipaje_pasajero"),
						rs.getBigDecimal("peso_equipaje_pasajero"),
						rs.getInt("id_vuelo")
				});
			}
		} catch (SQLException e) {
			JOptionPane.showMessageDialog(this, "Error al cargar los pasajeros: " + e.getMessage());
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
		boton.setPreferredSize(new Dimension(115, 32));
		boton.setBorder(BorderFactory.createEmptyBorder(6, 12, 6, 12));
	}
}