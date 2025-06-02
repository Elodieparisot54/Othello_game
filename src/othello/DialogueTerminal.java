package othello;

import java.util.Scanner;

public class DialogueTerminal {
    private Etats etat;

    /**
     * Constructeur pour tout ce qui est en rapport avec le terminal
     * @param e L'état actuel
     */
    public DialogueTerminal(Etats e){
        this.etat = e;
    }

    /**
     * Modifier l'état lié au terminal
     * @param e Le nouvel état
     */
    public void setEtat(Etats e){
        this.etat = e;
    }

    /**
     * Affichage du début de partie
     * @return Le nombre d'ordi (0 || 1 || 2)
     */
    public int reagirDebutDePartie(){
        System.out.println("Bienvenue sur le jeu de plateau Othello !");
        System.out.println("Combien d'ordi il faut-il ? (0 à 2) ");
        Scanner scan = new Scanner(System.in);
        int nbOrdi = scan.nextInt();
        while (nbOrdi > 2 || nbOrdi < 0){
            System.out.println("Le nombre d'ordi doit être 0, 1 ou 2, veuillez redonner un nombre.");
            nbOrdi = scan.nextInt();
        }
        return nbOrdi;
    }

    public double[] choixOption(){
        System.out.println("Vous avez plusieurs choix d'option pour l'ordinateur veuillez en choisir une: ");
        System.out.println("1: Il n'y a aucune préférences.");
        System.out.println("2: On préfère les bords.");
        System.out.println("3: On préfère les coins.");
        System.out.println("4: On préfère les coins et les bords.");
        System.out.println("5: On préfère le nombre de pions total.");
        System.out.println("6: On préfère le nombre de pions totaux et les bords.");
        System.out.println("7: On préfère le nombre de pions totaux et les coins.");
        System.out.println("8: On préfère les coins plus que les bords et les bords plus que le nombre totaux de pions.");
        Scanner scan = new Scanner(System.in);
        int optionChoisie = scan.nextInt();
        while(optionChoisie < 1 || optionChoisie > 8){
            System.out.println("L'option choisie est incorrecte veuillez donner une option parmi les 8 présentes: ");
            System.out.println("1: Il n'y a aucune préférences.");
            System.out.println("2: On préfère les bords.");
            System.out.println("3: On préfère les coins.");
            System.out.println("4: On préfère les coins et les bords.");
            System.out.println("5: On préfère le nombre de pions total.");
            System.out.println("6: On préfère le nombre de pions totaux et les bords.");
            System.out.println("7: On préfère le nombre de pions totaux et les coins.");
            System.out.println("8: On préfère les coins plus que les bords et les bords plus que le nombre totaux de pions.");
            optionChoisie = scan.nextInt();
        }
        double[] option = new double[]{0.0, 0.0, 0.0};
        switch (optionChoisie){
            case 1: option = new double[]{1.0, 1.0, 1.0};
                    break;
            case 2: option = new double[]{1.0, 1.0, 3.0};
                    break;
            case 3: option = new double[]{1.0, 3.0, 1.0};
                    break;
            case 4: option = new double[]{1.0, 3.0, 3.0};
                    break;
            case 5: option = new double[]{3.0, 1.0, 1.0};
                    break;
            case 6: option = new double[]{3.0, 1.0, 3.0};
                    break;
            case 7: option = new double[]{3.0, 3.0, 1.0};
                    break;
            case 8: option = new double[]{2.0, 5.0, 6.0};
                    break;
        }
        return option;
    }

    /**
     * Affichage permettant de régler la profondeur de parcours du/des ordi
     * @return La profondeur de parcours pour les ordis (> 0)
     */
    public int reglerProfondeur(){
        System.out.println("Choississez la profondeur de parcour pour l'IA");
        Scanner scan = new Scanner(System.in);
        int profondeur = scan.nextInt();
        while(profondeur <= 0){
            System.out.println("La profondeur doit être supérieure à 0, veuillez redonner une nouvelle profondeur");
            profondeur = scan.nextInt();
        }
        return profondeur;
    }

    /**
     * Affichage de la fin de partie
     * @param scoreGagnant Le score du gagnant
     * @param gagnant Le joueur gagnant
     */
    public void reagirFinDePartie(int scoreGagnant, int gagnant){
        System.out.print("La partie est finie c'est le joueur ");
        if(gagnant == 0){
            System.out.print("Noir qui a gagné !\n");
            System.out.print("Le joueur a gagné avec un total de " + scoreGagnant + " points.\n");
        }else if(gagnant == 1){
            System.out.print("Blanc qui a gagné !\n");
            System.out.print("Le joueur a gagné avec un total de " + scoreGagnant + " ponits.\n");
        }else{
            System.out.print("Aucun joueur n'a gagné. Match null !");
        }
    }

    /**
     * Affichage qui permet de jouer de façon générale
     */
    public void reagir(){
        this.etat.afficherEtat();
        if(this.etat.getNbOrdi() == 1){
            if(this.etat.getJoueurQuiJoue() == 0){
                Scanner scan = new Scanner(System.in);
                if(this.etat.getEchec()){
                    System.out.print("Il n'y a plus de coup possible c'est perdu");
                    if(this.etat.getScoreNoir() > this.etat.getScoreBlanc()){
                        this.reagirFinDePartie(this.etat.getScoreNoir(), 0);
                    } else if (this.etat.getScoreNoir() < this.etat.getScoreBlanc()) {
                        this.reagirFinDePartie(this.etat.getScoreBlanc(), 1);
                    }else{
                        this.reagirFinDePartie(0, 3);
                    }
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
            }else{
                this.etat.jouerIA();
            }
        }else if(this.etat.getNbOrdi() == 2){
            this.etat.jouerIA();
        }else{
            Scanner scan = new Scanner(System.in);
            if(this.etat.getEchec()){
                System.out.print("Il n'y a plus de coup possible c'est perdu");
                if(this.etat.getScoreNoir() > this.etat.getScoreBlanc()){
                    this.reagirFinDePartie(this.etat.getScoreNoir(), 0);
                } else if (this.etat.getScoreNoir() < this.etat.getScoreBlanc()) {
                    this.reagirFinDePartie(this.etat.getScoreBlanc(), 1);
                }else{
                    this.reagirFinDePartie(0, 3);
                }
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
}
