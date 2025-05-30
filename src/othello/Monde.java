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

    public Monde(Etats etat, int nbIA, int profondeur){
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
    }

    public Etats getEtat() {
        return etat;
    }

    public void jouerIA(int ia){
        if(!this.getListeSuccesseurs().isEmpty()){
            for(int i = 0; i < this.ListeSuccesseurs.size(); i++){
                if(ia == 1){
                    if(this.ListeSuccesseurs.get(i).compareTableau(this.tabJoueursMachine[ia].minimax(this.etat, profondeur).getPlateau())){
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
                    if(this.ListeSuccesseurs.get(i).compareTableau(this.tabJoueursMachine[ia].minimaxAlphaBeta(this.etat, profondeur).getPlateau())){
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

    public void modifPlateau(int i){
        char[][] copiePlateau = new char[8][8];
        for(int ligne = 0; ligne < 8; ligne++){
            for(int colonne = 0; colonne < 8; colonne++){
                copiePlateau[ligne][colonne] = this.getListeSuccesseurs().get(i).getPlateau()[ligne][colonne];
            }
        }
        this.etat.setPlateau(copiePlateau);
    }

    public void reagir(){
        this.etat.reagir();
    }

    public JoueurNoir getJn() {
        return jn;
    }

    public JoueurBlanc getJb() {
        return jb;
    }

    public ArrayList<Etats> getListeSuccesseurs() {
        return ListeSuccesseurs;
    }

    public void ajouterSuccesseur(Etats e){
        this.getListeSuccesseurs().add(e);
    }

    public int getScoreNoir(){
        return this.jn.score();
    }

    public int getScoreBlanc(){
        return this.jb.score();
    }
}
