import javax.swing.*;
import java.awt.*;

public class VuePlateau extends JPanel{
	VueCase[][] cases;
	int vpoint;

		public VuePlateau(Case[][] pl,int points){
			super();
			this.setLayout(new BorderLayout());
			JPanel jp=new JPanel();
			GridLayout g=new GridLayout(3,3);
			jp.setLayout(g);
			Dimension d=new Dimension(500,1000);
			vpoint=points;
			cases=new VueCase[3][3];
			for(int i=0;i<9;i++){
				cases[i%3][i/3]=new VueCase(pl[i%3][i/3]);
				jp.add(cases[i%3][i/3]);
			}
			JPanel scoreboard=new JPanel();
			Dimension d2=new Dimension(500,100);
			scoreboard.setPreferredSize(d2);
			scoreboard.setOpaque(false);
			jp.setBackground(Color.darkGray);
			this.add(scoreboard,BorderLayout.NORTH);
			this.add(jp,BorderLayout.CENTER);

		}
	
		public void upPoint(int p){
			vpoint=p;
		}
		public void update(Case nc,int x,int y){
			cases[x][y].setCase(nc);
		}

		@Override
		public void paintComponent(Graphics pin){
		Graphics p=pin.create();
		p.setColor(Color.darkGray);
		p.fillRect(0,0,this.getWidth(),this.getHeight());
		String s="Score : "+vpoint;
				p.setColor(Color.black);
				Font f=new Font("Times new roman",Font.BOLD,20);
				p.setFont(f);
				p.drawString(s,50,50);
			for(int i=0;i<9;i++){
				cases[i/3][i%3].repaint();
			}


		}
}