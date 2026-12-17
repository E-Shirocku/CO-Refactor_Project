public class DecorateurOr extends DecorateurBaseCase{
    public DecorateurOr(Case c, int or){
        super(c, 0, or, 0, 0);
    }

    @Override
    public void accept(VisiteurCase v){
        super.accept(v);
        v.visiterOr(this);
    }

    @Override
    void acceptAffichage(VisiteurAffichage v) {
        super.acceptAffichage(v);
        v.visiterOr(this);
    }
}
