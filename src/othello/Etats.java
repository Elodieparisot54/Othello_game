package othello;

import java.util.ArrayList;

public class Etats {
    private char[][] plateau;
    private boolean echec;
    private int joueurQuiJoue; //le numéro 0 correspond au joueur noir et le numéro 1 correspond au joueur blanc
    private DialogueTerminal dialogue;
    private Monde monde;

    //on définit l'état initial (a revoir pas sur que ce soit bien)
    public Etats(){
        this.plateau = new char[8][8];/*initialisation du plateau du jeu vide*/
        this.echec = false;
        this.joueurQuiJoue = 0;
        this.dialogue = new DialogueTerminal(this);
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
        this.monde = new Monde(this);
        this.dialogue.reagir();
    }

    public Etats(Etats e){
        this.plateau = new char[8][8];
        this.echec = false;
        this.joueurQuiJoue = e.getJoueurQuiJoue();
        if(this.joueurQuiJoue == 0){
            this.joueurQuiJoue = 1;
        } else if (this.joueurQuiJoue == 1) {
            this.joueurQuiJoue = 0;
        }
        for(int ligne = 0; ligne<8; ligne++){
            for(int colonne = 0; colonne<8; colonne++){
                this.plateau[ligne][colonne] = e.getCase(ligne, colonne);
            }
        }
        this.monde = e.getMonde();
    }

    public void jouer(int ligne, int colonne){
        if(this.getJoueurQuiJoue() == 0){
            //c'est le joueur noir qui joue
            //on vérifie la verticale ensuite l'horizontale
            if(this.getCase(ligne - 1, colonne) == 'B' && this.getCase(ligne - 2, colonne) == 'N'){
                this.setCase(ligne, colonne, 'N');
                this.setCase(ligne - 1, colonne, 'N');
            }else if (this.getCase(ligne + 1, colonne) == 'B' && this.getCase(ligne + 2, colonne) == 'N') {
                this.setCase(ligne, colonne, 'N');
                this.setCase(ligne + 1, colonne, 'N');
            } else if (this.getCase(ligne, colonne - 1) == 'B' && this.getCase(ligne, colonne - 2) == 'N') {
                this.setCase(ligne, colonne, 'N');
                this.setCase(ligne, colonne - 1, 'N');
            } else if (this.getCase(ligne, colonne + 1) == 'B' && this.getCase(ligne, colonne + 2) == 'N') {
                this.setCase(ligne, colonne, 'N');
                this.setCase(ligne, colonne + 1, 'N');
            }else if(this.getCase(ligne - 1, colonne - 1) == 'B' && this.getCase(ligne - 2, colonne - 2) == 'N') {
                //vérification diagonale haut gauche
                this.setCase(ligne, colonne, 'N');
                this.setCase(ligne - 1, colonne - 1, 'N');
            }else if (this.getCase(ligne + 1, colonne + 1) == 'B' && this.getCase(ligne + 2, colonne + 2) == 'N') {
                //vérification diagonale bas droite
                this.setCase(ligne, colonne, 'N');
                this.setCase(ligne + 1, colonne + 1, 'N');
            }else if(this.getCase(ligne - 1, colonne + 1) == 'B' && this.getCase(ligne - 2, colonne + 2) == 'N'){
                //vérification diagonale haut droite
                this.setCase(ligne, colonne, 'N');
                this.setCase(ligne - 1, colonne + 1, 'N');
            }else if(this.getCase(ligne + 1, colonne - 1) == 'B' && this.getCase(ligne + 2, colonne - 2) == 'N') {
                //vérification diagonale bas gauche
                this.setCase(ligne, colonne, 'N');
                this.setCase(ligne + 1, colonne - 1, 'N');
            }
        }else if(this.getJoueurQuiJoue() == 1){
            //c'est le joueur blanc qui joue
            //on vérifie la verticale en premier puis l'horizontale
            if(this.getCase(ligne - 1, colonne) == 'B' && this.getCase(ligne - 2, colonne) == 'N'){
                this.setCase(ligne, colonne, 'B');
                this.setCase(ligne - 1, colonne, 'B');
            }else if (this.getCase(ligne + 1, colonne) == 'B' && this.getCase(ligne + 2, colonne) == 'N') {
                this.setCase(ligne, colonne, 'B');
                this.setCase(ligne + 1, colonne, 'B');
            } else if (this.getCase(ligne, colonne - 1) == 'B' && this.getCase(ligne, colonne - 2) == 'N') {
                this.setCase(ligne, colonne, 'B');
                this.setCase(ligne, colonne - 1, 'B');
            } else if (this.getCase(ligne, colonne + 1) == 'B' && this.getCase(ligne, colonne + 2) == 'N') {
                this.setCase(ligne, colonne, 'B');
                this.setCase(ligne, colonne + 1, 'B');
            }else if(this.getCase(ligne - 1, colonne - 1) == 'B' && this.getCase(ligne - 2, colonne - 2) == 'N') {
                //vérification diagonale haut gauche
                this.setCase(ligne, colonne, 'N');
                this.setCase(ligne - 1, colonne - 1, 'N');
            }else if (this.getCase(ligne + 1, colonne + 1) == 'B' && this.getCase(ligne + 2, colonne + 2) == 'N') {
                //vérification diagonale bas droite
                this.setCase(ligne, colonne, 'N');
                this.setCase(ligne + 1, colonne + 1, 'N');
            }else if(this.getCase(ligne - 1, colonne + 1) == 'B' && this.getCase(ligne - 2, colonne + 2) == 'N'){
                //vérification diagonale haut droite
                this.setCase(ligne, colonne, 'N');
                this.setCase(ligne - 1, colonne + 1, 'N');
            }else if(this.getCase(ligne + 1, colonne - 1) == 'B' && this.getCase(ligne + 2, colonne - 2) == 'N') {
                //vérification diagonale bas gauche
                this.setCase(ligne, colonne, 'N');
                this.setCase(ligne + 1, colonne - 1, 'N');
            }
        }
        this.dialogue.reagir();
    }

