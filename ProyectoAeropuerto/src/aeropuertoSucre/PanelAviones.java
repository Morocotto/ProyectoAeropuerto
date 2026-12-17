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
import java.sql.Types;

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

public class PanelAviones extends JPanel {

	private static final long serialVersionUID = 1L;

	private JTextField txtMatricula;
	private JTextField txtAerolinea;
	private JTextField txtTipoAvion;
	private JTextField txtCapacidad;
	private JTextField txtModelo;
	private JTextField txtEstado;
	private JTextField txtIdVuelo;
	private JTextField txtIdEditar;
	private JTextField txtIdEliminar;
	private JTable tablaAviones;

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

		txtIdVuelo = new JTextField();
		estilizarCampoTexto(txtIdVuelo, fondoCampo, textoPrincipal, colorBorde);

		agregarFilaFormulario(panelFormulario, 0, "Matrícula:", txtMatricula, textoSecundario, 0.0);
		agregarFilaFormulario(panelFormulario, 1, "Aerolínea:", txtAerolinea, textoSecundario, 0.0);
		agregarFilaFormulario(panelFormulario, 2, "Tipo de Avión:", txtTipoAvion, textoSecundario, 0.0);
		agregarFilaFormulario(panelFormulario, 3, "Capacidad:", txtCapacidad, textoSecundario, 0.0);
		agregarFilaFormulario(panelFormulario, 4, "Modelo:", txtModelo, textoSecundario, 0.0);
		agregarFilaFormulario(panelFormulario, 5, "Estado:", txtEstado, textoSecundario, 0.0);
		agregarFilaFormulario(panelFormulario, 6, "ID Vuelo (opc.):", txtIdVuelo, textoSecundario, 1.0);

		JPanel panelBotonesForm = new JPanel(new GridLayout(1, 1, 0, 0));
		panelBotonesForm.setBackground(fondoTarjeta);

