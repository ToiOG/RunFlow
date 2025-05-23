package br.com.ifspsmp.runflow.blocos;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;

public class BlcTerminal extends Bloco {
	
	public BlcTerminal() {
		this.setSize(130,40);
	}
	
	public void paint(Graphics g) {
		Graphics2D g2D = (Graphics2D) g;

		g2D.setPaint(Color.BLACK);
		g2D.fillRoundRect(0, 0, this.getWidth(), this.getHeight(), 50, 40);

		
	}
}
