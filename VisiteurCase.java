public interface VisiteurCase {
    void visiterCaseVide(CaseVide c);
    void visiterOr(DecorateurOr d);
    void visiterArme(DecorateurArme d);
    void visiterPotion(DecorateurPotion d);
    void visiterMonstre(DecorateurMonstre d);
}