    public Joueur getJoueur(){
        if(this.joueurQuiJoue == 0){
            return this.monde.getJn();
        } else if (this.joueurQuiJoue == 1) {
            return this.monde.getJb();
        }else{
            return null;
        }
    }

    public char[][] getPlateau() {
        return this.plateau;
    }


    public int getJoueurQuiJoue(){
        return this.joueurQuiJoue;
    }

    public void setJoueurQuiJoue(int joueurQuiJoue){
        this.joueurQuiJoue = joueurQuiJoue;
    }

    public char getCase(int ligne, int colonne){
        if(ligne >= 0 && ligne < 8 ){
            if(colonne >= 0 && colonne < 8){
                return this.plateau[ligne][colonne];
            }
        }
        return ' ';
    }

    public void setCase(int ligne, int colonne, char c){
        this.plateau[ligne][colonne] = c;
    }

    public String toString(){
        for(int ligne = 0; ligne<8; ligne++){
            for(int colonne = 0; colonne <8; colonne++){
                System.out.print(this.plateau[ligne][colonne]);
                if(colonne == 7){
                    System.out.print("\n");
                }
            }
        }
        return null;
    }

    public void setEchec(){
        this.echec = true;
    }

    public void setNonEchec(){this.echec = false;}

    public boolean getEchec(){
        return this.echec;
    }

