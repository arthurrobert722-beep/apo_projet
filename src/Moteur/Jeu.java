package moteur;

public interface Jeu {

    void afficherEtat();

    void afficherApercu(String action, Joueur joueur);

    boolean estCoupValide(String action, Joueur joueur);

    void jouerCoup(String action, Joueur joueur);

    void reinitialiser();

    Resultat evaluerResultat();
}