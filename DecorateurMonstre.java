import java.util.Random;

public class DecorateurMonstre extends DecorateurBaseCase{

    public DecorateurMonstre(Case c, int hpMonstre, int valeur){
        super(c, 0, valeur, 0, hpMonstre);
    }

    @Override
    public void accept(VisiteurCase v){
        super.accept(v);
        v.visiterMonstre(this);
    }

    @Override
    void acceptAffichage(VisiteurAffichage v) {
        super.acceptAffichage(v);
        v.visiterMonstre(this);
    }
}
