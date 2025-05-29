package othello;

public abstract class Joueur {
    protected Monde monde;

    /**
     * Constructeur du joueur
     * @param monde Monde associé au joueur
     */
    public Joueur(Monde monde){
        this.monde = monde;
    }

    /**
     * Permet de calculer le score du joueur
     * @return Score du joueur
     */
    public abstract int score();

    /**
     * Renvoie si le joueur est le joueur blanc
     * @return Vrai si blanc
     */
    public abstract boolean estJoueurBlanc();

    /**
     * Renvoie si le joueur est le joueur noir
     * @return Vrai si noir
     */
    public abstract boolean estJoueurNoir();
}
