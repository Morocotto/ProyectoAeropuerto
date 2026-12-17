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

public class PanelBoletos extends JPanel {

	private static final long serialVersionUID = 1L;

	private JTextField txtCodigoBoleto;
	private JTextField txtReserva;
	private JTextField txtFechaEmision;
	private JTextField txtPrecioAsiento;
	private JTextField txtEstado;
	private JTextField txtIdPasajero;
	private JTextField txtIdEditar;
	private JTextField txtIdCancelar;
	private JTable tablaBoletos;

	public PanelBoletos() {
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

		JLabel lblTitulo = new JLabel("GESTIÓN DE BOLETOS");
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
				"Datos del Boleto",
				TitledBorder.LEFT,
				TitledBorder.TOP,
				new Font("SansSerif", Font.PLAIN, 12),
				textoSecundario
		);
		panelFormulario.setBorder(BorderFactory.createCompoundBorder(
				bordeFormulario,
				BorderFactory.createEmptyBorder(14, 14, 14, 14)
		));

		txtCodigoBoleto = new JTextField();
		estilizarCampoTexto(txtCodigoBoleto, fondoCampo, textoPrincipal, colorBorde);

		txtReserva = new JTextField();
		estilizarCampoTexto(txtReserva, fondoCampo, textoPrincipal, colorBorde);

		txtFechaEmision = new JTextField();
		estilizarCampoTexto(txtFechaEmision, fondoCampo, textoPrincipal, colorBorde);

		txtPrecioAsiento = new JTextField();
		estilizarCampoTexto(txtPrecioAsiento, fondoCampo, textoPrincipal, colorBorde);

		txtEstado = new JTextField();
		estilizarCampoTexto(txtEstado, fondoCampo, textoPrincipal, colorBorde);

		txtIdPasajero = new JTextField();
		estilizarCampoTexto(txtIdPasajero, fondoCampo, textoPrincipal, colorBorde);

		agregarFilaFormulario(panelFormulario, 0, "Código Boleto:", txtCodigoBoleto, textoSecundario, 0.0);
		agregarFilaFormulario(panelFormulario, 1, "Reserva:", txtReserva, textoSecundario, 0.0);
		agregarFilaFormulario(panelFormulario, 2, "Fecha Emisión:", txtFechaEmision, textoSecundario, 0.0);
		agregarFilaFormulario(panelFormulario, 3, "Precio Asiento:", txtPrecioAsiento, textoSecundario, 0.0);
		agregarFilaFormulario(panelFormulario, 4, "Estado:", txtEstado, textoSecundario, 0.0);
		agregarFilaFormulario(panelFormulario, 5, "ID Pasajero:", txtIdPasajero, textoSecundario, 1.0);

		JPanel panelBotonesForm = new JPanel(new GridLayout(1, 1, 0, 0));
		panelBotonesForm.setBackground(fondoTarjeta);

