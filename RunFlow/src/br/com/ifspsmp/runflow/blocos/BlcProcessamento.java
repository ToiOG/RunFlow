package br.com.ifspsmp.runflow.blocos;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;

public class BlcProcessamento extends Bloco {
	
	public BlcProcessamento() {
		setAtraso(1500);
		this.setSize(130,60);
	}
	
	public void paint(Graphics g) {
		Graphics2D g2D = (Graphics2D) g;

		g2D.setPaint(Color.BLACK);
		g2D.fillRect(0, 0, this.getWidth(), this.getHeight());
		g2D.setPaint(Color.WHITE);
		g2D.drawString(getComando(), 50, 25);
	}
	
}
