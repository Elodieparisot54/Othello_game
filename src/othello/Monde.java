package othello;

import java.util.ArrayList;

public class Monde {
    private Etats etat;
    //la classe sert à garder la liste des succ et les deux jouers
    private JoueurBlanc jb;
    private JoueurNoir jn;
    private ArrayList<Etats> ListeSuccesseurs;

    public Monde(Etats etat){
        this.jb = new JoueurBlanc(this);
        this.jn = new JoueurNoir(this);
        this.ListeSuccesseurs = etat.ListeEtatsSuccesseurs(etat, 0);
        this.etat = etat;
    }

    public Etats getEtat() {
        return etat;
    }

    public void jouer(int ligne, int colonne, int joueurQuiJoue){
        // On tente de jouer le coup
        Etats etatSucc = etat.successeur(etat, ligne, colonne, joueurQuiJoue);

        // On vérifie si le coupest valide
        if (!etatSucc.getEchec()) {
            // On change le plateau
            etat.setPlateau(etatSucc.getPlateau());

            // On change le joueur qui joue
            int prochainJoueur = (joueurQuiJoue == 0) ? 1 : 0;
            etat.setJoueurQuiJoue(prochainJoueur);

            // Mise à jour de la liste des successeurs
            this.ListeSuccesseurs = etat.ListeEtatsSuccesseurs(etat, prochainJoueur);

            // Affichage pour debug
            System.out.println("Coup joué en (" + (ligne + 1) + "," + (colonne + 1) + ")");
            etat.afficherPlateau(etat.getPlateau());

            // Réaction après coup
            etat.reagir();
        } else {
            System.out.println("Coup invalide en (" + (ligne + 1) + "," + (colonne + 1) + ")");
            etat.reagir();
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
}
