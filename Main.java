package jeux;

import java.util.Scanner;
import moteur.Joueur;
import moteur.MoteurJeu;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Joueur joueur1 = new Joueur("Joueur 1");
        Joueur joueur2 = new Joueur("Joueur 2");

        boolean continuer = true;

        while (continuer) {

            System.out.println("\n===== MENU DES JEUX =====");
            System.out.println("1. Tic-tac-toe");
            System.out.println("2. Puissance-quatre");
            System.out.println("0. Quitter");
            System.out.print("Votre choix : ");

            String choix = scanner.nextLine();

            switch (choix) {

                case "1":
                    System.out.println("\n===== TIC-TAC-TOE =====");
                    TicTacToe ticTacToe =
                        new TicTacToe(joueur1, joueur2);

                    MoteurJeu moteur1 =
                        new MoteurJeu(ticTacToe, joueur1, joueur2, scanner);

                    moteur1.jouer();
                    break;

                case "2":
                    System.out.println("\n===== PUISSANCE-QUATRE =====");
                    PuissanceQuatre puissanceQuatre =
                        new PuissanceQuatre(joueur1, joueur2);

                    MoteurJeu moteur2 =
                        new MoteurJeu(puissanceQuatre, joueur1, joueur2, scanner);

                    moteur2.jouer();
                    break;

                case "0":
                    continuer = false;
                    System.out.println("Au revoir !");
                    break;

                default:
                    System.out.println("Choix invalide.");
            }
        }

        scanner.close();
    }
}