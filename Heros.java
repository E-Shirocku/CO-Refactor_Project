public class Heros extends Case {
	protected int pv;
	protected int attaque;
	protected int dernierPointsGagnes;

	public Heros() {
		this.pv = 10;
		this.attaque = 0;
		this.dernierPointsGagnes = 0;
	}


	public int getDernierPointsGagnes() {
		return this.dernierPointsGagnes;
	}

	public void setPv(int v) throws IllegalStateException {
		pv += v;
		if (pv <= 0) {
			throw new IllegalStateException("mort");
		}
	}

	public void setAttaque(int valeur) {
		if (valeur > attaque) {
			attaque = valeur;
		}
	}

	public boolean rencontrer(Case c) {
		VisiteurInteraction visiteur = new VisiteurInteraction(this);
		c.accept(visiteur);
		visiteur.finaliserRencontre();
		this.dernierPointsGagnes = visiteur.getPointsGagnes();
		return visiteur.peutSeDeplacer();
	}

	@Override
	void accept(VisiteurCase v) {
		// Le héros est sur le plateau, pas une case décorée
	}

	@Override
	void acceptAffichage(VisiteurAffichage v) {
		v.visiterHeros(this);
	}

	public String getLabelValeur() {
		if (this.attaque <= 0) {
			return null;
		}
		return String.valueOf(this.attaque);
	}

	public String getLabelPv() {
		return String.valueOf(this.pv);
	}

	public String getLabel() {
		return "Heros";
	}


}