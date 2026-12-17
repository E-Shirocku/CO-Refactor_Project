import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;

public class Controleur implements KeyListener{
	
	private Case[][] plateau;
	private VuePlateau vp;
	private int xHeros;
	private int yHeros;
	private int points;
	final private FabriqueCase factory = new FabriqueCase();

	public Controleur(){
		plateau=new Case[3][3];
		points=0;
		for(int i=0;i<9;i++){
			plateau[i%3][i/3] = factory.createCase();
		}
		xHeros=1;
		yHeros=1;
		plateau[1][1]=new Heros();
		vp=new VuePlateau(plateau,points);
	}

	public int getPoints(){
		return points;
	}

	public VuePlateau getVP(){
		return vp;
	}

	public static Case processVictoire(Case caseActuelle, int valeurOr) {
		List<DecorateurBaseCase> aGarder = new ArrayList<>();
		Case c = caseActuelle;
		while (c instanceof DecorateurBaseCase) {
			DecorateurBaseCase decorateur = (DecorateurBaseCase) c;
			if (!(decorateur instanceof DecorateurMonstre)) {
				aGarder.add(decorateur);
			}
			c = decorateur._original;
		}

		Case resultat = new CaseVide();

		//Je veux garder mes décorateurs dans le même ordre, donc je parcours la liste à l'envers
		for (int i = aGarder.size() - 1; i >= 0; i--) {
			DecorateurBaseCase d = aGarder.get(i);
			if (d instanceof DecorateurOr) {
				resultat = new DecorateurOr(resultat, d.getValeur());
			} else if (d instanceof DecorateurArme) {
				resultat = new DecorateurArme(resultat, d.getAttaque());
			} else if (d instanceof DecorateurPotion) {
				resultat = new DecorateurPotion(resultat, d.getSoin());
			}
		}
		return new DecorateurOr(resultat, valeurOr);
	}

	private void rencontre(int xNew, int yNew) {
		Heros h = (Heros) plateau[xHeros][yHeros];
		VisiteurInteraction visiteur = new VisiteurInteraction(h);

		plateau[xNew][yNew].accept(visiteur);
		visiteur.finaliserRencontre();

		points += visiteur.getPointsGagnes();
		vp.upPoint(points);

		if (visiteur.peutSeDeplacer()) {
			plateau[xNew][yNew] = h;
			plateau[xHeros][yHeros] = factory.createCase();
			vp.update(plateau[xHeros][yHeros], xHeros, yHeros);
			vp.update(plateau[xNew][yNew], xNew, yNew);
			xHeros = xNew;
			yHeros = yNew;
		} else if (visiteur.isMonstreVaincuCeTour()) {
			// Retire le monstre vaincu, garde les autres récompenses (arme/potion/or) et ajoute les
			// points de vie du monstre en tant que pièces d'or pour les points
			Case nouvelleCase = processVictoire(plateau[xNew][yNew], visiteur.getValeurOrDrop());
			plateau[xNew][yNew] = nouvelleCase;
			vp.update(plateau[xNew][yNew], xNew, yNew);
		} else {
			vp.update(plateau[xNew][yNew], xNew, yNew);
		}
	}



	public void end(){
	Container fenetre=this.vp.getParent();
				while(!(fenetre instanceof JFrame)){
				fenetre = fenetre.getParent();}
				((JFrame) fenetre).dispose();
	System.out.println("Score final : "+this.points);
	}

	public void keyPressed(KeyEvent e){
		int touche = e.getKeyCode();
		int xNew = xHeros;
		int yNew = yHeros;
		switch(touche){
			case KeyEvent.VK_Q :
				this.end();
				break;
			case KeyEvent.VK_LEFT :
					xNew = Math.max(0,xHeros-1);
					break;
			case KeyEvent.VK_RIGHT :
					xNew = Math.min(xHeros+1,2);
					break;
			case KeyEvent.VK_UP :
					yNew = Math.max(0,yHeros-1);
					break;
			case KeyEvent.VK_DOWN :
					yNew = Math.min(yHeros+1,2);
					break;
			default : break;
		}
		if(xHeros!=xNew || yHeros!=yNew){
		try{
		this.rencontre(xNew,yNew);
		}catch(IllegalStateException ev){
		 	System.out.println("Vous etes mort !");
		 	this.end();
		}
		}
		vp.repaint();
	}
	public void keyReleased(KeyEvent e){}
	public void keyTyped(KeyEvent e){

	}

}