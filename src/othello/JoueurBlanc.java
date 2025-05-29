package othello;

public class JoueurBlanc extends Joueur {

    /**
     * Constructeur du joueur blanc
     * @param monde Monde associé au joueur blanc
     */
    public JoueurBlanc(Monde monde){
        super(monde);
    }

    public int score() {
        int res = 0;
        for(int ligne = 0; ligne < 8; ligne++){
            for(int colonne = 0; colonne < 8; colonne++){
                if(this.monde.getEtat().getPlateau()[ligne][colonne] == 'B'){
                    res++;
                }
            }
        }
        return res;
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
