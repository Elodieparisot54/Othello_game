package othello;

public abstract class Joueur {
    public Joueur(){

    }

    public abstract void jouer(int ligne, int colonne);

    public abstract boolean estJoueurBlanc();

    public abstract boolean estJoueurNoir();
}
