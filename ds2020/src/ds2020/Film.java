package ds2020;
import java.util.Scanner;
public class Film {
    private String titre;
    private String realisateur;
    private String pays;
    private int duree;
    private int nbPlaces;
public int getNbPlaces() {
    return nbPlaces;
}
public void setNbPlaces(int nbPlaces) {
    this.nbPlaces = nbPlaces;
}
public String toString() {
    return titre + " de " + realisateur + " (" + pays + ") – " + duree + "min.";
}
public Film(String titre, String realisateur, String pays, int duree) {
    this.titre = titre;
    this.realisateur = realisateur;
    this.pays = pays;
    this.duree = duree;
}
public float totalVenteBillets() {
	Scanner scanner=new Scanner(System.in);
	int nbetudient;
	do {
		System.out.print("entrer le nombre de place par film"+titre+":");
		 nbetudient=scanner.nextInt();
	}while(nbetudient>nbPlaces);
	return ((nbetudient*2)+(nbPlaces-nbetudient)*3);
}
}