		JButton btnGenerar = new JButton("Generar");
		btnGenerar.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				DatosBoletoValidados datos = validarFormularioBoleto();
				if (datos != null) {
					guardarBoletoEnBaseDatos(datos);
				}
			}
		});
		estilizarBoton(btnGenerar, acentoAzul, textoPrincipal);

		panelBotonesForm.add(btnGenerar);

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
				"Listado de Boletos",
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
				"ID", "Código", "Reserva", "Fecha Emisión", "Precio Asiento", "Estado", "ID Pasajero"
		};
		DefaultTableModel modeloTabla = new DefaultTableModel(new Object[][] {}, columnas) {
			private static final long serialVersionUID = 1L;

			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};
		tablaBoletos = new JTable(modeloTabla);
		tablaBoletos.setFillsViewportHeight(true);
		tablaBoletos.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
		tablaBoletos.setDragEnabled(false);
		tablaBoletos.setBackground(fondoTarjeta);
		tablaBoletos.setForeground(textoPrincipal);
		tablaBoletos.setGridColor(colorBorde);
		tablaBoletos.setRowHeight(26);
		tablaBoletos.setFont(new Font("SansSerif", Font.PLAIN, 12));
		tablaBoletos.getTableHeader().setReorderingAllowed(false);
		tablaBoletos.getTableHeader().setResizingAllowed(false);
		tablaBoletos.getTableHeader().setBackground(fondoPrincipal);
		tablaBoletos.getTableHeader().setForeground(textoPrincipal);
		tablaBoletos.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 12));

		int[] anchos = { 50, 120, 135, 115, 115, 105, 95 };
		for (int i = 0; i < anchos.length && i < tablaBoletos.getColumnModel().getColumnCount(); i++) {
			tablaBoletos.getColumnModel().getColumn(i).setPreferredWidth(anchos[i]);
		}

		JScrollPane scrollPane = new JScrollPane(tablaBoletos);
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
				manejarEditarBoleto();
			}
		});

		JLabel lblIdCancelar = new JLabel("ID:");
		lblIdCancelar.setForeground(textoSecundario);
		lblIdCancelar.setFont(new Font("SansSerif", Font.PLAIN, 12));

		txtIdCancelar = new JTextField();
		estilizarCampoTexto(txtIdCancelar, fondoCampo, textoPrincipal, colorBorde);
		txtIdCancelar.setPreferredSize(new Dimension(65, 30));

		JButton btnCancelarBoleto = new JButton("Cancelar Boleto");
		estilizarBoton(btnCancelarBoleto, botonPeligro, textoPrincipal);
		btnCancelarBoleto.setPreferredSize(new Dimension(125, 30));
		btnCancelarBoleto.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				manejarCancelarBoleto();
			}
		});

		panelBotonesTabla.add(lblIdEditar);
		panelBotonesTabla.add(txtIdEditar);
		panelBotonesTabla.add(btnEditar);
		panelBotonesTabla.add(lblIdCancelar);
		panelBotonesTabla.add(txtIdCancelar);
		panelBotonesTabla.add(btnCancelarBoleto);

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

		cargarBoletosEnTabla();
	}

	private static class DatosBoletoValidados {
		final String codigoBoleto;
		final String reservaBoleto;
		final LocalDate fechaEmision;
		final BigDecimal precioAsiento;
		final String estadoReserva;
		final int idPasajero;

		DatosBoletoValidados(String codigoBoleto, String reservaBoleto, LocalDate fechaEmision,
				BigDecimal precioAsiento, String estadoReserva, int idPasajero) {
			this.codigoBoleto = codigoBoleto;
			this.reservaBoleto = reservaBoleto;
			this.fechaEmision = fechaEmision;
			this.precioAsiento = precioAsiento;
			this.estadoReserva = estadoReserva;
			this.idPasajero = idPasajero;
		}
	}

	private DatosBoletoValidados validarFormularioBoleto() {
		String codigoBoleto = txtCodigoBoleto.getText().trim();
		String reserva = txtReserva.getText().trim();
		String fechaEmisionTexto = txtFechaEmision.getText().trim();
		String precioTexto = txtPrecioAsiento.getText().trim();
		String estado = txtEstado.getText().trim();
		String idPasajeroTexto = txtIdPasajero.getText().trim();

		if (codigoBoleto.isEmpty() || reserva.isEmpty() || fechaEmisionTexto.isEmpty()
				|| precioTexto.isEmpty() || estado.isEmpty() || idPasajeroTexto.isEmpty()) {
			JOptionPane.showMessageDialog(
					PanelBoletos.this,
					"Por favor completa todos los campos.",
					"Campos incompletos",
					JOptionPane.WARNING_MESSAGE
			);
			return null;
		}

		if (codigoBoleto.length() > 40) {
			JOptionPane.showMessageDialog(
					PanelBoletos.this,
					"El código del boleto debe tener máximo 40 caracteres.",
					"Código inválido",
					JOptionPane.WARNING_MESSAGE
			);
			txtCodigoBoleto.requestFocusInWindow();
			return null;
		}

		String reservaNormalizada;
		if (reserva.equalsIgnoreCase("Primera Clase")) {
			reservaNormalizada = "Primera Clase";
		} else if (reserva.equalsIgnoreCase("Clase Economica")
				|| reserva.equalsIgnoreCase("Clase Económica")) {
			reservaNormalizada = "Clase Economica";
		} else if (reserva.equalsIgnoreCase("Clase Ejecutiva")) {
			reservaNormalizada = "Clase Ejecutiva";
		} else {
			JOptionPane.showMessageDialog(
					PanelBoletos.this,
					"Las únicas reservas válidas son: 'Primera Clase', 'Clase Economica' o 'Clase Ejecutiva'.",
					"Reserva inválida",
					JOptionPane.WARNING_MESSAGE
			);
			txtReserva.requestFocusInWindow();
			return null;
		}

		LocalDate fechaEmision;
		try {
			fechaEmision = LocalDate.parse(fechaEmisionTexto);
		} catch (DateTimeParseException err) {
			JOptionPane.showMessageDialog(
					PanelBoletos.this,
					"Fecha mal escrita. Usa AAAA-MM-DD (ej. 2026-12-16).",
					"Fecha inválida",
					JOptionPane.WARNING_MESSAGE
			);
			txtFechaEmision.requestFocusInWindow();
			return null;
		}

		BigDecimal precio;
		try {
			precio = new BigDecimal(precioTexto.replace(',', '.'));
		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(
					PanelBoletos.this,
					"El precio del asiento debe ser un número válido (ej. 120.50).",
					"Precio inválido",
					JOptionPane.WARNING_MESSAGE
			);
			txtPrecioAsiento.requestFocusInWindow();
			return null;
		}

		if (precio.compareTo(BigDecimal.ZERO) <= 0
				|| precio.compareTo(new BigDecimal("99999999.99")) > 0) {
			JOptionPane.showMessageDialog(
					PanelBoletos.this,
					"El precio del asiento debe ser mayor que 0 y hasta 99999999.99.",
					"Precio inválido",
					JOptionPane.WARNING_MESSAGE
			);
			txtPrecioAsiento.requestFocusInWindow();
			return null;
		}

		String estadoNormalizado;
		if (estado.equalsIgnoreCase("Pendiente")) {
			estadoNormalizado = "Pendiente";
		} else if (estado.equalsIgnoreCase("Cancelado")) {
			estadoNormalizado = "Cancelado";
		} else if (estado.equalsIgnoreCase("Realizado")) {
			estadoNormalizado = "Realizado";
		} else {
			JOptionPane.showMessageDialog(
					PanelBoletos.this,
					"Los únicos estados válidos son: 'Pendiente', 'Cancelado' o 'Realizado'.",
					"Estado inválido",
					JOptionPane.WARNING_MESSAGE
			);
			txtEstado.requestFocusInWindow();
			return null;
		}

		int idPasajero;
		try {
			idPasajero = Integer.parseInt(idPasajeroTexto);
		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(
					PanelBoletos.this,
					"El ID de pasajero debe ser un número entero válido.",
					"ID de pasajero inválido",
					JOptionPane.WARNING_MESSAGE
			);
			txtIdPasajero.requestFocusInWindow();
			return null;
		}

		if (idPasajero <= 0) {
			JOptionPane.showMessageDialog(
					PanelBoletos.this,
					"El ID de pasajero debe ser mayor que 0.",
					"ID de pasajero inválido",
					JOptionPane.WARNING_MESSAGE
			);
			txtIdPasajero.requestFocusInWindow();
			return null;
		}

		return new DatosBoletoValidados(
				codigoBoleto,
				reservaNormalizada,
				fechaEmision,
				precio,
				estadoNormalizado,
				idPasajero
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
		return txtCodigoBoleto.getText().trim().isEmpty()
				&& txtReserva.getText().trim().isEmpty()
				&& txtFechaEmision.getText().trim().isEmpty()
				&& txtPrecioAsiento.getText().trim().isEmpty()
				&& txtEstado.getText().trim().isEmpty()
				&& txtIdPasajero.getText().trim().isEmpty();
	}

	private void limpiarFormulario() {
		txtCodigoBoleto.setText("");
		txtReserva.setText("");
		txtFechaEmision.setText("");
		txtPrecioAsiento.setText("");
		txtEstado.setText("");
		txtIdPasajero.setText("");
	}

	private void guardarBoletoEnBaseDatos(DatosBoletoValidados datos) {
		Connection conexion = null;
		try {
			conexion = ConexionSQL.getConnection();
			conexion.setAutoCommit(false);

			String sqlInsert = "INSERT INTO dbo.boletos (codigo_boleto, reserva_boleto, "
					+ "fecha_emision_boleto, precio_asiento_boleto, estado_reserva_boleto, id_pasajero) "
					+ "VALUES (?,?,?,?,?,?)";
			PreparedStatement ps = conexion.prepareStatement(sqlInsert, Statement.RETURN_GENERATED_KEYS);
			ps.setString(1, datos.codigoBoleto);
			ps.setString(2, datos.reservaBoleto);
			ps.setDate(3, Date.valueOf(datos.fechaEmision));
			ps.setBigDecimal(4, datos.precioAsiento);
			ps.setString(5, datos.estadoReserva);
			ps.setInt(6, datos.idPasajero);

			ps.executeUpdate();

			int idGenerado = -1;
			try (ResultSet rs = ps.getGeneratedKeys()) {
				if (rs.next()) {
					idGenerado = rs.getInt(1);
				}
			}

			conexion.commit();

			DefaultTableModel modelo = (DefaultTableModel) tablaBoletos.getModel();
			modelo.addRow(new Object[] {
					idGenerado > 0 ? idGenerado : null,
					datos.codigoBoleto,
					datos.reservaBoleto,
					datos.fechaEmision,
					datos.precioAsiento,
					datos.estadoReserva,
					datos.idPasajero
			});

			limpiarFormulario();
			JOptionPane.showMessageDialog(this, "Boleto generado correctamente (ID: " + idGenerado + ").");
		} catch (SQLException e) {
			if (conexion != null) {
				try {
					conexion.rollback();
				} catch (SQLException exRollback) {
				}
			}
			JOptionPane.showMessageDialog(this, "Error de conexión o SQL al generar: " + e.getMessage());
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

	private void manejarEditarBoleto() {
		Integer idBoleto = parsearIdPositivo(txtIdEditar.getText(), txtIdEditar, "editar");
		if (idBoleto == null) {
			return;
		}

		if (formularioEstaVacio()) {
			cargarBoletoEnFormulario(idBoleto);
			return;
		}

		DatosBoletoValidados datos = validarFormularioBoleto();
		if (datos == null) {
			return;
		}

		Connection conexion = null;
		try {
			conexion = ConexionSQL.getConnection();
			conexion.setAutoCommit(false);

			String sqlUpdate = "UPDATE dbo.boletos SET codigo_boleto = ?, reserva_boleto = ?, "
					+ "fecha_emision_boleto = ?, precio_asiento_boleto = ?, estado_reserva_boleto = ?, "
					+ "id_pasajero = ? WHERE id_Boleto = ?";
			PreparedStatement ps = conexion.prepareStatement(sqlUpdate);
			ps.setString(1, datos.codigoBoleto);
			ps.setString(2, datos.reservaBoleto);
			ps.setDate(3, Date.valueOf(datos.fechaEmision));
			ps.setBigDecimal(4, datos.precioAsiento);
			ps.setString(5, datos.estadoReserva);
			ps.setInt(6, datos.idPasajero);
			ps.setInt(7, idBoleto);

			int filasAfectadas = ps.executeUpdate();
			if (filasAfectadas == 0) {
				conexion.rollback();
				JOptionPane.showMessageDialog(
						this,
						"No se encontró ningún boleto con el ID " + idBoleto + ".",
						"Registro no encontrado",
						JOptionPane.WARNING_MESSAGE
				);
				return;
			}

			conexion.commit();

			DefaultTableModel modelo = (DefaultTableModel) tablaBoletos.getModel();
			for (int fila = 0; fila < modelo.getRowCount(); fila++) {
				Object valorId = modelo.getValueAt(fila, 0);
				if (valorId != null && Integer.parseInt(valorId.toString()) == idBoleto) {
					modelo.setValueAt(datos.codigoBoleto, fila, 1);
					modelo.setValueAt(datos.reservaBoleto, fila, 2);
					modelo.setValueAt(datos.fechaEmision, fila, 3);
					modelo.setValueAt(datos.precioAsiento, fila, 4);
					modelo.setValueAt(datos.estadoReserva, fila, 5);
					modelo.setValueAt(datos.idPasajero, fila, 6);
					break;
				}
			}

			limpiarFormulario();
			JOptionPane.showMessageDialog(this, "Boleto actualizado correctamente (ID: " + idBoleto + ").");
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

	private void cargarBoletoEnFormulario(int idBoleto) {
		String sqlSelect = "SELECT codigo_boleto, reserva_boleto, fecha_emision_boleto, "
				+ "precio_asiento_boleto, estado_reserva_boleto, id_pasajero "
				+ "FROM dbo.boletos WHERE id_Boleto = ?";
		try (Connection conexion = ConexionSQL.getConnection();
				PreparedStatement ps = conexion.prepareStatement(sqlSelect)) {
			ps.setInt(1, idBoleto);
			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					txtCodigoBoleto.setText(rs.getString("codigo_boleto"));
					txtReserva.setText(rs.getString("reserva_boleto"));
					Date emision = rs.getDate("fecha_emision_boleto");
					txtFechaEmision.setText(emision != null ? emision.toLocalDate().toString() : "");
					BigDecimal precio = rs.getBigDecimal("precio_asiento_boleto");
					txtPrecioAsiento.setText(precio != null ? precio.toString() : "");
					txtEstado.setText(rs.getString("estado_reserva_boleto"));
					txtIdPasajero.setText(String.valueOf(rs.getInt("id_pasajero")));

					JOptionPane.showMessageDialog(
							this,
							"Datos del boleto #" + idBoleto
									+ " cargados en el formulario. Modifícalos y pulsa Editar de nuevo."
					);
				} else {
					JOptionPane.showMessageDialog(
							this,
							"No se encontró ningún boleto con el ID " + idBoleto + ".",
							"Registro no encontrado",
							JOptionPane.WARNING_MESSAGE
					);
				}
			}
		} catch (SQLException e) {
			JOptionPane.showMessageDialog(this, "Error al consultar el boleto: " + e.getMessage());
		}
	}

	private void manejarCancelarBoleto() {
		Integer idBoleto = parsearIdPositivo(txtIdCancelar.getText(), txtIdCancelar, "cancelar");
		if (idBoleto == null) {
			return;
		}

		int confirmacion = JOptionPane.showConfirmDialog(
				this,
				"¿Estás seguro de que deseas cancelar el boleto con ID " + idBoleto + "?",
				"Confirmar cancelación",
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

			String sqlCancel = "UPDATE dbo.boletos SET estado_reserva_boleto = 'Cancelado' WHERE id_Boleto = ?";
			int filasAfectadas;
			try (PreparedStatement ps = conexion.prepareStatement(sqlCancel)) {
				ps.setInt(1, idBoleto);
				filasAfectadas = ps.executeUpdate();
			}

			if (filasAfectadas == 0) {
				conexion.rollback();
				JOptionPane.showMessageDialog(
						this,
						"No se encontró ningún boleto con el ID " + idBoleto + ".",
						"Registro no encontrado",
						JOptionPane.WARNING_MESSAGE
				);
				return;
			}

			conexion.commit();

			DefaultTableModel modelo = (DefaultTableModel) tablaBoletos.getModel();
			for (int fila = 0; fila < modelo.getRowCount(); fila++) {
				Object valorId = modelo.getValueAt(fila, 0);
				if (valorId != null && Integer.parseInt(valorId.toString()) == idBoleto) {
					modelo.setValueAt("Cancelado", fila, 5);
					break;
				}
			}

			txtIdCancelar.setText("");
			JOptionPane.showMessageDialog(this, "Boleto cancelado correctamente (ID: " + idBoleto + ").");
		} catch (SQLException e) {
			if (conexion != null) {
				try {
					conexion.rollback();
				} catch (SQLException exRollback) {
				}
			}
			JOptionPane.showMessageDialog(this, "Error de conexión o SQL al cancelar: " + e.getMessage());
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

	private void cargarBoletosEnTabla() {
		String sql = "SELECT id_Boleto, codigo_boleto, reserva_boleto, fecha_emision_boleto, "
				+ "precio_asiento_boleto, estado_reserva_boleto, id_pasajero "
				+ "FROM dbo.boletos ORDER BY id_Boleto DESC";
		try (Connection conexion = ConexionSQL.getConnection();
				PreparedStatement ps = conexion.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {
			DefaultTableModel modelo = (DefaultTableModel) tablaBoletos.getModel();
			modelo.setRowCount(0);
			while (rs.next()) {
				Date emision = rs.getDate("fecha_emision_boleto");
				modelo.addRow(new Object[] {
						rs.getInt("id_Boleto"),
						rs.getString("codigo_boleto"),
						rs.getString("reserva_boleto"),
						emision != null ? emision.toLocalDate() : null,
						rs.getBigDecimal("precio_asiento_boleto"),
						rs.getString("estado_reserva_boleto"),
						rs.getInt("id_pasajero")
				});
			}
		} catch (SQLException e) {
			JOptionPane.showMessageDialog(this, "Error al cargar los boletos: " + e.getMessage());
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
		boton.setPreferredSize(new Dimension(125, 32));
		boton.setBorder(BorderFactory.createEmptyBorder(6, 12, 6, 12));
	}
}