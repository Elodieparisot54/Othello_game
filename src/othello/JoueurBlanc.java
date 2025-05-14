package othello;

public class JoueurBlanc extends Joueur {
    private Monde monde;
    public JoueurBlanc(Monde monde){
        super(monde);
    }

    @Override
    public void jouer(int ligne, int colonne) {
        this.monde.getListeSuccesseurs().get(this.monde.getListeSuccesseurs().size()).jouer(ligne, colonne);
    }

    @Override
    public boolean estJoueurBlanc() {
        return true;
    }

    @Override
    public boolean estJoueurNoir() {
        return false;
    }
}
