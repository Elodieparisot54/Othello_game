package othello;

public abstract class Joueur {
    protected Monde monde;

    public Joueur(Monde monde){
        this.monde = monde;
    }

    public abstract void jouer(int ligne, int colonne);

    public abstract boolean estJoueurBlanc();

    public abstract boolean estJoueurNoir();
}
