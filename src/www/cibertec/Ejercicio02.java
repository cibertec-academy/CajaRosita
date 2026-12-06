package www.cibertec;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JComboBox;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.DefaultComboBoxModel;

public class Ejercicio02 {

	private JFrame frmLibrera;
	private JLabel lblNewLabel;
	private JLabel lblNewLabel_1;
	private JComboBox comboBox;
	private JTextField textField;
	private JButton btnNewButton;
	private JButton btnNewButton_1;
	private JScrollPane scrollPane;
	private JTextArea textArea;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Ejercicio02 window = new Ejercicio02();
					window.frmLibrera.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public Ejercicio02() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frmLibrera = new JFrame();
		frmLibrera.setTitle("Librería");
		frmLibrera.setBounds(100, 100, 450, 300);
		frmLibrera.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmLibrera.getContentPane().setLayout(null);
		
		lblNewLabel = new JLabel("Marca");
		lblNewLabel.setBounds(10, 11, 46, 14);
		frmLibrera.getContentPane().add(lblNewLabel);
		
		lblNewLabel_1 = new JLabel("Cantidad");
		lblNewLabel_1.setBounds(10, 36, 69, 14);
		frmLibrera.getContentPane().add(lblNewLabel_1);
		
		comboBox = new JComboBox();
		comboBox.setModel(new DefaultComboBoxModel(new String[] {"Standford", "Alpha", "Justus", "Loro"}));
		comboBox.setBounds(107, 7, 115, 22);
		frmLibrera.getContentPane().add(comboBox);
		
		textField = new JTextField();
		textField.setBounds(107, 33, 115, 20);
		frmLibrera.getContentPane().add(textField);
		textField.setColumns(10);
		
		btnNewButton = new JButton("Procesar");
		btnNewButton.setBounds(335, 7, 89, 23);
		frmLibrera.getContentPane().add(btnNewButton);
		
		btnNewButton_1 = new JButton("Borrar");
		btnNewButton_1.setBounds(335, 32, 89, 23);
		frmLibrera.getContentPane().add(btnNewButton_1);
		
		scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 71, 414, 179);
		frmLibrera.getContentPane().add(scrollPane);
		
		textArea = new JTextArea();
		scrollPane.setViewportView(textArea);
	}

}
