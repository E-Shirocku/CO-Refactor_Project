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

    @Override
    int getSoin() {
        return soin;
    }

    @Override
    int getValeur() {
        return or;
    }

    @Override
    int getAttaque() {
        return attaque;
    }

    @Override
    int getMonstreHp() {
        return hpMonstre;
    }
}
