package othello;

import java.util.Scanner;

public class DialogueTerminal {
    private Etats etat;

    public DialogueTerminal(Etats e){
        this.etat = e;
    }

    public void setEtat(Etats e){
        this.etat = e;
    }

    public void reagirFinDePartie(int scoreGagnant, int gagnant){
        System.out.print("La partie est finie c'est le joueur ");
        if(gagnant == 0){
            System.out.print("Noir qui a gagné !");
            System.out.print("\n");
            System.out.print("Le joueur a gagné avec un total de ");
            System.out.print(scoreGagnant);
            System.out.print(" points.");
            System.out.print("\n");
        }else if(gagnant == 1){
            System.out.print("Blanc qui a gagné !");
            System.out.print("\n");
            System.out.print("Le joueur a gagné avec un total de ");
            System.out.print(scoreGagnant);
            System.out.print(" points.");
            System.out.print("\n");
        }else{
            System.out.print("Aucun joueur n'a gagné.");
        }
    }

    public void reagir(){
        char[][] plateau = this.etat.getPlateau();
        System.out.print("   ");
        for(int i = 0; i < 8; i++){
            int ligne = i + 1;
            System.out.print(ligne + " ");
        }
        System.out.print("\n");
        for(int ligne = 0; ligne < 8; ligne++){
            int i = ligne + 1;
            System.out.print(i);
            System.out.print("  ");
            for(int colonne = 0; colonne < 8; colonne++){
                System.out.print(plateau[ligne][colonne] + " ");
            }
            System.out.print("\n");
        }
        Scanner scan = new Scanner(System.in);
        if(this.etat.getEchec()){
            System.out.print("Il n'y a plus de coup possible c'est perdu");
        }else {
            if(this.etat.getJoueurQuiJoue() == 0){
                System.out.println("C'est au tour du joueur: Noir");
                System.out.println("Veuillez donner un numéro de 0 à 7 pour la ligne: ");
                int ligne = scan.nextInt();
                System.out.println("Veuillez donner un numéro de 0 à 7 pour la colonne: ");
                int colonne = scan.nextInt();
                ligne = ligne - 1;
                colonne = colonne - 1;
                while(ligne < 0 || ligne > 7){
                    System.out.println("Erreur la ligne est incorrecte veuillez redonner un numéro de ligne: ");
                    ligne = scan.nextInt();
                    ligne = ligne - 1;
                }
                while(colonne < 0 || colonne > 7){
                    System.out.println("Erreur la ligne est incorrecte veuillez redonner un numéro de colonne: ");
                    colonne = scan.nextInt();
                    colonne = colonne - 1;
                }
                this.etat.jouer(ligne, colonne);
            } else if (this.etat.getJoueurQuiJoue() == 1) {
                System.out.println("C'est au tour du joueur: Blanc");
                System.out.println("Veuillez donner un numéro de 0 à 7 pour la ligne: ");
                int ligne = scan.nextInt();
                System.out.println("Veuillez donner un numéro de 0 à 7 pour la colonne: ");
                int colonne = scan.nextInt();
                ligne = ligne - 1;
                colonne = colonne - 1;
                while(ligne < 0 || ligne > 7){
                    System.out.println("Erreur la ligne est incorrecte veuillez redonner un numéro de ligne: ");
                    ligne = scan.nextInt();
                    ligne = ligne - 1;
                }
                while(colonne < 0 || colonne > 7){
                    System.out.println("Erreur la ligne est incorrecte veuillez redonner un numéro de colonne: ");
                    colonne = scan.nextInt();
                    colonne = colonne - 1;
                }
                this.etat.jouer(ligne, colonne);
            }
        }
    }
}
