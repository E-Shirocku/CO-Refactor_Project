import java.util.ArrayList;
import java.util.List;

public class VisiteurInteraction implements VisiteurCase {
    private final Heros heros;
    private final List<Runnable> recompensesEnAttente = new ArrayList<>();

    private boolean monstreVivantPresent = false;
    private boolean monstreVaincuCeTour = false;
    private int valeurOrDrop = 0;
    private int pointsGagnes = 0;
    private boolean peutSeDeplacer = true;

    public VisiteurInteraction(Heros heros) {
        this.heros = heros;
    }

    public int getPointsGagnes() {
        return pointsGagnes;
    }

    public boolean peutSeDeplacer() {
        return peutSeDeplacer;
    }

    public boolean isMonstreVaincuCeTour() {
        return monstreVaincuCeTour;
    }

    public int getValeurOrDrop() {
        return valeurOrDrop;
    }

    public boolean hasMonstreVivantPresent() {
        return monstreVivantPresent;
    }

    public void finaliserRencontre() {
        if (peutSeDeplacer || monstreVaincuCeTour) {
            for (Runnable action : recompensesEnAttente) {
                action.run();
            }
        }
        recompensesEnAttente.clear();
    }

    @Override
    public void visiterCaseVide(CaseVide c) {
    }

    @Override
    public void visiterOr(DecorateurOr d) {
        recompensesEnAttente.add(() -> pointsGagnes += d.getValeur());
    }

    @Override
    public void visiterArme(DecorateurArme d) {
        recompensesEnAttente.add(() -> {
            int valArme = d.getAttaque();
            pointsGagnes += valArme;
            heros.setAttaque(valArme);
        });
    }

    @Override
    public void visiterPotion(DecorateurPotion d) {
        recompensesEnAttente.add(() -> {
            int soin = d.getSoin();
            heros.setPv(soin);
            pointsGagnes += soin;
        });
    }

    @Override
    public void visiterMonstre(DecorateurMonstre d) {
        int hpMonstre = d.getHpMonstre();
        if (hpMonstre <= 0) {
            return;
        }

        if (heros.attaque <= 0) {
            monstreVivantPresent = true;
            heros.setPv(-hpMonstre);
        } else {
            peutSeDeplacer = false;
            int attaqueHeros = heros.attaque;
            int hpRestantsMonstre = hpMonstre - attaqueHeros;

            heros.attaque = Math.max(0, attaqueHeros - hpMonstre);

            if (hpRestantsMonstre <= 0) {
                d.setHpMonstre(0);
                monstreVaincuCeTour = true;
                valeurOrDrop = hpMonstre;
            } else {
                d.setHpMonstre(hpRestantsMonstre);
                monstreVivantPresent = true;
            }
        }
    }
}