package othello;

import java.util.ArrayList;

public class Monde {
    private Etats etat;
    //la classe sert à garder la liste des succ et les deux jouers
    private JoueurBlanc jb;
    private JoueurNoir jn;
    private IA[] tabJoueursMachine;
    private ArrayList<Etats> ListeSuccesseurs;
    private int profondeur;
    private double[] option1;
    private double[] option2;

    /**
     * Constructeur du monde
     * @param etat L'état initial
     * @param nbIA Le nombre d'ordi
     * @param profondeur La profondeur de parcours
     */
    public Monde(Etats etat, int nbIA, int profondeur, double[] option1, double[] option2){
        this.jb = new JoueurBlanc(this);
        this.jn = new JoueurNoir(this);
        this.tabJoueursMachine = new IA[2];
        this.profondeur = profondeur;
        if(nbIA == 1){
            this.tabJoueursMachine[0] = new IA(1);
        }else if (nbIA == 2){
            this.tabJoueursMachine[0] = new IA(0);
            this.tabJoueursMachine[1] = new IA(1);
        }
        this.ListeSuccesseurs = etat.ListeEtatsSuccesseurs(etat, 0);
        this.etat = etat;
        this.option1 = option1;
        this.option2 = option2;
    }

    /**
     * Renvoie l'état courant
     * @return L'état courant
     */
    public Etats getEtat() {
        return etat;
    }

    /**
     * Fait jouer l'ordi
     * @param ia Le numéro de l'ordi
     */
    public void jouerIA(int ia){
        if(!this.getListeSuccesseurs().isEmpty()){
            for(int i = 0; i < this.ListeSuccesseurs.size(); i++){
                if(ia == 1){
                    if(this.ListeSuccesseurs.get(i).compareTableau(this.tabJoueursMachine[ia].minimaxX0(this.etat, profondeur, this.option2).getPlateau())){
                        this.etat.setPlateau(this.ListeSuccesseurs.get(i).getPlateau());
                        if(this.etat.getJoueurQuiJoue() == 0){
                            this.etat.setJoueurQuiJoue(1);
                        }else{
                            this.etat.setJoueurQuiJoue(0);
                        }
                        this.ListeSuccesseurs = this.etat.ListeEtatsSuccesseurs(this.etat, this.etat.getJoueurQuiJoue());

                        // Réaction après coup
                        this.etat.reagir();
                    }
                } else if (ia == 0) {
                    if(this.ListeSuccesseurs.get(i).compareTableau(this.tabJoueursMachine[ia].minimaxX0(this.etat, profondeur, this.option1).getPlateau())){
                        this.etat.setPlateau(this.ListeSuccesseurs.get(i).getPlateau());
                        if(this.etat.getJoueurQuiJoue() == 0){
                            this.etat.setJoueurQuiJoue(1);
                        }else{
                            this.etat.setJoueurQuiJoue(0);
                        }
                        this.ListeSuccesseurs = this.etat.ListeEtatsSuccesseurs(this.etat, this.etat.getJoueurQuiJoue());

                        // Réaction après coup
                        this.etat.reagir();
                    }
                }
            }
        }else{
            this.etat.setEchec();
            this.etat.reagirFinDePartie();
        }
    }

    /**
     * Fait jouer le joueur
     * @param ligne La colonne à jouer
     * @param colonne La ligne à jouer
     * @param joueurQuiJoue Le joueur jouant
     */
    public void jouer(int ligne, int colonne, int joueurQuiJoue){
        if(!this.getListeSuccesseurs().isEmpty()){
            // On tente de jouer le coup
            Etats etatSucc = this.etat.successeur(etat, ligne, colonne, joueurQuiJoue);

            // On vérifie si le coupest valide
            if (!etatSucc.getEchec()) {
                // On change le plateau
                this.etat.setPlateau(etatSucc.getPlateau());

                // On change le joueur qui joue
                if(joueurQuiJoue == 0){
                    this.etat.setJoueurQuiJoue(1);
                }else{
                    this.etat.setJoueurQuiJoue(0);
                }

                // Mise à jour de la liste des successeurs
                this.ListeSuccesseurs = this.etat.ListeEtatsSuccesseurs(this.etat, this.etat.getJoueurQuiJoue());

                // Affichage pour debug
                System.out.println("Coup joué en (" + (ligne + 1) + "," + (colonne + 1) + ")");

                // Réaction après coup
                this.etat.reagir();
            } else {
                System.out.println("Coup invalide en (" + (ligne + 1) + "," + (colonne + 1) + ")");
                this.etat.reagir();
            }
        }else{
            this.etat.setEchec();
            this.etat.reagirFinDePartie();
        }
    }

    /**
     * Permet de modifiezr le plateau
     * @param i L'index du successeur
     */
    public void modifPlateau(int i){
        char[][] copiePlateau = new char[8][8];
        for(int ligne = 0; ligne < 8; ligne++){
            for(int colonne = 0; colonne < 8; colonne++){
                copiePlateau[ligne][colonne] = this.getListeSuccesseurs().get(i).getPlateau()[ligne][colonne];
            }
        }
        this.etat.setPlateau(copiePlateau);
    }

    /**
     * Appelle reagir sur l'état courant
     */
    public void reagir(){
        this.etat.reagir();
    }

    /**
     * Renvoie le joueur noir
     * @return Le joueur noir
     */
    public JoueurNoir getJn() {
        return jn;
    }

    /**
     * Renvoie le joueur blanc
     * @return Le joueur blanc
     */
    public JoueurBlanc getJb() {
        return jb;
    }

    /**
     * Renvoie la liste des successeurs
     * @return La liste des successeurs
     */
    public ArrayList<Etats> getListeSuccesseurs() {
        return ListeSuccesseurs;
    }

    /**
     * Ajoute un successeur à la liste des successeurs
     * @param e L'état à ajouter à la liste
     */
    public void ajouterSuccesseur(Etats e){
        this.getListeSuccesseurs().add(e);
    }

    /**
     * Renvoie le score des noirs
     * @return Le score du joueur noir
     */
    public int getScoreNoir(){
        return this.jn.score();
    }

    /**
     * Renvoie le score des blancs
     * @return Le score du joueur blanc
     */
    public int getScoreBlanc(){
        return this.jb.score();
    }
}
