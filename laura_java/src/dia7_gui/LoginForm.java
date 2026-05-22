package dia7_gui;

import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class LoginForm {
	public LoginForm() {
		JFrame ventana = new JFrame();
		ventana.setTitle("Formulario de login");
		ventana.setSize(400, 300);
		ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		ventana.setResizable(false);
		ventana.setLayout(new GridLayout(3,1));
		JPanel panel = new JPanel();
		panel.setLayout(new GridLayout(3,1));
		JLabel usuario= new JLabel();
		JTextField tUsuario = new JTextField();
		JLabel contrasenha= new JLabel();
		contrasenha.setText("Contraseña: ");
		JTextField tContrasenha = new JTextField();
		JButton bIngresar = new JButton("Acceder");
		panel.add(usuario);
		panel.add(tUsuario);
		panel.add(contrasenha);
		panel.add(tContrasenha);
		panel.add(bIngresar);
		
		ventana.add(panel);
		ventana.setVisible(true);
	}
	public static void main(String[] args) {
		new LoginForm();
	}
	}