		JButton btnGuardar = new JButton("Guardar");
		btnGuardar.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				DatosAvionValidados datos = validarFormularioAvion();
				if (datos != null) {
					guardarAvionEnBaseDatos(datos);
				}
			}
		});
		estilizarBoton(btnGuardar, acentoAzul, textoPrincipal);

		panelBotonesForm.add(btnGuardar);

		GridBagConstraints gbcBotonesForm = new GridBagConstraints();
		gbcBotonesForm.gridx = 0;
		gbcBotonesForm.gridy = 7;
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

		String[] columnas = {
				"ID", "Matrícula", "Aerolínea", "Tipo de Avión", "Capacidad", "Modelo", "Estado", "ID Vuelo"
		};
		DefaultTableModel modeloTabla = new DefaultTableModel(new Object[][] {}, columnas) {
			private static final long serialVersionUID = 1L;

			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};
		tablaAviones = new JTable(modeloTabla);
		tablaAviones.setFillsViewportHeight(true);
		tablaAviones.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
		tablaAviones.setDragEnabled(false);
		tablaAviones.setBackground(fondoTarjeta);
		tablaAviones.setForeground(textoPrincipal);
		tablaAviones.setGridColor(colorBorde);
		tablaAviones.setRowHeight(26);
		tablaAviones.setFont(new Font("SansSerif", Font.PLAIN, 12));
		tablaAviones.getTableHeader().setReorderingAllowed(false);
		tablaAviones.getTableHeader().setResizingAllowed(false);
		tablaAviones.getTableHeader().setBackground(fondoPrincipal);
		tablaAviones.getTableHeader().setForeground(textoPrincipal);
		tablaAviones.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 12));

		int[] anchos = { 50, 110, 140, 130, 95, 120, 110, 85 };
		for (int i = 0; i < anchos.length && i < tablaAviones.getColumnModel().getColumnCount(); i++) {
			tablaAviones.getColumnModel().getColumn(i).setPreferredWidth(anchos[i]);
		}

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
		btnEditar.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				manejarEditarAvion();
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
				manejarEliminarAvion();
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

		cargarAvionesEnTabla();
	}

	private static class DatosAvionValidados {
		final String matriculaAvion;
		final String aerolineaAvion;
		final String tipoAvion;
		final int capacidadAvion;
		final String modeloAvion;
		final String estadoAvion;
		final Integer idVuelo;

		DatosAvionValidados(String matriculaAvion, String aerolineaAvion, String tipoAvion,
				int capacidadAvion, String modeloAvion, String estadoAvion, Integer idVuelo) {
			this.matriculaAvion = matriculaAvion;
			this.aerolineaAvion = aerolineaAvion;
			this.tipoAvion = tipoAvion;
			this.capacidadAvion = capacidadAvion;
			this.modeloAvion = modeloAvion;
			this.estadoAvion = estadoAvion;
			this.idVuelo = idVuelo;
		}
	}

	private DatosAvionValidados validarFormularioAvion() {
		String matricula = txtMatricula.getText().trim();
		String aerolinea = txtAerolinea.getText().trim();
		String tipoAvion = txtTipoAvion.getText().trim();
		String capacidadTexto = txtCapacidad.getText().trim();
		String modelo = txtModelo.getText().trim();
		String estado = txtEstado.getText().trim();
		String idVueloTexto = txtIdVuelo.getText().trim();

		if (matricula.isEmpty() || aerolinea.isEmpty() || tipoAvion.isEmpty()
				|| capacidadTexto.isEmpty() || modelo.isEmpty() || estado.isEmpty()) {
			JOptionPane.showMessageDialog(
					PanelAviones.this,
					"Por favor completa todos los campos obligatorios.",
					"Campos incompletos",
					JOptionPane.WARNING_MESSAGE
			);
			return null;
		}

		if (matricula.length() > 30) {
			JOptionPane.showMessageDialog(
					PanelAviones.this,
					"La matrícula debe tener máximo 30 caracteres.",
					"Matrícula inválida",
					JOptionPane.WARNING_MESSAGE
			);
			txtMatricula.requestFocusInWindow();
			return null;
		}

		if (aerolinea.length() > 100) {
			JOptionPane.showMessageDialog(
					PanelAviones.this,
					"La aerolínea debe tener máximo 100 caracteres.",
					"Aerolínea inválida",
					JOptionPane.WARNING_MESSAGE
			);
			txtAerolinea.requestFocusInWindow();
			return null;
		}

		if (tipoAvion.length() > 60) {
			JOptionPane.showMessageDialog(
					PanelAviones.this,
					"El tipo de avión debe tener máximo 60 caracteres.",
					"Tipo de avión inválido",
					JOptionPane.WARNING_MESSAGE
			);
			txtTipoAvion.requestFocusInWindow();
			return null;
		}

		if (modelo.length() > 60) {
			JOptionPane.showMessageDialog(
					PanelAviones.this,
					"El modelo debe tener máximo 60 caracteres.",
					"Modelo inválido",
					JOptionPane.WARNING_MESSAGE
			);
			txtModelo.requestFocusInWindow();
			return null;
		}

		int capacidad;
		try {
			capacidad = Integer.parseInt(capacidadTexto);
		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(
					PanelAviones.this,
					"La capacidad debe ser un número entero válido.",
					"Capacidad inválida",
					JOptionPane.WARNING_MESSAGE
			);
			txtCapacidad.requestFocusInWindow();
			return null;
		}

		if (capacidad <= 0) {
			JOptionPane.showMessageDialog(
					PanelAviones.this,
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
					PanelAviones.this,
					"Los únicos estados válidos son: 'activo', 'inactivo' o 'mantenimiento'.",
					"Estado inválido",
					JOptionPane.WARNING_MESSAGE
			);
			txtEstado.requestFocusInWindow();
			return null;
		}

		Integer idVuelo = null;
		if (!idVueloTexto.isEmpty()) {
			try {
				int parsedId = Integer.parseInt(idVueloTexto);
				if (parsedId <= 0) {
					JOptionPane.showMessageDialog(
							PanelAviones.this,
							"El ID de vuelo debe ser mayor que 0.",
							"ID de vuelo inválido",
							JOptionPane.WARNING_MESSAGE
					);
					txtIdVuelo.requestFocusInWindow();
					return null;
				}
				idVuelo = parsedId;
			} catch (NumberFormatException ex) {
				JOptionPane.showMessageDialog(
						PanelAviones.this,
						"El ID de vuelo debe ser un número entero válido.",
						"ID de vuelo inválido",
						JOptionPane.WARNING_MESSAGE
				);
				txtIdVuelo.requestFocusInWindow();
				return null;
			}
		}

		return new DatosAvionValidados(
				matricula,
				aerolinea,
				tipoAvion,
				capacidad,
				modelo,
				estadoNormalizado,
				idVuelo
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
		return txtMatricula.getText().trim().isEmpty()
				&& txtAerolinea.getText().trim().isEmpty()
				&& txtTipoAvion.getText().trim().isEmpty()
				&& txtCapacidad.getText().trim().isEmpty()
				&& txtModelo.getText().trim().isEmpty()
				&& txtEstado.getText().trim().isEmpty()
				&& txtIdVuelo.getText().trim().isEmpty();
	}

	private void limpiarFormulario() {
		txtMatricula.setText("");
		txtAerolinea.setText("");
		txtTipoAvion.setText("");
		txtCapacidad.setText("");
		txtModelo.setText("");
		txtEstado.setText("");
		txtIdVuelo.setText("");
	}

	private void guardarAvionEnBaseDatos(DatosAvionValidados datos) {
		Connection conexion = null;
		try {
			conexion = ConexionSQL.getConnection();
			conexion.setAutoCommit(false);

			String sqlInsert = "INSERT INTO dbo.aviones (matricula_avion, aerolinea_avion, tipo_avion, "
					+ "capacidad_avion, modelo_avion, estado_avion, id_vuelo) VALUES (?,?,?,?,?,?,?)";
			PreparedStatement ps = conexion.prepareStatement(sqlInsert, Statement.RETURN_GENERATED_KEYS);
			ps.setString(1, datos.matriculaAvion);
			ps.setString(2, datos.aerolineaAvion);
			ps.setString(3, datos.tipoAvion);
			ps.setInt(4, datos.capacidadAvion);
			ps.setString(5, datos.modeloAvion);
			ps.setString(6, datos.estadoAvion);
			if (datos.idVuelo != null) {
				ps.setInt(7, datos.idVuelo);
			} else {
				ps.setNull(7, Types.INTEGER);
			}

			ps.executeUpdate();

			int idGenerado = -1;
			try (ResultSet rs = ps.getGeneratedKeys()) {
				if (rs.next()) {
					idGenerado = rs.getInt(1);
				}
			}

			conexion.commit();

			DefaultTableModel modelo = (DefaultTableModel) tablaAviones.getModel();
			modelo.addRow(new Object[] {
					idGenerado > 0 ? idGenerado : null,
					datos.matriculaAvion,
					datos.aerolineaAvion,
					datos.tipoAvion,
					datos.capacidadAvion,
					datos.modeloAvion,
					datos.estadoAvion,
					datos.idVuelo
			});

			limpiarFormulario();
			JOptionPane.showMessageDialog(this, "Avión guardado correctamente (ID: " + idGenerado + ").");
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

	private void manejarEditarAvion() {
		Integer idAvion = parsearIdPositivo(txtIdEditar.getText(), txtIdEditar, "editar");
		if (idAvion == null) {
			return;
		}

		if (formularioEstaVacio()) {
			cargarAvionEnFormulario(idAvion);
			return;
		}

		DatosAvionValidados datos = validarFormularioAvion();
		if (datos == null) {
			return;
		}

		Connection conexion = null;
		try {
			conexion = ConexionSQL.getConnection();
			conexion.setAutoCommit(false);

			String sqlUpdate = "UPDATE dbo.aviones SET matricula_avion = ?, aerolinea_avion = ?, "
					+ "tipo_avion = ?, capacidad_avion = ?, modelo_avion = ?, estado_avion = ?, "
					+ "id_vuelo = ? WHERE id_avion = ?";
			PreparedStatement ps = conexion.prepareStatement(sqlUpdate);
			ps.setString(1, datos.matriculaAvion);
			ps.setString(2, datos.aerolineaAvion);
			ps.setString(3, datos.tipoAvion);
			ps.setInt(4, datos.capacidadAvion);
			ps.setString(5, datos.modeloAvion);
			ps.setString(6, datos.estadoAvion);
			if (datos.idVuelo != null) {
				ps.setInt(7, datos.idVuelo);
			} else {
				ps.setNull(7, Types.INTEGER);
			}
			ps.setInt(8, idAvion);

			int filasAfectadas = ps.executeUpdate();
			if (filasAfectadas == 0) {
				conexion.rollback();
				JOptionPane.showMessageDialog(
						this,
						"No se encontró ningún avión con el ID " + idAvion + ".",
						"Registro no encontrado",
						JOptionPane.WARNING_MESSAGE
				);
				return;
			}

			conexion.commit();

			DefaultTableModel modelo = (DefaultTableModel) tablaAviones.getModel();
			for (int fila = 0; fila < modelo.getRowCount(); fila++) {
				Object valorId = modelo.getValueAt(fila, 0);
				if (valorId != null && Integer.parseInt(valorId.toString()) == idAvion) {
					modelo.setValueAt(datos.matriculaAvion, fila, 1);
					modelo.setValueAt(datos.aerolineaAvion, fila, 2);
					modelo.setValueAt(datos.tipoAvion, fila, 3);
					modelo.setValueAt(datos.capacidadAvion, fila, 4);
					modelo.setValueAt(datos.modeloAvion, fila, 5);
					modelo.setValueAt(datos.estadoAvion, fila, 6);
					modelo.setValueAt(datos.idVuelo, fila, 7);
					break;
				}
			}

			limpiarFormulario();
			JOptionPane.showMessageDialog(this, "Avión actualizado correctamente (ID: " + idAvion + ").");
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

	private void cargarAvionEnFormulario(int idAvion) {
		String sqlSelect = "SELECT matricula_avion, aerolinea_avion, tipo_avion, capacidad_avion, "
				+ "modelo_avion, estado_avion, id_vuelo FROM dbo.aviones WHERE id_avion = ?";
		try (Connection conexion = ConexionSQL.getConnection();
				PreparedStatement ps = conexion.prepareStatement(sqlSelect)) {
			ps.setInt(1, idAvion);
			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					txtMatricula.setText(rs.getString("matricula_avion"));
					txtAerolinea.setText(rs.getString("aerolinea_avion"));
					txtTipoAvion.setText(rs.getString("tipo_avion"));
					txtCapacidad.setText(String.valueOf(rs.getInt("capacidad_avion")));
					txtModelo.setText(rs.getString("modelo_avion"));
					txtEstado.setText(rs.getString("estado_avion"));

					int vueloId = rs.getInt("id_vuelo");
					txtIdVuelo.setText(rs.wasNull() ? "" : String.valueOf(vueloId));

					JOptionPane.showMessageDialog(
							this,
							"Datos del avión #" + idAvion
									+ " cargados en el formulario. Modifícalos y pulsa Editar de nuevo."
					);
				} else {
					JOptionPane.showMessageDialog(
							this,
							"No se encontró ningún avión con el ID " + idAvion + ".",
							"Registro no encontrado",
							JOptionPane.WARNING_MESSAGE
					);
				}
			}
		} catch (SQLException e) {
			JOptionPane.showMessageDialog(this, "Error al consultar el avión: " + e.getMessage());
		}
	}

	private void manejarEliminarAvion() {
		Integer idAvion = parsearIdPositivo(txtIdEliminar.getText(), txtIdEliminar, "eliminar");
		if (idAvion == null) {
			return;
		}

		int confirmacion = JOptionPane.showConfirmDialog(
				this,
				"¿Estás seguro de que deseas eliminar el avión con ID " + idAvion + "?",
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

			String sqlDelete = "DELETE FROM dbo.aviones WHERE id_avion = ?";
			int filasAfectadas;
			try (PreparedStatement ps = conexion.prepareStatement(sqlDelete)) {
				ps.setInt(1, idAvion);
				filasAfectadas = ps.executeUpdate();
			}

			if (filasAfectadas == 0) {
				conexion.rollback();
				JOptionPane.showMessageDialog(
						this,
						"No se encontró ningún avión con el ID " + idAvion + ".",
						"Registro no encontrado",
						JOptionPane.WARNING_MESSAGE
				);
				return;
			}

			conexion.commit();

			DefaultTableModel modelo = (DefaultTableModel) tablaAviones.getModel();
			for (int fila = 0; fila < modelo.getRowCount(); fila++) {
				Object valorId = modelo.getValueAt(fila, 0);
				if (valorId != null && Integer.parseInt(valorId.toString()) == idAvion) {
					modelo.removeRow(fila);
					break;
				}
			}

			txtIdEliminar.setText("");
			if (txtIdEditar.getText().trim().equals(String.valueOf(idAvion))) {
				txtIdEditar.setText("");
			}

			JOptionPane.showMessageDialog(this, "Avión eliminado correctamente (ID: " + idAvion + ").");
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

	private void cargarAvionesEnTabla() {
		String sql = "SELECT id_avion, matricula_avion, aerolinea_avion, tipo_avion, capacidad_avion, "
				+ "modelo_avion, estado_avion, id_vuelo FROM dbo.aviones ORDER BY id_avion DESC";
		try (Connection conexion = ConexionSQL.getConnection();
				PreparedStatement ps = conexion.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {
			DefaultTableModel modelo = (DefaultTableModel) tablaAviones.getModel();
			modelo.setRowCount(0);
			while (rs.next()) {
				int vueloId = rs.getInt("id_vuelo");
				Integer vueloObj = rs.wasNull() ? null : vueloId;
				modelo.addRow(new Object[] {
						rs.getInt("id_avion"),
						rs.getString("matricula_avion"),
						rs.getString("aerolinea_avion"),
						rs.getString("tipo_avion"),
						rs.getInt("capacidad_avion"),
						rs.getString("modelo_avion"),
						rs.getString("estado_avion"),
						vueloObj
				});
			}
		} catch (SQLException e) {
			JOptionPane.showMessageDialog(this, "Error al cargar los aviones: " + e.getMessage());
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
		boton.setPreferredSize(new Dimension(120, 32));
		boton.setBorder(BorderFactory.createEmptyBorder(6, 12, 6, 12));
	}
}