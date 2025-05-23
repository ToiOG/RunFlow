package br.com.ifspsmp.runflow.blocos;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;

public class BlcSaida extends Bloco {
	
	public BlcSaida() {
		this.setSize(130,60);
	}

	public void paint(Graphics g) {
		Graphics2D g2D = (Graphics2D) g;

		g2D.setPaint(Color.BLACK);
		g2D.fillRect(20, 0, this.getWidth()-40, this.getHeight());
		int[] xPoints = {20, 0, 20};
		int[] yPoints = {this.getHeight(), this.getHeight()/2, 0};
		g2D.fillPolygon(xPoints, yPoints, 3);
		g2D.fillArc(90, 0, 40, this.getHeight(), 270, 180);
		g2D.setPaint(Color.WHITE);
		g2D.drawString(getComando(), 50, 25);

	}
}
