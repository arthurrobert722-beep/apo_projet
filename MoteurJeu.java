
package moteur;

import java.util.Scanner;

public class MoteurJeu {

    private Jeu jeu;
    private Joueur joueur1;
    private Joueur joueur2;
    private Scanner scanner;
    private int joueurCourant;

    public MoteurJeu(Jeu jeu, Joueur joueur1, Joueur joueur2, Scanner scanner) {
    this.jeu = jeu;
    this.joueur1 = joueur1;
    this.joueur2 = joueur2;
    this.scanner = scanner;
    this.joueurCourant = 0;
}

    public Resultat jouer() {
        Resultat resultat = Resultat.EN_COURS;
        joueurCourant = 0;
        jeu.afficherEtat();

        while (resultat == Resultat.EN_COURS) {
            Joueur joueur = getJoueurCourant();

            System.out.println("\nAu tour de " + joueur.getNom());
            System.out.println("Tapez q pour quitter la partie.");

            while (true) {
                System.out.print("Entrez votre coup : ");
                String action = scanner.nextLine();

                if (action.equalsIgnoreCase("q")) {
                 System.out.println("Partie abandonnée.");
                return Resultat.EN_COURS;
}

                if (action.equalsIgnoreCase("q")) {
                    System.out.println("Partie abandonnée.");
                    return Resultat.ABANDON;
                }

                if (!jeu.estCoupValide(action, joueur)) {
                    System.out.println("Coup invalide. Réessayez.");
                    continue;
                }

                System.out.println("\nAperçu du coup :");
                jeu.afficherApercu(action, joueur);

                System.out.println("Appuyez sur Entrée pour confirmer.");
                scanner.nextLine();

                jeu.jouerCoup(action, joueur);
                break;
            }

            jeu.afficherEtat();
            resultat = jeu.evaluerResultat();

            if (resultat == Resultat.EN_COURS) {
                changerJoueur();
            }
        }

        if (resultat == Resultat.VICTOIRE) {
            System.out.println("Victoire de " + getJoueurCourant().getNom() + " !");
        } else {
            System.out.println("Match nul !");
        }

        return resultat;
    }

    public void jouerSession() {
        int score1 = 0;
        int score2 = 0;
        boolean continuer = true;

        while (continuer) {
            jeu.reinitialiser();

            System.out.println("\n===== NOUVELLE PARTIE =====");
            Resultat resultat = jouer();

            if (resultat == Resultat.VICTOIRE) {
                if (joueurCourant == 0) {
                    score1++;
                } else {
                    score2++;
                }
            }

            if (resultat == Resultat.ABANDON) {
                continuer = false;
            } else {
                System.out.println("\n===== SCORE =====");
                System.out.println(joueur1.getNom() + " : " + score1);
                System.out.println(joueur2.getNom() + " : " + score2);

                System.out.print("\nVoulez-vous rejouer ? (o/n) : ");
                String reponse = scanner.nextLine();

                if (!reponse.equalsIgnoreCase("o")) {
                    continuer = false;
                }
            }
        }

        System.out.println("\n===== SCORE FINAL =====");
        System.out.println(joueur1.getNom() + " : " + score1);
        System.out.println(joueur2.getNom() + " : " + score2);
        System.out.println("Fin de la session.");
    }

    private Joueur getJoueurCourant() {
        if (joueurCourant == 0) {
            return joueur1;
        }
        return joueur2;
    }

    private void changerJoueur() {
        joueurCourant = 1 - joueurCourant;
    }
}
