public class DecorateurArme extends DecorateurBaseCase{

    public DecorateurArme(Case c, int value) {
        super(c, 0, 0, value, 0);
    }

    @Override
    public void accept(VisiteurCase v){
        super.accept(v);
        v.visiterArme(this);
    }

    @Override
    void acceptAffichage(VisiteurAffichage v) {
        super.acceptAffichage(v);
        v.visiterArme(this);
    }
}
