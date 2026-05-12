package py.edu.facited.reutilizacion.ventanas;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import java.awt.Color;
import py.edu.facited.reutilizacion.toolbar.MiToolbar;
import javax.swing.JTable; 
import javax.swing.JScrollPane;
import javax.swing.JLabel;
import javax.swing.JTextField;

public abstract class VentanaGenerica extends JDialog {

	private static final long serialVersionUID = 1L;
	private final JPanel contentPanel = new JPanel();
	private JTextField tBuscador;
	private MiToolbar miToolbar;
	private JTable table;
	private JPanel panelFormulario;

	/**
	 * Create the dialog.
	 */
	public VentanaGenerica() {
		setTitle(getTitulo() );
		//define el tamaño de la ventana
		setBounds(100, 100, 1024, 720);
		//centrar la ventana
		setLocationRelativeTo(this);
		//evita que la ventana pierda el foco
		setModal(true);
		
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		
		panelFormulario = new JPanel();
		panelFormulario.setBackground(new Color(255, 255, 255));
		panelFormulario.setBorder(new TitledBorder(null, getTituloFormulario(), TitledBorder.LEADING, TitledBorder.TOP, null, null));
		panelFormulario.setBounds(33, 36, 436, 466);
		contentPanel.add(panelFormulario);
		panelFormulario.setLayout(null);
		
		miToolbar = new MiToolbar();
		miToolbar.setBounds(33, 531, 613, 82);
		contentPanel.add(miToolbar);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(494, 35, 474, 409);
		contentPanel.add(scrollPane);
		
		table = new JTable();
		scrollPane.setViewportView(table);
		
		JLabel lblNewLabel = new JLabel("Buscar");
		lblNewLabel.setBounds(494, 472, 56, 24);
		contentPanel.add(lblNewLabel);
		
		tBuscador = new JTextField();
		tBuscador.setBounds(528, 467, 440, 35);
		contentPanel.add(tBuscador);
		tBuscador.setColumns(10);
	}
	//metodo abstracto para definir titulo
	protected abstract String getTitulo();
	protected abstract String getTituloFormulario();
	

	public JTextField gettBuscador() {
		return tBuscador;
	}

	public MiToolbar getMiToolbar() {
		return miToolbar;
	}

	public JTable getTable() {
		return table;
	} 

	public JPanel getPanelFormulario() {
		return panelFormulario;
	}
	
}
