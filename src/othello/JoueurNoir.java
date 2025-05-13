package othello;

public class JoueurNoir extends Joueur{
    public JoueurNoir(){
        super();
    }

    @Override
    public void jouer(int ligne, int colonne) {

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
