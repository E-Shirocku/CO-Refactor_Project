import java.util.Random;
public class Monstre extends Case{
	protected int pv;


	public Monstre(){
		super();
		Random r=new Random();
		pv=1 + r.nextInt(15);
		valeur=pv;
	}

	public int getValeur(){
		return valeur;
	}
	public int getPv(){
		return pv;
	}
	public void setPv(int p){
		pv=p;
	}
	public String getLabelValeur(){
		return null;
	}
	public String getLabelPv(){
		return String.valueOf(this.pv);
	}
	public String getLabel(){
		return "Monstre";
	}

}