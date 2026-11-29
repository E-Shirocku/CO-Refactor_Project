

public class Heros extends Case{
	protected int pv;
	protected Arme wp;

	public Heros(){
		this.pv=10;
		this.wp=null;
	}

	public int getValeur(){
		return 0;
	}

	public void setPv(int v) throws IllegalStateException{
		pv+=v;
		if(pv<=0){
			throw new IllegalStateException("mort");
		}
	}

	public void setWp(Arme a){
		if(a.getValeur()>wp.getValeur()){
			wp=a;
		}
	}

	public boolean rencontrer(Case c){
		if(c instanceof Monstre){
		Monstre m=(Monstre) c;
		if(this.wp==null){
			int mpv=m.getPv();
			m.setPv(mpv-this.pv);
			try{
			this.setPv(-mpv);}
			catch(IllegalStateException e){
			throw e;
			}
			return true;
		}else{
			int mpv=m.getPv();			
			m.setPv(mpv-this.wp.getValeur());
			this.wp.setValeur(this.wp.getValeur()-mpv);
			if(this.wp.getValeur()<=0){
				this.wp=null;
			}
			return false;
		}
		}
		if(c instanceof Arme){
		Arme a=(Arme) c;
		if(this.wp==null){
			this.wp=a;
		}else{
			this.setWp(a);
		}
		return true;
		}
		if(c instanceof Potion){
		Potion p=(Potion) c;
		this.pv+=p.getValeur();
		return true;
		}
		return true;
	}

	public String getLabelValeur(){
		if(wp==null){
			return null;
		}
		return wp.getLabelValeur();
	}
	public String getLabelPv(){
		return String.valueOf(this.pv);
	}
	public String getLabel(){
		return "Heros";
	}

}