package othello;

public class JoueurNoir extends Joueur{
    public JoueurNoir(Monde monde){
        super(monde);
    }

    @Override
    public void jouer(int ligne, int colonne) {
        //c'est le joueur noir qui joue
        for(int i = 0; i < this.monde.getListeSuccesseurs().size(); i++){
            if(this.monde.getListeSuccesseurs().get(i).compareTableau(this.monde.getEtat().getPlateau())){
                this.monde.getEtat().setPlateau(this.monde.getListeSuccesseurs().get(i).getPlateau());
                this.monde.getEtat().setJoueurQuiJoue(1);
            }
        }
        this.monde.getEtat().reagir();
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
