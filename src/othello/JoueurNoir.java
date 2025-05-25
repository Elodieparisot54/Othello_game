package othello;

public class JoueurNoir extends Joueur{
    public JoueurNoir(Monde monde){
        super(monde);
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
