package othello;

import java.util.ArrayList;

public class Etats {
    private char[][] plateau;
    private boolean echec;
    private int joueurQuiJoue; //le numéro 0 correspond au joueur noir et le numéro 1 correspond au joueur blanc
    private DialogueTerminal dialogue;
    private Monde monde;
    private int nbOrdi;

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
                    this.plateau[ligne][colone] = '.';/*les cases O représentent des cases du jeu vide*/
                }
            }
        }
        this.nbOrdi = this.dialogue.reagirDebutDePartie();
        int profondeur = 0;
        if (this.nbOrdi != 0){
            profondeur = this.dialogue.reglerProfondeur();
        }
        double[] option1 = {0.0, 0.0, 0.0};
        double[] option2 = {0.0, 0.0, 0.0};
        if(this.nbOrdi == 1){
            option1 = this.dialogue.choixOption();
        } else if (this.nbOrdi == 2) {
            option1 = this.dialogue.choixOption();
            option2 = this.dialogue.choixOption();
        }
        this.monde = new Monde(this, nbOrdi, profondeur, option1, option2);
        this.dialogue.reagir();
    }

    public Etats(int nbOrdi, int profondeur, double[] option1, double[] option2){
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
                    this.plateau[ligne][colone] = '.';/*les cases O représentent des cases du jeu vide*/
                }
            }
        }
        this.monde = new Monde(this, nbOrdi, profondeur, option1, option2);
    }

    public Etats(Etats e){
        this.plateau = new char[8][8];
        this.echec = e.getEchec();
        this.joueurQuiJoue = e.getJoueurQuiJoue();
        for(int ligne = 0; ligne<8; ligne++){
            for(int colonne = 0; colonne<8; colonne++){
                this.plateau[ligne][colonne] = e.getCase(ligne, colonne);
            }
        }
        this.monde = e.getMonde();
    }

    public int getNbOrdi(){
        return this.nbOrdi;
    }

    public void reagir(){
        this.dialogue.setEtat(this);
        this.dialogue.reagir();
    }

    public void reagirFinDePartie(){
        if(this.monde.getScoreNoir() > this.monde.getScoreBlanc()){
            this.dialogue.reagirFinDePartie(this.monde.getScoreNoir(), 0);
        } else if (this.monde.getScoreNoir() < this.monde.getScoreBlanc()) {
            this.dialogue.reagirFinDePartie(this.monde.getScoreBlanc(), 1);
        }else{
            this.dialogue.reagirFinDePartie(0, 9);
        }
    }

    public void jouer(int ligne, int colonne){
        if(this.getJoueurQuiJoue() == 0){
            this.monde.jouer(ligne, colonne, 0);
        }else if(this.getJoueurQuiJoue() == 1){
            this.monde.jouer(ligne, colonne, 1);
        }
    }

    public void jouerIA(){
        if(this.nbOrdi == 1){
            this.monde.jouerIA(0);
        } else if (this.nbOrdi == 2) {
            if(this.joueurQuiJoue == 0){
                this.monde.jouerIA(0);
            }else{
                this.monde.jouerIA(1);
            }
        }
    }

    public int getBords(int joueur){
        if(joueur == 0){
            int nbPionsNoirsBords = 0;
            for(int i = 0; i < 8; i++){
                if (this.plateau[0][i] == 'N' || this.plateau[7][i] == 'N' || this.plateau[i][0] == 'N' || this.plateau[i][7] == 'N') {
                    nbPionsNoirsBords++;
                }
            }
            return nbPionsNoirsBords;
        }else{
            int nbPionsBlancsBords = 0;
            for(int i = 0; i < 8; i++){
                if (this.plateau[0][i] == 'B' || this.plateau[7][i] == 'B' || this.plateau[i][0] == 'B' || this.plateau[i][7] == 'B') {
                    nbPionsBlancsBords++;
                }
            }
            return nbPionsBlancsBords;
        }
    }

    public int getCoins(int joueur){
        if(joueur == 0){
            int nbCoinsNoirsPions = 0;
            if(this.plateau[0][0] == 'N' || this.plateau[0][8] == 'N' || this.plateau[8][0] == 'N' || this.plateau[8][8] == 'N'){
                nbCoinsNoirsPions++;
            }
            return nbCoinsNoirsPions;
        }else{
            int nbCoinsBlancsPions = 0;
            if(this.plateau[0][0] == 'N' || this.plateau[0][8] == 'N' || this.plateau[8][0] == 'N' || this.plateau[8][8] == 'N'){
                nbCoinsBlancsPions++;
            }
            return nbCoinsBlancsPions;
        }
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

    public void setPlateau(char[][] plateau){
        for(int ligne = 0; ligne < 8; ligne++){
            for(int colonne = 0; colonne < 8; colonne++){
                this.plateau[ligne][colonne] = plateau[ligne][colonne];
            }
        }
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

    public void setEchec(){
        this.echec = true;
    }

    public boolean getEchec(){
        return this.echec;
    }

    public boolean checkAdversaire(char c, int joueurQuiJoue){
        boolean res = false;
        if(joueurQuiJoue == 0){
            if(c == 'B'){
                res = true;
            }else {
                res = false;
            }
        } else if (joueurQuiJoue == 1) {
            if(c == 'N'){
                res = true;
            }else{
                res = false;
            }
        }
        return res;
    }

    public boolean checkJoueur(char c, int joueurQuiJoue){
        boolean res = false;
        if(joueurQuiJoue == 0){
            if(c == 'N'){
                res = true;
            }else{
                res = false;
            }
        } else if (joueurQuiJoue == 1) {
            if(c == 'B'){
                res = true;
            }else{
                res = false;
            }
        }
        return res;
    }

    public boolean compareTableau(char[][] tableau){
        boolean res = false;
        int fini = 0;
        int nbPareil = 0;
        while(fini != 64){
            for(int ligne = 0; ligne < 8; ligne++){
                for(int colonne = 0; colonne < 8; colonne++){
                    if(this.plateau[ligne][colonne] == tableau[ligne][colonne]){
                        nbPareil++;
                    }
                    fini++;
                }
            }
        }
        if(nbPareil == fini){
            res = true;
        }
        return res;
    }

    public void afficherPlateau(char[][] plateau){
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
    }

    public boolean estCoupValide(int ligne, int colonne, int joueurQuiJoue) {
        // La case doit être vide
        if (this.getCase(ligne, colonne) == 'N' || this.getCase(ligne, colonne) == 'B') {
            return false;
        }

        int[] directionx = {-1, -1, -1, 0, 0, 1, 1, 1};
        int[] directiony = {-1, 0, 1, -1, 1, -1, 0, 1};

        for (int i = 0; i < 8; i++) {
            int x = ligne + directionx[i];
            int y = colonne + directiony[i];
            boolean pionCapture = false;

            if (estDansLePlateau(x, y) && checkAdversaire(this.getCase(x, y), joueurQuiJoue)) {
                x += directionx[i];
                y += directiony[i];

                while (estDansLePlateau(x, y)) {
                    if (checkAdversaire(this.getCase(x, y), joueurQuiJoue)) {
                        x += directionx[i];
                        y += directiony[i];
                    } else if (checkJoueur(this.getCase(x, y), joueurQuiJoue)) {
                        return true;
                    } else {
                        break;
                    }
                }
            }

            // On avance dans cette direction jusqu'à tomber sur un pion du joueur
            x += directionx[i];
            y += directiony[i];
            while (estDansLePlateau(x, y)) {
                char c = this.getCase(x, y);
                if (checkAdversaire(c, joueurQuiJoue)) {
                    x += directionx[i];
                    y += directiony[i];
                } else if (checkJoueur(c, joueurQuiJoue)) {
                    return true; // coup valide dans cette direction
                } else {
                    break; // case vide ou hors-jeu : direction invalide
                }
            }
        }

        return false; // aucune direction ne permet de capturer
    }

    public boolean estRempli(){
        boolean res = true;
        for(int ligne = 0; ligne < 8; ligne++){
            for(int colonne = 0; colonne < 8; colonne++){
                if(this.plateau[ligne][colonne] == '.'){
                    res = false;
                }
            }
        }
        return res;
    }


    public Etats successeur(Etats e, int ligne, int colonne, int joueurQuiJoue){
        //on créer une copie de l'état initial pour créer le future état successeur
        Etats etatSuccesseur = new Etats(e);
        if(etatSuccesseur.estRempli()){
            etatSuccesseur.setEchec();
        }
        //on vérifie si la case est occupé si oui on déclare l'echec
        if(e.getCase(ligne, colonne) == 'N' || e.getCase(ligne, colonne) == 'B'){
            etatSuccesseur.setEchec();
        }else{
            etatSuccesseur.setJoueurQuiJoue(joueurQuiJoue);

            boolean coupValide = false;

            // on crée 2 tableau qui contienne les 8 direction possible autour de la case choisie
            int[] directionx = {-1, -1, -1, 0, 0, 1, 1, 1};
            int[] directiony = {-1, 0, 1, -1, 1, -1, 0, 1};

            // on vérifie chaque direction une à une
            for (int i = 0; i < 8; i++) {
                int x = ligne + directionx[i];
                int y = colonne + directiony[i];
                boolean pionCapture = false;

                // on vérifie s'il y a des pions de l'adversaire
                while (estDansLePlateau(x, y) && checkAdversaire(etatSuccesseur.getPlateau()[x][y], joueurQuiJoue)) {
                    x += directionx[i];
                    y += directiony[i];
                    pionCapture = true;
                }

                // dans le cas où on trouve des pions de l'adversaire et que le fini par un pion du joueur
                if (pionCapture && estDansLePlateau(x, y) && checkJoueur(etatSuccesseur.getPlateau()[x][y], joueurQuiJoue)) {
                    // On revient en arrière pour retourner les pions
                    int xinverse = ligne + directionx[i];
                    int yinverse = colonne + directiony[i];
                    while (xinverse != x || yinverse != y) {
                        if(joueurQuiJoue == 0){
                            etatSuccesseur.setCase(xinverse, yinverse, 'N');
                        }else{
                            etatSuccesseur.setCase(xinverse, yinverse, 'B');
                        }
                        xinverse += directionx[i];
                        yinverse += directiony[i];
                    }
                    coupValide = true;
                }
            }

            if (coupValide) {
                if(joueurQuiJoue == 0){
                    etatSuccesseur.setCase(ligne, colonne, 'N');
                }else{
                    etatSuccesseur.setCase(ligne, colonne, 'B');
                }
            } else {
                etatSuccesseur.setEchec();
            }
        }
        return etatSuccesseur;
    }

    public boolean estDansLePlateau(int ligne, int colonne){
        boolean res = false;
        if(ligne < 8 && ligne >= 0){
            if(colonne < 8 && colonne >= 0){
                res = true;
            }
        }
        return res;
    }

    //idk si elle sert à quelque chose ici du coup, vu que j'ai fait une autre classe
    public ArrayList<Etats> ListeEtatsSuccesseurs(Etats e, int joueurQuiJoue){
        ArrayList<Etats> listeSucc = new ArrayList<>();

        for (int ligne = 0; ligne < 8; ligne++) {
            for (int colonne = 0; colonne < 8; colonne++) {
                if (e.estCoupValide(ligne, colonne, joueurQuiJoue)) {
                    Etats succ = e.successeur(e, ligne, colonne, joueurQuiJoue);
                    if(!succ.getEchec()){
                        listeSucc.add(succ);
                    }
                }
            }
        }

        return listeSucc;
    }

    public Monde getMonde() {
        return monde;
    }

    public void reagirScore(int scoreNoir, int scoreBlanc){
        if(scoreNoir > scoreBlanc){
            this.dialogue.reagirFinDePartie(scoreNoir, 0);
        } else if (scoreBlanc > scoreNoir) {
            this.dialogue.reagirFinDePartie(scoreBlanc, 1);
        }else{
            this.dialogue.reagirFinDePartie(0, 2);
        }
    }

    public int getScoreNoir(){
        return this.monde.getScoreNoir();
    }

    public int getScoreBlanc(){
        return this.monde.getScoreBlanc();
    }

    public void afficherEtat(){
        System.out.print("   ");
        for(int i = 0; i < 8; i++){
            int ligne = i + 1;
            System.out.print(ligne + " ");
        }
        System.out.print("\n");
        for(int ligne = 0; ligne < 8; ligne++){
            int i = ligne + 1;
            System.out.print(i + "  ");
            for(int colonne = 0; colonne < 8; colonne++){
                System.out.print(this.plateau[ligne][colonne] + " ");
            }
            System.out.print("\n");
        }
    }
}
