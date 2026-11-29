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
	public void paintComponent(Graphics pin){
		Graphics p=pin.create();
			p.setColor(Color.gray);
			if(c instanceof Heros){
				p.setColor(Color.cyan);
			}
			if(c instanceof Or){
				p.setColor(Color.yellow);
			}
			if(c instanceof Monstre){
				p.setColor(Color.red);
			}
			if(c instanceof Arme){
				p.setColor(Color.orange);
			}
			if(c instanceof Potion){
				p.setColor(Color.green);
			}
			p.fillRect(2,2,146,296);

			p.setColor(Color.black);
			Font f=new Font("Times new roman",Font.BOLD,16);
			p.setFont(f);
			String pv=this.c.getLabelPv();
			if(pv!=null){
			p.drawString("HP: "+pv,50,50);
			}
			p.drawString(this.c.getLabel(),50,150);	
			String val=this.c.getLabelValeur();
			if(val!=null){
			p.drawString(": "+val,100,250);
			}		
	}	


}