import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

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

	private void rencontre(int xNew,int yNew){
		Heros h = (Heros) plateau[xHeros][yHeros];
		try{
		if(h.rencontrer(plateau[xNew][yNew])){
		points += plateau[xNew][yNew].getValeur();
		vp.upPoint(points);
		plateau[xNew][yNew] = h;
		plateau[xHeros][yHeros] = factory.createCase();
		vp.update(plateau[xHeros][yHeros],xHeros,yHeros);
		vp.update(plateau[xNew][yNew],xNew,yNew);
		xHeros = xNew;
		yHeros = yNew;
		}
		else{
		Monstre m = (Monstre) plateau[xNew][yNew];
		if(m.getPv() <= 0){
			plateau[xNew][yNew] = new Or(m.getValeur());
			vp.update(plateau[xNew][yNew],xNew,yNew);
		}
		}
	}catch(IllegalStateException e){
		throw e;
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