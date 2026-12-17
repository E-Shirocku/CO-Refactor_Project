import javax.swing.*;
import java.awt.*;

public class VueCase extends JPanel{
	private Case c;
	public VueCase(Case cas){
		super();
		this.c=cas;
		this.setLayout(new BorderLayout());
		Dimension d=new Dimension(150,300);
		this.setPreferredSize(d);
	}

	public void setCase(Case cas){
		this.c=cas;
	}

	@Override
	public void paintComponent(Graphics pin) {
		super.paintComponent(pin);
		Graphics p = pin.create();
		try {
			VisiteurAffichage vis = new VisiteurAffichage();
			if (this.c != null) {
				this.c.acceptAffichage(vis);
			}

			p.setColor(vis.getCouleurFond());
			p.fillRect(2, 2, getWidth() - 4, getHeight() - 4);

			p.setColor(Color.BLACK);
			Font f = new Font("Times new roman", Font.BOLD, 15);
			p.setFont(f);

			int y = 30;
			if (vis.getLabelPv() != null) {
				p.drawString("HP: " + vis.getLabelPv(), 15, y);
				y += 25;
			}

			for (String elem : vis.getElements()) {
				p.drawString(elem, 15, y);
				y += 22;
			}

			if (vis.getValeurTotale() > 0) {
				p.drawString("Val: " + vis.getValeurTotale(), 15, Math.max(y + 10, getHeight() - 25));
			}
		} finally {
			p.dispose();
		}
	}


}