import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

public class VisiteurAffichage {
    private Color couleurFond = Color.LIGHT_GRAY;
    private String labelPv = null;
    private final List<String> elements = new ArrayList<>();
    private int valeurTotale = 0;

    public Color getCouleurFond() {
        return couleurFond;
    }

    public String getLabelPv() {
        return labelPv;
    }

    public List<String> getElements() {
        return elements;
    }

    public int getValeurTotale() {
        return valeurTotale;
    }

    public void visiterCaseVide(CaseVide c) {
    }

    public void visiterHeros(Heros h) {
        couleurFond = Color.CYAN;
        labelPv = String.valueOf(h.pv);
        String ligne = "Heros";
        if (h.attaque > 0) {
            ligne += " (Atq:" + h.attaque + ")";
        }
        elements.add(ligne);
    }

    public void visiterMonstre(DecorateurMonstre d) {
        if (d.getHpMonstre() > 0) {
            couleurFond = Color.RED;
            labelPv = String.valueOf(d.getHpMonstre());
            elements.add("Monstre");
        }
    }

    public void visiterArme(DecorateurArme d) {
        if (couleurFond == Color.LIGHT_GRAY || couleurFond == Color.GRAY) {
            couleurFond = Color.ORANGE;
        }
        elements.add("Arme (" + d.getAttaque() + ")");
        valeurTotale += d.getAttaque();
    }

    public void visiterPotion(DecorateurPotion d) {
        if (couleurFond == Color.LIGHT_GRAY || couleurFond == Color.GRAY) {
            couleurFond = Color.GREEN;
        }
        elements.add("Potion (" + d.getSoin() + ")");
        valeurTotale += d.getSoin();
    }

    public void visiterOr(DecorateurOr d) {
        if (couleurFond == Color.LIGHT_GRAY || couleurFond == Color.GRAY) {
            couleurFond = Color.YELLOW;
        }
        elements.add("Or (" + d.getValeur() + ")");
        valeurTotale += d.getValeur();
    }
}
