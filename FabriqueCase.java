import java.util.Random;

public class FabriqueCase {

    public Case createCase(){
        Case c = new CaseVide();
        Random random = new Random();
        double r = random.nextDouble();
        boolean hasMonster = r < 0.5;
        int nbDecorator = random.nextInt(3) + 1;
        for(int i = 0 ; i < nbDecorator ; i++){

            if(hasMonster && i == nbDecorator - 1){
                int hpMonstre = 1 + random.nextInt(15);
                c = new DecorateurMonstre(c, hpMonstre, 1 + random.nextInt(10));
                continue;
            }
            r = random.nextDouble();
            if(r < 0.4){
                int value = 1 + random.nextInt(10);
                c = new DecorateurOr(c, value);
                continue;
            }
            if(r < 0.75){
                int value = 4 + random.nextInt(7);
                c = new DecorateurArme(c, value);
            }
            else{
                int value = 2 + random.nextInt(5);
                c = new DecorateurPotion(c, value);
            }
        }
        return c;
    }
}
