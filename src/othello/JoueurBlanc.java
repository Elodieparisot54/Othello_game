package othello;

public class JoueurBlanc extends Joueur {
    public JoueurBlanc(Monde monde){
        super(monde);
    }

    @Override
    public void jouer(int ligne, int colonne) {
        //c'est le joueur blanc qui joue
        for(int i = 0; i < this.monde.getListeSuccesseurs().size(); i++){
            if(this.monde.getListeSuccesseurs().get(i).compareTableau(this.monde.getEtat().getPlateau())){
                this.monde.getEtat().setPlateau(this.monde.getListeSuccesseurs().get(i).getPlateau());
                this.monde.getEtat().setJoueurQuiJoue(0);
            }
        }
        this.monde.getEtat().reagir();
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
