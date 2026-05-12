package py.edu.facited.reutilizacion.botones;

import java.awt.Color;
import java.awt.Dimension;
import java.net.URL;

import javax.swing.ImageIcon;
import javax.swing.JButton;

public class MiBoton extends JButton{
	private ImageIcon icono;

	public MiBoton() {
		setForeground(Color.WHITE);
		setBackground(new Color(102, 0, 0));
		
		super.setText("TEXTO");
		
		setMaximumSize(new Dimension(100,80));
		setPreferredSize(new Dimension(100,80));
		
		setHorizontalTextPosition(CENTER);
		setVerticalTextPosition(BOTTOM);
		
	}
	
	@Override
	public void setText(String text) {
		if (icono == null) {
			setNombreIcono(text);
		}

		super.setText(text);
	}
	
	public void setNombreIcono(String nombreIcono) {
		try {
			URL url = MiBoton.class.getResource("/img/" + nombreIcono + ".png");
			ImageIcon icono = new ImageIcon( url );
			this.setIcon(icono);
		} catch (Exception e) {
		}
	}
	
	

}
