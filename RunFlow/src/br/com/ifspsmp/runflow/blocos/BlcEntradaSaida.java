package br.com.ifspsmp.runflow.blocos;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;

public class BlcEntradaSaida extends Bloco {
	
	public BlcEntradaSaida() {
		this.setSize(130,65);
	}

	public void paint(Graphics g) {
		Graphics2D g2D = (Graphics2D) g;

		g2D.setPaint(Color.BLACK);
		int[] xPoints = {0, this.getWidth(), this.getWidth(), 0};
		int[] yPoints = {this.getHeight(), this.getHeight(), 0, 35};
		g2D.fillPolygon(xPoints, yPoints, 4);
		g2D.setPaint(Color.WHITE);
		g2D.drawString(getComando(), 50, 25);

	}
}
