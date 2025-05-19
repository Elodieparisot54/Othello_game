package othello;

public class JoueurBlanc extends Joueur {
    private Monde monde;
    public JoueurBlanc(Monde monde){
        super(monde);
    }

    @Override
    public void jouer(int ligne, int colonne) {
        if()
        //c'est le joueur blanc qui joue
        //on vérifie la verticale en premier puis l'horizontale
        if(this.monde.getEtat().getCase(ligne - 1, colonne) == 'B' && this.monde.getEtat().getCase(ligne - 2, colonne) == 'N'){
            this.monde.getEtat().setCase(ligne, colonne, 'B');
            this.monde.getEtat().setCase(ligne - 1, colonne, 'B');
        }else if (this.monde.getEtat().getCase(ligne + 1, colonne) == 'B' && this.monde.getEtat().getCase(ligne + 2, colonne) == 'N') {
            this.monde.getEtat().setCase(ligne, colonne, 'B');
            this.monde.getEtat().setCase(ligne + 1, colonne, 'B');
        } else if (this.monde.getEtat().getCase(ligne, colonne - 1) == 'B' && this.monde.getEtat().getCase(ligne, colonne - 2) == 'N') {
            this.monde.getEtat().setCase(ligne, colonne, 'B');
            this.monde.getEtat().setCase(ligne, colonne - 1, 'B');
        } else if (this.monde.getEtat().getCase(ligne, colonne + 1) == 'B' && this.monde.getEtat().getCase(ligne, colonne + 2) == 'N') {
            this.monde.getEtat().setCase(ligne, colonne, 'B');
            this.monde.getEtat().setCase(ligne, colonne + 1, 'B');
        }else if(this.monde.getEtat().getCase(ligne - 1, colonne - 1) == 'B' && this.monde.getEtat().getCase(ligne - 2, colonne - 2) == 'N') {
            //vérification diagonale haut gauche
            this.monde.getEtat().setCase(ligne, colonne, 'N');
            this.monde.getEtat().setCase(ligne - 1, colonne - 1, 'N');
        }else if (this.monde.getEtat().getCase(ligne + 1, colonne + 1) == 'B' && this.monde.getEtat().getCase(ligne + 2, colonne + 2) == 'N') {
            //vérification diagonale bas droite
            this.monde.getEtat().setCase(ligne, colonne, 'N');
            this.monde.getEtat().setCase(ligne + 1, colonne + 1, 'N');
        }else if(this.monde.getEtat().getCase(ligne - 1, colonne + 1) == 'B' && this.monde.getEtat().getCase(ligne - 2, colonne + 2) == 'N'){
            //vérification diagonale haut droite
            this.monde.getEtat().setCase(ligne, colonne, 'N');
            this.monde.getEtat().setCase(ligne - 1, colonne + 1, 'N');
        }else if(this.monde.getEtat().getCase(ligne + 1, colonne - 1) == 'B' && this.monde.getEtat().getCase(ligne + 2, colonne - 2) == 'N') {
            //vérification diagonale bas gauche
            this.monde.getEtat().setCase(ligne, colonne, 'N');
            this.monde.getEtat().setCase(ligne + 1, colonne - 1, 'N');
        }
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
