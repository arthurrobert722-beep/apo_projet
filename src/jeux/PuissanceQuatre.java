
package jeux;

import moteur.Jeu;
import moteur.Joueur;
import moteur.Resultat;

public class PuissanceQuatre implements Jeu {

    private static final int LIGNES = 6;
    private static final int COLONNES = 7;

    private char[][] grille;
    private boolean[][] alignementGagnant;
    private Joueur joueur1;
    private Joueur joueur2;

    public PuissanceQuatre(Joueur joueur1, Joueur joueur2) {
        this.joueur1 = joueur1;
        this.joueur2 = joueur2;
        this.grille = new char[LIGNES][COLONNES];
        this.alignementGagnant = new boolean[LIGNES][COLONNES];

        for (int i = 0; i < LIGNES; i++) {
            for (int j = 0; j < COLONNES; j++) {
                grille[i][j] = ' ';
            }
        }
    }

    private char symbole(Joueur joueur) {
        return joueur == joueur1 ? 'X' : 'O';
    }

    @Override
    public void afficherEtat() {
        System.out.println();

        for (int i = 0; i < LIGNES; i++) {
            for (int j = 0; j < COLONNES; j++) {
                char c = grille[i][j];

                if (alignementGagnant[i][j]) {
                    System.out.print("[" + c + "]");
                } else {
                    System.out.print(" " + c + " ");
                }
            }

            System.out.println();
        }

        System.out.println("---------------------");
        System.out.println(" 1  2  3  4  5  6  7 ");
        System.out.println();
    }

    @Override
    public boolean estCoupValide(String action, Joueur joueur) {
        try {
            int colonne = Integer.parseInt(action) - 1;

            if (colonne < 0 || colonne >= COLONNES) {
                return false;
            }

            return grille[0][colonne] == ' ';

        } catch (NumberFormatException e) {
            return false;
        }
    }

    @Override
    public void jouerCoup(String action, Joueur joueur) {
        int colonne = Integer.parseInt(action) - 1;

        for (int i = LIGNES - 1; i >= 0; i--) {
            if (grille[i][colonne] == ' ') {
                grille[i][colonne] = symbole(joueur);
                break;
            }
        }
    }

    private boolean verifierDirection(
            int ligne, int colonne, int dl, int dc) {

        char pion = grille[ligne][colonne];

        if (pion == ' ') {
            return false;
        }

        for (int k = 1; k < 4; k++) {
            int l = ligne + k * dl;
            int c = colonne + k * dc;

            if (l < 0 || l >= LIGNES
                    || c < 0 || c >= COLONNES
                    || grille[l][c] != pion) {
                return false;
            }
        }

        for (int k = 0; k < 4; k++) {
            alignementGagnant[ligne + k * dl][colonne + k * dc] = true;
        }

        return true;
    }

    @Override
    public Resultat evaluerResultat() {
        for (int i = 0; i < LIGNES; i++) {
            for (int j = 0; j < COLONNES; j++) {

                if (verifierDirection(i, j, 0, 1)
                        || verifierDirection(i, j, 1, 0)
                        || verifierDirection(i, j, 1, 1)
                        || verifierDirection(i, j, 1, -1)) {

                    return Resultat.VICTOIRE;
                }
            }
        }

        for (int j = 0; j < COLONNES; j++) {
            if (grille[0][j] == ' ') {
                return Resultat.EN_COURS;
            }
        }

        return Resultat.MATCH_NUL;
    }

    @Override
public void afficherApercu(String action, Joueur joueur) {
    int colonne = Integer.parseInt(action) - 1;
    int ligne = LIGNES - 1;

    while (grille[ligne][colonne] != ' ') {
        ligne--;
    }

    for (int i = 0; i < LIGNES; i++) {
        for (int j = 0; j < COLONNES; j++) {
            char c = grille[i][j];

            if (i == ligne && j == colonne) {
                c = symbole(joueur);
            }

            System.out.print(" " + c + " ");
        }

        System.out.println();
    }

    System.out.println("---------------------");
    System.out.println(" 1  2  3  4  5  6  7 ");
}

@Override
public void reinitialiser() {
    for (int i = 0; i < LIGNES; i++) {
        for (int j = 0; j < COLONNES; j++) {
            grille[i][j] = ' ';
            alignementGagnant[i][j] = false;
        }
    }
}

}
