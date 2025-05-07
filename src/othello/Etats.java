package othello;

public class Etats {
    private char[][] plateau;
    private boolean echec;

    //on définit l'état initial (a revoir pas sur que ce soit bien)
    public Etats(){
        this.plateau = new char[8][8];/*initialisation du plateau du jeu vide*/
        this.echec = false;
        for(int ligne = 0; ligne<8; ligne++){
            for(int colone = 0; colone<8; colone++){
                if(ligne == 3 && colone == 3 || ligne == 4 && colone == 4){
                    this.plateau[ligne][colone] = 'B';//on met B pour les pions blancs
                } else if (ligne == 4 && colone == 3 || ligne == 3 && colone == 4) {
                    this.plateau[ligne][colone] = 'N';//on met N pour les pions noirs
                }else{
                    this.plateau[ligne][colone] = 'O';/*les cases O représentent des cases du jeu vide*/
                }
            }
        }
    }

    public Etats(Etats e){
        this.plateau = new char[8][8];
        this.echec = false;
        for(int ligne = 0; ligne<8; ligne++){
            for(int colonne = 0; colonne<8; colonne++){
                this.plateau[ligne][colonne] = e.getCase(ligne, colonne);
            }
        }
    }

    public char getCase(int ligne, int colonne){
        return this.plateau[ligne][colonne];
    }

    public String toString(){
        for(int ligne = 0; ligne<8; ligne++){
            for(int colone = 0; colone<8; colone++){
                System.out.print(this.plateau[ligne][colone]);
                if(colone == 7){
                    System.out.print("\n");
                }
            }
        }
        return null;
    }

    public void setEchec(){
        this.echec = true;
    }
}
