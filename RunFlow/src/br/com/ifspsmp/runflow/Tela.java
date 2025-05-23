package br.com.ifspsmp.runflow;

import java.awt.Color;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.Point;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JLayeredPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.border.Border;
import javax.swing.border.LineBorder;

import br.com.ifspsmp.runflow.blocos.*;

public class Tela extends JFrame {
	
	public Tela() {
		config();
	}
	//Botao run
	//botao cancelar
	JPanel console;
	JPanel ladoBlocos;
	JPanel central;
	JLabel divisao1;
	JLabel divisao2;
	BlcProcessamento blocoProcessamento;
	BlcDecisao blocoDecisao;
	BlcEntradaSaida blocoEntrada;
	BlcSaida blocoSaida;
	BlcTerminal blocoInicio;
	Border borda = BorderFactory.createLineBorder(Color.BLACK, 5);
	MouseListener instanciarBlocos = new MouseListener() {

		@Override
		public void mouseClicked(MouseEvent e) {
			if (e.getClickCount() == 2 && SwingUtilities.isLeftMouseButton(e)) {
				switch (e.getSource().getClass().getSimpleName()) {
				 	
				case "BlcDecisao" : {
					BlcDecisao novoBloco = new BlcDecisao();
					novoBloco.setLocation(200, getHeight()/2);
					novoBloco.addMouseMotionListener(DragDrop);
					novoBloco.addMouseListener(textoBloco);
					central.add(novoBloco);
					central.repaint();
					central.repaint();
					break;
				}
				
				
				case "BlcEntradaSaida" : {
					BlcEntradaSaida novoBloco = new BlcEntradaSaida();
					novoBloco.setLocation(200, getHeight()/2);
					novoBloco.addMouseMotionListener(DragDrop);
					novoBloco.addMouseListener(textoBloco);
					central.add(novoBloco);
					central.repaint();
					central.repaint();
					break;
				}
				
				case "BlcProcessamento" : {
					BlcProcessamento novoBloco = new BlcProcessamento();
					novoBloco.setLocation(200, getHeight()/2);
					novoBloco.addMouseMotionListener(DragDrop);
					novoBloco.addMouseListener(textoBloco);
					central.add(novoBloco);
					central.repaint();
					central.repaint();
					break;
				}
				
				case "BlcSaida" : {
					BlcSaida novoBloco = new BlcSaida();
					novoBloco.setLocation(200, getHeight()/2);
					novoBloco.addMouseMotionListener(DragDrop);
					novoBloco.addMouseListener(textoBloco);
					central.add(novoBloco);
					central.repaint();
					central.repaint();
					break;
				}
				}
	        }
		}
		@Override
		public void mousePressed(MouseEvent e) {}
		@Override
		public void mouseReleased(MouseEvent e) {}
		@Override
		public void mouseEntered(MouseEvent e) {}
		@Override
		public void mouseExited(MouseEvent e) {}
	};
	MouseMotionListener DragDrop = new MouseMotionListener() {

		private Point clickOffset;
		private Container originalParent;

		@Override
		public void mouseMoved(MouseEvent e) {
			JLabel lbl = (JLabel) e.getSource();

			clickOffset = e.getPoint();
			originalParent = lbl.getParent();

			Point loc = SwingUtilities.convertPoint(originalParent, lbl.getLocation(), central);
			central.add(lbl, JLayeredPane.DRAG_LAYER);
			lbl.setLocation(loc);
			central.repaint();
		}

		@Override
		public void mouseDragged(MouseEvent e) {

			JLabel lbl = (JLabel) e.getSource();
			Point mouse = SwingUtilities.convertPoint(lbl, e.getPoint(), central);
			
			int x = (mouse.x - clickOffset.x);
			int y = (mouse.y - clickOffset.y);
			if (x < 0) {
				x = 0;
			}
			if (y < 0) {
				y = 0;
			}
			if((x+lbl.getWidth()) > central.getWidth()) {
				x = central.getWidth()-lbl.getWidth();
			}
			if(y+lbl.getHeight()> central.getHeight()) {
				y = central.getHeight()-(lbl.getHeight()+45);
			}
			lbl.setLocation(x, y);

		}

	};
	MouseListener textoBloco = new MouseListener() {

		@Override
		public void mouseClicked(MouseEvent e) {
			if (e.getClickCount() == 2 && SwingUtilities.isLeftMouseButton(e)) {
				Bloco bloco = (Bloco) e.getSource();
				bloco.definirComando();
			}
		}

		@Override
		public void mousePressed(MouseEvent e) {}

		@Override
		public void mouseReleased(MouseEvent e) {}

		@Override
		public void mouseEntered(MouseEvent e) {}

		@Override
		public void mouseExited(MouseEvent e) {}
		
	};
	public void config() {
		setSize(1280, 720);
		setResizable(false);
		setLocationRelativeTo(null);
		setTitle("RunFlow");
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setLayout(null);
		inicio();
		
		setVisible(true);
	}

	public void inicio() {
		console = new JPanel();
		console.setSize(350, getHeight());
		console.setLocation(920,0);
		console.setBackground(Color.BLUE);
		console.setOpaque(true);
		console.setBorder(borda);
		console.setLayout(null);
		add(console);
		
		ladoBlocos = new JPanel();
		ladoBlocos.setSize(350, getHeight());
		ladoBlocos.setLocation(0,0);
		ladoBlocos.setBackground(Color.GRAY);
		ladoBlocos.setOpaque(true);
		ladoBlocos.setBorder(borda);
		ladoBlocos.setLayout(null);
		add(ladoBlocos);
		
		central = new JPanel();
		central.setSize(580, getHeight());
		central.setLocation(350,0);
		central.setBackground(Color.WHITE);
		central.setOpaque(true);
		central.setLayout(null);
		add(central);
		
		blocoProcessamento = new BlcProcessamento();
		blocoProcessamento.setLocation(90,30);
		blocoProcessamento.addMouseListener(instanciarBlocos);
		ladoBlocos.add(blocoProcessamento);
	
		blocoEntrada = new BlcEntradaSaida();
		blocoEntrada.setLocation(90,110);
		blocoEntrada.addMouseListener(instanciarBlocos);
		ladoBlocos.add(blocoEntrada);
	
		blocoDecisao = new BlcDecisao();
		blocoDecisao.setLocation(90,210);
		blocoDecisao.addMouseListener(instanciarBlocos);
		ladoBlocos.add(blocoDecisao);
		
		blocoSaida = new BlcSaida();
		blocoSaida.setLocation(90,310);
		blocoSaida.addMouseListener(instanciarBlocos);
		ladoBlocos.add(blocoSaida);
	
		blocoInicio = new BlcTerminal();
		blocoInicio.setLocation(200,10);
		blocoInicio.addMouseListener(instanciarBlocos);
		central.add(blocoInicio);
	}

}

