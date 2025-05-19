package othello;

import java.util.ArrayList;

public class Monde {
    //la classe sert à garder la liste des succ et les deux jouers
    private JoueurBlanc jb;
    private JoueurNoir jn;
    private ArrayList<Etats> ListeSuccesseurs;

    public Monde(){
        this.jb = new JoueurBlanc(this);
        this.jn = new JoueurNoir(this);
        this.ListeSuccesseurs = new ArrayList<>();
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