    public Etats successeur(Etats e, int ligne, int colonne, int joueurQuiJoue){
        Etats e2 = new Etats(e);
        if(e.getCase(ligne, colonne) == 'N' || e.getCase(ligne, colonne) == 'B'){
            if(!e.getEchec()){
                e2.setEchec();
            }
        }else{
            e2.setJoueurQuiJoue(joueurQuiJoue);
            if(e2.getJoueurQuiJoue() == 0){
                //c'est le joueur noir qui joue
                //on vérifie la verticale ensuite l'horizontale
                if(e.getCase(ligne - 1, colonne) == 'B' && e.getCase(ligne - 2, colonne) == 'N'){
                    e2.setNonEchec();
                }else if (e.getCase(ligne + 1, colonne) == 'B' && e.getCase(ligne + 2, colonne) == 'N') {
                    e2.setNonEchec();
                } else if (e.getCase(ligne, colonne - 1) == 'B' && e.getCase(ligne, colonne - 2) == 'N') {
                    e2.setNonEchec();
                } else if (e.getCase(ligne, colonne + 1) == 'B' && e.getCase(ligne, colonne + 2) == 'N') {
                    e2.setNonEchec();
                }else if(e.getCase(ligne - 1, colonne - 1) == 'B' && e.getCase(ligne - 2, colonne - 2) == 'N') {
                    //vérification diagonale haut gauche
                    e2.setNonEchec();
                }else if (e.getCase(ligne + 1, colonne + 1) == 'B' && e.getCase(ligne + 2, colonne + 2) == 'N') {
                    //vérification diagonale bas droite
                    e2.setNonEchec();
                }else if(e.getCase(ligne - 1, colonne + 1) == 'B' && e.getCase(ligne - 2, colonne + 2) == 'N'){
                    //vérification diagonale haut droite
                    e2.setNonEchec();
                }else if(e.getCase(ligne + 1, colonne - 1) == 'B' && e.getCase(ligne + 2, colonne - 2) == 'N') {
                    //vérification diagonale bas gauche
                    e2.setNonEchec();
                }else{
                    e2.setEchec();
                }
            }else if(e2.getJoueurQuiJoue() == 1){
                //c'est le joueur blanc qui joue
                //on vérifie la verticale en premier puis l'horizontale
                if(e.getCase(ligne - 1, colonne) == 'B' && e.getCase(ligne - 2, colonne) == 'N'){
                    e2.setNonEchec();
                }else if (e.getCase(ligne + 1, colonne) == 'B' && e.getCase(ligne + 2, colonne) == 'N') {
                    e2.setNonEchec();
                } else if (e.getCase(ligne, colonne - 1) == 'B' && e.getCase(ligne, colonne - 2) == 'N') {
                    e2.setNonEchec();
                } else if (e.getCase(ligne, colonne + 1) == 'B' && e.getCase(ligne, colonne + 2) == 'N') {
                    e2.setNonEchec();
                }else if(e.getCase(ligne - 1, colonne - 1) == 'B' && e.getCase(ligne - 2, colonne - 2) == 'N') {
                    //vérification diagonale haut gauche
                    e2.setNonEchec();
                }else if (e.getCase(ligne + 1, colonne + 1) == 'B' && e.getCase(ligne + 2, colonne + 2) == 'N') {
                    //vérification diagonale bas droite
                    e2.setNonEchec();
                }else if(e.getCase(ligne - 1, colonne + 1) == 'B' && e.getCase(ligne - 2, colonne + 2) == 'N'){
                    //vérification diagonale haut droite
                    e2.setNonEchec();
                }else if(e.getCase(ligne + 1, colonne - 1) == 'B' && e.getCase(ligne + 2, colonne - 2) == 'N') {
                    //vérification diagonale bas gauche
                    e2.setNonEchec();
                }else{
                    e2.setEchec();
                }
            }
        }
        return e2;
    }

    //idk si elle sert à quelque chose ici du coup, vu que j'ai fait une autre classe
    public ArrayList<Etats> ListeEtatsSuccesseurs(Etats e, int joueurQuiJoue){
        ArrayList<Etats> liste = new ArrayList<>(65);
        if(e.getJoueurQuiJoue() != joueurQuiJoue){
            e.setJoueurQuiJoue(joueurQuiJoue);
        }
        Etats e2;
        for(int ligne = 0; ligne < 8; ligne++){
            for(int colonne = 0; colonne < 8; colonne++){
                e2 = successeur(e, ligne, colonne, e.getJoueurQuiJoue());
                if(!e2.getEchec()){
                    liste.add(e2);
                }
            }
        }
        return liste;
    }

    public Monde getMonde() {
        return monde;
    }
}
