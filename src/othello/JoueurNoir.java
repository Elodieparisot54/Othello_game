package othello;

public class JoueurNoir extends Joueur{
    public JoueurNoir(Monde monde){
        super(monde);
    }

    @Override
    public int score() {
        int res = 0;
        for(int ligne = 0; ligne < 8; ligne++){
            for(int colonne = 0; colonne < 8; colonne++){
                if(this.monde.getEtat().getPlateau()[ligne][colonne] == 'N'){
                    res++;
                }
            }
        }
        return res;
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
