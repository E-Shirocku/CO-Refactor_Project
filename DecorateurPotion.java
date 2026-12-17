public class DecorateurPotion extends DecorateurBaseCase{
    public DecorateurPotion(Case c, int soin){
        super(c, soin, 0, 0, 0);
    }

    @Override
    public void accept(VisiteurCase v){
        super.accept(v);
        v.visiterPotion(this);
    }

    @Override
    void acceptAffichage(VisiteurAffichage v) {
        super.acceptAffichage(v);
        v.visiterPotion(this);
    }
}
