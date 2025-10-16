package ds2020;

public class Documentaire extends Film {
	private String sujet;
    private static float tarif = 2f;
    
    public Documentaire(String titre, String realisateur, String pays, int duree, String sujet) {
        super(titre, realisateur, pays, duree);
        this.sujet = sujet;
    }
    
    public String toString() {
        return super.toString() + " sujet de documentaire"+sujet;
    }
    
    public float totalVenteBillets() {
        return getNbPlaces()* tarif;
    }
    
    
    

}
