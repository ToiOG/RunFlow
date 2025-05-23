package br.com.ifspsmp.runflow.blocos;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;

public class BlcDecisao extends Bloco {
	
	public BlcDecisao() {
		this.setSize(130,80);
	}
	
	public int verificacao(String decisao) {
		String[] listaDecisao = decisao.split("");
		for (int x = 0; x == listaDecisao.length; x++) {
			if (listaDecisao[x].matches("\\d+(\\.\\d+)?")) {
				
			}
		}
		return listaDecisao.length;
	}
	
	public void paint(Graphics g) {
		Graphics2D g2D = (Graphics2D) g;

		g2D.setPaint(Color.BLACK);
		int[] xPoints = {65, 0, 65, this.getWidth()};
		int[] yPoints = {this.getHeight(), 40, 0, 40};
		g2D.fillPolygon(xPoints, yPoints, 4);
		g2D.setPaint(Color.WHITE);
		g2D.drawString(getComando(), 60, 40);
	}
}
