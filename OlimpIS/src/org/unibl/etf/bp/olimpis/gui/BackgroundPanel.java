package org.unibl.etf.bp.olimpis.gui;

import java.awt.AlphaComposite;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;

import javax.swing.ImageIcon;
import javax.swing.JPanel;

@SuppressWarnings("serial")
public class BackgroundPanel extends JPanel {
	
	private Image backgroundImage;
	
	public BackgroundPanel(String imagePath) {
		backgroundImage = new ImageIcon(GlavniProzor.class.getResource(imagePath)).getImage();
	}
	
	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		if (backgroundImage != null) {
			Graphics2D g2d = (Graphics2D) g.create();

			float alpha = 0.2f;
			g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, alpha));
			g2d.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);

			g2d.dispose();
		}
	}
}
