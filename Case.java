abstract class Case{
	//TODO retirer valeur
	protected int valeur=0;
	abstract int getSoin();
	abstract int getValeur();
	abstract int getAttaque();
	abstract int getMonstreHp();

	public static Case newCase(){
		double r=Math.random();
		Case res;
		if(r<0.5){
			res=new Monstre();
		}else{
			res=CaseBonus.newCase();
		}	
		return res;
	} 

}