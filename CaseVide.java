public class CaseVide extends Case{

    int getSoin() {
        return 0;
    }

    int getValeur() {
        return 0;
    }

    int getAttaque() {
        return 0;
    }

    int getMonstreHp() {
        return 0;
    }

    @Override
    void accept(VisiteurCase v) {
        v.visiterCaseVide(this);
    }

    @Override
    void acceptAffichage(VisiteurAffichage v) {
        v.visiterCaseVide(this);
    }

    @Override
    public String toString(){
        return "";
    }
}
