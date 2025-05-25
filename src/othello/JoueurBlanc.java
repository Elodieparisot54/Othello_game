package othello;

public class JoueurBlanc extends Joueur {
    public JoueurBlanc(Monde monde){
        super(monde);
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
