package othello;

public class JoueurBlanc extends Joueur {
    public JoueurBlanc(){
        super();
    }

    @Override
    public void jouer(int ligne, int colonne) {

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
