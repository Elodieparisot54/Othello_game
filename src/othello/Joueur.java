package othello;

public abstract class Joueur {
    protected Monde monde;

    public Joueur(Monde monde){
        this.monde = monde;
    }

    public abstract int score();

    public abstract boolean estJoueurBlanc();

    public abstract boolean estJoueurNoir();
}
