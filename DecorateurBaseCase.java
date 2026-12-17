public class DecorateurBaseCase extends Case{
    public Case _original;
    private int soin = 0;
    private int or = 0;
    private int attaque = 0;
    private int hpMonstre = 0;

    public DecorateurBaseCase(Case c, int soin, int or, int attaque, int hpMonstre){
        _original = c;
        this.soin = soin;
        this.or = or;
        this.attaque = attaque;
        this.hpMonstre = hpMonstre;
    }

    int getSoin() {
        return soin;
    }

    int getValeur() {
        return or;
    }

    int getAttaque() {
        return attaque;
    }

    int getHpMonstre() {
        return hpMonstre;
    }

    void setHpMonstre(int hpMonstre){ this.hpMonstre = hpMonstre; }



    @Override
    void accept(VisiteurCase v) {
        if (_original != null) {
            _original.accept(v);
        }
    }

    @Override
    void acceptAffichage(VisiteurAffichage v) {
        if (_original != null) {
            _original.acceptAffichage(v);
        }
    }
}
