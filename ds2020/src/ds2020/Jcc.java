package ds2020;

public class Jcc {
    private Film[] competition;
    private int annee;
    private int nbF;
    public static final int NBFMAX = 30;
 
    public void ajoutFilm(Film f) {
        if (nbF < NBFMAX) {
            competition[nbF] = f;
            nbF++;
        } else {
            System.out.println("la competition est au complet ");
        }
    }
    
    public void listeFilmsJCC() {
        System.out.println("liste des films en competition au " + annee + " :");
        for (int i = 0; i < nbF; i++) {
            System.out.println("- " + competition[i]);
        }
    }
    
    public float totalVenteBilletsJCC() {
        float total = 0;
        for (int i = 0; i < nbF; i++) {
            total += competition[i].totalVenteBillets();
        }
        return total;
    }
    
    public static void main(String[] args) {
    	Jcc jcc2021 = new Jcc();
    	Documentaire f1 = new Documentaire("le dernier refuge", "ousman", "mali", 86, "la guerre civile");
        f1.setNbPlaces(30);
        Film f2 = new Film("insurrection", "jilani saadi", "tunisie", 105);
        f2.setNbPlaces(45);
        jcc2021.ajoutFilm(f1);
        jcc2021.ajoutFilm(f2);
        jcc2021.listeFilmsJCC();
        float totalVente=jcc2021.totalVenteBilletsJCC();
        System.out.println("total ventes jcc 2021 : " + totalVente + " DT");

    }
}
