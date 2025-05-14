package othello;

public class JoueurNoir extends Joueur{
    private Monde monde;
    public JoueurNoir(Monde monde){
        super(monde);
    }

    @Override
    public void jouer(int ligne, int colonne) {
        this.monde.getListeSuccesseurs().get(this.monde.getListeSuccesseurs().size()).jouer(ligne, colonne);
    }

    @Override
    public boolean estJoueurBlanc() {
        return false;
    }

    @Override
    public boolean estJoueurNoir() {
        return true;
    }
}
