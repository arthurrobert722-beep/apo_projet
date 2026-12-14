
package jeux;

import moteur.Jeu;
import moteur.Joueur;
import moteur.Resultat;

public class TicTacToe implements Jeu {

    private char[][] grille;
    private boolean[][] alignementGagnant;
    private Joueur joueur1;
    private Joueur joueur2;

    public TicTacToe(Joueur joueur1, Joueur joueur2) {
        this.joueur1 = joueur1;
        this.joueur2 = joueur2;
        this.grille = new char[3][3];
        this.alignementGagnant = new boolean[3][3];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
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

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                char c = grille[i][j];

                if (alignementGagnant[i][j]) {
                    System.out.print("[" + c + "]");
                } else {
                    System.out.print(" " + c + " ");
                }

                if (j < 2) {
                    System.out.print("|");
                }
            }

            System.out.println();

            if (i < 2) {
                System.out.println("---+---+---");
            }
        }

        System.out.println();
    }

    @Override
    public boolean estCoupValide(String action, Joueur joueur) {
        try {
            int numero = Integer.parseInt(action);

            if (numero < 1 || numero > 9) {
                return false;
            }

            int ligne = (numero - 1) / 3;
            int colonne = (numero - 1) % 3;

            return grille[ligne][colonne] == ' ';

        } catch (NumberFormatException e) {
            return false;
        }
    }

    @Override
    public void jouerCoup(String action, Joueur joueur) {
        int numero = Integer.parseInt(action);

        int ligne = (numero - 1) / 3;
        int colonne = (numero - 1) % 3;

        grille[ligne][colonne] = symbole(joueur);
    }

    @Override
    public Resultat evaluerResultat() {
        for (int i = 0; i < 3; i++) {

            if (grille[i][0] != ' '
                    && grille[i][0] == grille[i][1]
                    && grille[i][1] == grille[i][2]) {

                for (int j = 0; j < 3; j++) {
                    alignementGagnant[i][j] = true;
                }

                return Resultat.VICTOIRE;
            }

            if (grille[0][i] != ' '
                    && grille[0][i] == grille[1][i]
                    && grille[1][i] == grille[2][i]) {

                for (int j = 0; j < 3; j++) {
                    alignementGagnant[j][i] = true;
                }

                return Resultat.VICTOIRE;
            }
        }

        if (grille[0][0] != ' '
                && grille[0][0] == grille[1][1]
                && grille[1][1] == grille[2][2]) {

            for (int i = 0; i < 3; i++) {
                alignementGagnant[i][i] = true;
            }

            return Resultat.VICTOIRE;
        }

        if (grille[0][2] != ' '
                && grille[0][2] == grille[1][1]
                && grille[1][1] == grille[2][0]) {

            for (int i = 0; i < 3; i++) {
                alignementGagnant[i][2 - i] = true;
            }

            return Resultat.VICTOIRE;
        }

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (grille[i][j] == ' ') {
                    return Resultat.EN_COURS;
                }
            }
        }

        return Resultat.MATCH_NUL;
    }

    @Override
public void afficherApercu(String action, Joueur joueur) {
    int numero = Integer.parseInt(action);
    int ligne = (numero - 1) / 3;
    int colonne = (numero - 1) % 3;

    for (int i = 0; i < 3; i++) {
        for (int j = 0; j < 3; j++) {
            char c = grille[i][j];

            if (i == ligne && j == colonne) {
                c = symbole(joueur);
            }

            System.out.print(" " + c + " ");

            if (j < 2) {
                System.out.print("|");
            }
        }

        System.out.println();

        if (i < 2) {
            System.out.println("---+---+---");
        }
    }
}


    @Override
public void reinitialiser() {
    for (int i = 0; i < 3; i++) {
        for (int j = 0; j < 3; j++) {
            grille[i][j] = ' ';
            alignementGagnant[i][j] = false;
        }
    }
}
}
