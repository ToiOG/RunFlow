package br.com.ifspsmp.runflow.blocos;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class Bloco extends JLabel {
	private int atraso = 500;
	private String comando = "";
	
	public Bloco() {
		this.setLayout(null);
	}
	
	public void setAtraso(int tempo) {
		try {
			Thread.sleep(tempo);
		} catch (Exception e) {
			JOptionPane.showMessageDialog(null, "Erro no sistema");
		}
	}
	
	public void definirComando() {
		JFrame janelaComando = new JFrame();
		janelaComando.setLayout(null);
		janelaComando.setSize(480, 350);
		janelaComando.setResizable(false);
		janelaComando.setLocationRelativeTo(null);
		janelaComando.setTitle("Comando");
		
		JTextField campoComando = new JTextField();
		campoComando.setText(this.getComando());
		campoComando.setSize(100, 20);
		campoComando.setLocation(190, 155);
		janelaComando.add(campoComando);
		
		JButton confirmar = new JButton();
		confirmar.setSize(50, 50);
		confirmar.setText("Confirmar");
		confirmar.setLocation(140, 175);
		Bloco esteBloco = this;
		confirmar.addActionListener(new ActionListener() {
		
			@Override
			public void actionPerformed(ActionEvent e) {
				setComando(campoComando.getText());
				janelaComando.dispose();
			}
		});
		janelaComando.add(confirmar);
		
		JButton cancelar = new JButton();
		cancelar.setSize(50, 50);
		cancelar.setText("Cancelar");
		cancelar.setLocation(190, 175);
		cancelar.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				janelaComando.dispose();
			}
		});
		janelaComando.add(cancelar);
		
		janelaComando.setVisible(true);
	}

	public String getComando() {
		return comando;
	}

	public void setComando(String texto) {
		this.comando = texto;
	}
	
}