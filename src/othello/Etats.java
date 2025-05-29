package othello;

import java.util.ArrayList;

public class Etats {
    private char[][] plateau;
    private boolean echec;
    private int joueurQuiJoue; //le numéro 0 correspond au joueur noir et le numéro 1 correspond au joueur blanc
    private DialogueTerminal dialogue;
    private Monde monde;
    private int nbOrdi;

    /**
     * Constructeur d'un état. Le constructeur vide sert uniquement pour l'état initial
     */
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
        this.monde = new Monde(this, nbOrdi, profondeur);
        this.dialogue.reagir();
    }

    /**
     * Constructeur de copie d'un état
     * @param e État à copier
     */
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

    /**
     * Renvoie le nombre d'ordi
     * @return Le nombre d'ordi (toujours 0 || 1 || 2)
     */
    public int getNbOrdi(){
        return this.nbOrdi;
    }

    /**
     * Appelle reagir() de DialogueTerminal et mettant à jour son état courant
     */
    public void reagir(){
        this.dialogue.setEtat(this);
        this.dialogue.reagir();
    }

    /**
     * Appelle reagirFinDePartie() de DialogueTerminal
     */
    public void reagirFinDePartie(){
        if(this.monde.getScoreNoir() > this.monde.getScoreBlanc()){
            this.dialogue.reagirFinDePartie(this.monde.getScoreNoir(), 0);
        } else if (this.monde.getScoreNoir() < this.monde.getScoreBlanc()) {
            this.dialogue.reagirFinDePartie(this.monde.getScoreBlanc(), 1);
        }else{
            this.dialogue.reagirFinDePartie(0, 9);
        }
    }

    /**
     * Appelle jouer() sur Monde avec le joueur courant
     * @param ligne La ligne
     * @param colonne La colonne
     */
    public void jouer(int ligne, int colonne){
        if(this.getJoueurQuiJoue() == 0){
            this.monde.jouer(ligne, colonne, 0);
        }else if(this.getJoueurQuiJoue() == 1){
            this.monde.jouer(ligne, colonne, 1);
        }
    }

    /**
     * Appelle jouerIA() dépendant du nombre d'ordi
     */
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

    /**
     * Renvoie le joueur courant
     * @return Le joueur courant
     */
    public Joueur getJoueur(){
        if(this.joueurQuiJoue == 0){
            return this.monde.getJn();
        } else if (this.joueurQuiJoue == 1) {
            return this.monde.getJb();
        }else{
            return null;
        }
    }

    /**
     * Renvoie le plateau
     * @return Le plateau
     */
    public char[][] getPlateau() {
        return this.plateau;
    }

    /**
     * Modifie le plateau de jeu
     * @param plateau Le nouveau plateau
     */
    public void setPlateau(char[][] plateau){
        for(int ligne = 0; ligne < 8; ligne++){
            for(int colonne = 0; colonne < 8; colonne++){
                this.plateau[ligne][colonne] = plateau[ligne][colonne];
            }
        }
    }

    /**
     * Renvoie le joueur jouant
     * @return Le joueur jouant
     */
    public int getJoueurQuiJoue(){
        return this.joueurQuiJoue;
    }

    /**
     * Modifie le joueur jouant
     * @param joueurQuiJoue Le joueur jouant
     */
    public void setJoueurQuiJoue(int joueurQuiJoue){
        this.joueurQuiJoue = joueurQuiJoue;
    }

    /**
     * Renvoie une case du plateau
     * @param ligne La ligne du plateau
     * @param colonne La colonne du plateau
     * @return La case demandée
     */
    public char getCase(int ligne, int colonne){
        if(ligne >= 0 && ligne < 8 ){
            if(colonne >= 0 && colonne < 8){
                return this.plateau[ligne][colonne];
            }
        }
        return ' ';
    }

    /**
     * Modifie une case du plateau
     * @param ligne La ligne du plateau
     * @param colonne La colonne du plateau
     * @param c La nouvelle valeur de la case
     */
    public void setCase(int ligne, int colonne, char c){
        this.plateau[ligne][colonne] = c;
    }

    /**
     * Modifie l'état d'echec
     */
    public void setEchec(){
        this.echec = true;
    }

    /**
     * Renvoie l'état d'échec
     * @return L'état d'échec
     */
    public boolean getEchec(){
        return this.echec;
    }

    /**
     * Vérifie l'adversaire
     * @param c La valeur
     * @param joueurQuiJoue Le joueur jouant
     * @return V/F
     */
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

    /**
     * Vérifie le joueur
     * @param c La valeur
     * @param joueurQuiJoue Le joueur jouant
     * @return V/F
     */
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

    /**
     * Compare un plateau avec un tableau
     * @param tableau La tableau à comparer
     * @return V/F
     */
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

    /**
     * Affiche le plateau
     * @param plateau Le plateau
     */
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

    /**
     * Vérifie si le coup est valide
     * @param ligne La ligne jouée du coup
     * @param colonne La colonne jouée du coup
     * @param joueurQuiJoue Le joueur jouant
     * @return V/F
     */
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

    /**
     * Vérifie si le plateau est rempli
     * @return V/F
     */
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

    /**
     * Crée l'état successeur après un coup joué
     * @param e L'état précédent
     * @param ligne Ligne jouée
     * @param colonne Colonne jouée
     * @param joueurQuiJoue Joueur jouant
     * @return L'état successeur
     */
    public Etats successeur(Etats e, int ligne, int colonne, int joueurQuiJoue){
        //on créer une copie de l'état initial pour créer le futur état successeur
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

    /**
     * Renvoie si un pion est dans le plateau
     * @param ligne La ligne
     * @param colonne La colonne
     * @return V/F
     */
    public boolean estDansLePlateau(int ligne, int colonne){
        boolean res = false;
        if(ligne < 8 && ligne >= 0){
            if(colonne < 8 && colonne >= 0){
                res = true;
            }
        }
        return res;
    }

    /**
     * Renvoie la liste des successeurs
     * @param e L'état courant
     * @param joueurQuiJoue Le joueur jouant
     * @return La liste des successeurs
     */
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

    /**
     * Renvoie le monde liée à l'état
     * @return Le monde lié à l'état
     */
    public Monde getMonde() {
        return monde;
    }

    /**
     * Permet de mettre à jour le score
     * @param scoreNoir Le score courant du joueur noir
     * @param scoreBlanc Le score courant du joueur blanc
     */
    public void reagirScore(int scoreNoir, int scoreBlanc){
        if(scoreNoir > scoreBlanc){
            this.dialogue.reagirFinDePartie(scoreNoir, 0);
        } else if (scoreBlanc > scoreNoir) {
            this.dialogue.reagirFinDePartie(scoreBlanc, 1);
        }else{
            this.dialogue.reagirFinDePartie(0, 2);
        }
    }

    /**
     * Renvoie le score du joueur noir
     * @return Le score du joueur noir
     */ 
    public int getScoreNoir(){
        return this.monde.getScoreNoir();
    }

    /**
     * Renvoie le score du joueur blanc
     * @return Le score du joueur blanc
     */
    public int getScoreBlanc(){
        return this.monde.getScoreBlanc();
    }

    /**
     * Permet d'afficher l'état
     */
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
