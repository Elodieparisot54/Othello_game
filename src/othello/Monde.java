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
        if(joueurQuiJoue == 0){
            this.jn.jouer(ligne, colonne);
        } else if (joueurQuiJoue == 1) {
            this.jb.jouer(ligne, colonne);
        }
    }

    public void modifPlateau(int i){
        this.etat.setPlateau(this.getListeSuccesseurs().get(i).getPlateau());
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
