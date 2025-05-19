package othello;

public class JoueurNoir extends Joueur{
    private Monde monde;
    public JoueurNoir(Monde monde){
        super(monde);
    }

    @Override
    public void jouer(int ligne, int colonne) {
        this.monde.getListeSuccesseurs().get(this.monde.getListeSuccesseurs().size());
        //c'est le joueur noir qui joue
        //on vérifie la verticale ensuite l'horizontale
        /*if(this.getCase(ligne - 1, colonne) == 'B' && this.getCase(ligne - 2, colonne) == 'N'){
            this.setCase(ligne, colonne, 'N');
            this.setCase(ligne - 1, colonne, 'N');
        }else if (this.getCase(ligne + 1, colonne) == 'B' && this.getCase(ligne + 2, colonne) == 'N') {
            this.setCase(ligne, colonne, 'N');
            this.setCase(ligne + 1, colonne, 'N');
        } else if (this.getCase(ligne, colonne - 1) == 'B' && this.getCase(ligne, colonne - 2) == 'N') {
            this.setCase(ligne, colonne, 'N');
            this.setCase(ligne, colonne - 1, 'N');
        } else if (this.getCase(ligne, colonne + 1) == 'B' && this.getCase(ligne, colonne + 2) == 'N') {
            this.setCase(ligne, colonne, 'N');
            this.setCase(ligne, colonne + 1, 'N');
        }else if(this.getCase(ligne - 1, colonne - 1) == 'B' && this.getCase(ligne - 2, colonne - 2) == 'N') {
            //vérification diagonale haut gauche
            this.setCase(ligne, colonne, 'N');
            this.setCase(ligne - 1, colonne - 1, 'N');
        }else if (this.getCase(ligne + 1, colonne + 1) == 'B' && this.getCase(ligne + 2, colonne + 2) == 'N') {
            //vérification diagonale bas droite
            this.setCase(ligne, colonne, 'N');
            this.setCase(ligne + 1, colonne + 1, 'N');
        }else if(this.getCase(ligne - 1, colonne + 1) == 'B' && this.getCase(ligne - 2, colonne + 2) == 'N'){
            //vérification diagonale haut droite
            this.setCase(ligne, colonne, 'N');
            this.setCase(ligne - 1, colonne + 1, 'N');
        }else if(this.getCase(ligne + 1, colonne - 1) == 'B' && this.getCase(ligne + 2, colonne - 2) == 'N') {
            //vérification diagonale bas gauche
            this.setCase(ligne, colonne, 'N');
            this.setCase(ligne + 1, colonne - 1, 'N');
        }*/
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
