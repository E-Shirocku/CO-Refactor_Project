import javax.swing.*;

public class DonjonSimple{

		public static void main(String[] args){
	    Controleur c=new Controleur();
	JFrame fenetre = new JFrame();
    fenetre.setLocation(0,0);
    fenetre.setSize(500,1300);

    fenetre.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    fenetre.add(c.getVP());
    fenetre.addKeyListener(c);
        fenetre.setVisible(true);

}
}