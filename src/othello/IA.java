package othello;

import java.util.ArrayList;

public class IA {
    int joueur;

    /**
     * Constructeur d'un ordi
     * @param joueur Son "nombre" en tant que joueur
     */
    public IA(int joueur){
        this.joueur = joueur;
    }

    /**
     * Permet à l'ordi de jouer en suivant l'algorithme minimax
     * @param e L'état courant
     * @param profondeur La profondeur de parcour
     * @return Le nouvel état
     */
    public Etats minimax(Etats e, int profondeur){
        Etats etatSortie = null;
        ArrayList<Etats> listeSucc = new ArrayList<>();
        listeSucc = e.ListeEtatsSuccesseurs(e, e.getJoueurQuiJoue());
        float scoreMax = -1000;
        for(int i = 0; i < listeSucc.size(); i++){
            float score = this.evaluation(profondeur, listeSucc.get(i));
            if(score >= scoreMax){
                etatSortie = new Etats(listeSucc.get(i));
                scoreMax = score;
            }
        }
        return etatSortie;
    }

    /**
     * Permet à l'ordi de joueur en suivant l'algorithme minimax alpha béta
     * @param e L'état courant
     * @param profondeur La profondeur de parcour
     * @return Le nouvel état
     */
    public Etats minimaxAlphaBeta(Etats e, int profondeur){
        Etats etatSortie = null;
        ArrayList<Etats> listeSucc = new ArrayList<>();
        listeSucc = e.ListeEtatsSuccesseurs(e, e.getJoueurQuiJoue());
        float scoreMax = -1000;
        for(int i = 0; i < listeSucc.size(); i++){
            float score = this.evaluationAlphaBeta(profondeur, listeSucc.get(i), -1000, 1000);
            if(score >= scoreMax){
                etatSortie = new Etats(listeSucc.get(i));
                scoreMax = score;
            }
        }
        return etatSortie;
    }

    public Etats minimaxX0(Etats e, int profondeur, double[] option){
        Etats etatSortie = null;
        ArrayList<Etats> listeSucc = new ArrayList<>();
        listeSucc = e.ListeEtatsSuccesseurs(e, e.getJoueurQuiJoue());
        float scoreMax = -1000;
        for(int i = 0; i < listeSucc.size(); i++){
            float score = this.evaluationX0(profondeur, listeSucc.get(i), option);
            if(score >= scoreMax){
                etatSortie = new Etats(listeSucc.get(i));
                scoreMax = score;
            }
        }
        return etatSortie;
    }

    /**
     * Permet à l'ordi de faire l'évaluation
     * @param profondeur La profondeur de parcours
     * @param e L'état à évaluer
     * @return L'évaluation
     */
    public float evaluation(int profondeur, Etats e){
        if(e.getEchec()){
            if(this.joueur == 0){
                if(e.getScoreNoir() > e.getScoreBlanc()){
                    return 1000;
                } else if (e.getScoreNoir() < e.getScoreBlanc()) {
                    return -1000;
                }else{
                    return 0;
                }
            }else{
                if(e.getScoreNoir() > e.getScoreBlanc()){
                    return -1000;
                } else if (e.getScoreNoir() < e.getScoreBlanc()) {
                    return 1000;
                }else{
                    return 0;
                }
            }
        }
        if(profondeur == 0){
            return eval0(e);
        }
        ArrayList<Etats> successeurs = e.ListeEtatsSuccesseurs(e, e.getJoueurQuiJoue());
        if(e.getJoueurQuiJoue() == this.joueur){
            float scoreMax = -1000;
            for(int i = 0; i < successeurs.size(); i++){
                scoreMax = Math.max(scoreMax, evaluation(profondeur - 1, successeurs.get(i)));
            }
            return scoreMax;
        }else{
            float scoreMin = 1000;
            for(int i = 0; i < successeurs.size(); i++){
                scoreMin = Math.min(scoreMin, evaluation(profondeur - 1, successeurs.get(i)));
            }
            return scoreMin;
        }
    }

    /**
     * Permet à l'ordi de faire l'évaluation alpha béta
     * @param profondeur La profondeur de parcours
     * @param e L'état à évaluer
     * @param alpha Alpha
     * @param beta Béta
     * @return L'évaluation
     */
    public float evaluationAlphaBeta(int profondeur, Etats e, float alpha, float beta){
        if(e.getEchec()){
            if(this.joueur == 0){
                if(e.getScoreNoir() > e.getScoreBlanc()){
                    return 1000;
                } else if (e.getScoreNoir() < e.getScoreBlanc()) {
                    return -1000;
                }else{
                    return 0;
                }
            }else{
                if(e.getScoreNoir() > e.getScoreBlanc()){
                    return -1000;
                } else if (e.getScoreNoir() < e.getScoreBlanc()) {
                    return 1000;
                }else{
                    return 0;
                }
            }
        }
        if(profondeur == 0){
            return eval0(e);
        }
        ArrayList<Etats> successeurs = e.ListeEtatsSuccesseurs(e, e.getJoueurQuiJoue());
        if(e.getJoueurQuiJoue() == this.joueur){
            float scoreMax = -1000;
            for(int i = 0; i < successeurs.size(); i++){
                scoreMax = Math.max(scoreMax, evaluationAlphaBeta(profondeur - 1, successeurs.get(i), alpha, beta));
                if(scoreMax >= beta){
                    return scoreMax;
                }
                alpha = Math.max(alpha, scoreMax);
            }
            return scoreMax;
        }else{
            float scoreMin = 1000;
            for(int i = 0; i < successeurs.size(); i++){
                scoreMin = Math.min(scoreMin, evaluationAlphaBeta(profondeur - 1, successeurs.get(i), alpha, beta));
                if(scoreMin <= beta){
                    return scoreMin;
                }
                beta = Math.min(beta, scoreMin);
            }
            return scoreMin;
        }
    }

    public float evaluationX0(int profondeur, Etats e, double[] x){
        if(e.getEchec()){
            if(this.joueur == 0){
                if(e.getScoreNoir() > e.getScoreBlanc()){
                    return 1000;
                } else if (e.getScoreNoir() < e.getScoreBlanc()) {
                    return -1000;
                }else{
                    return 0;
                }
            }else{
                if(e.getScoreNoir() > e.getScoreBlanc()){
                    return -1000;
                } else if (e.getScoreNoir() < e.getScoreBlanc()) {
                    return 1000;
                }else{
                    return 0;
                }
            }
        }
        if(profondeur == 0){
            return evalx0(e, this.joueur, x);
        }
        ArrayList<Etats> successeurs = e.ListeEtatsSuccesseurs(e, e.getJoueurQuiJoue());
        if(e.getJoueurQuiJoue() == this.joueur){
            float scoreMax = -1000;
            for(int i = 0; i < successeurs.size(); i++){
                scoreMax = Math.max(scoreMax, evaluation(profondeur - 1, successeurs.get(i)));
            }
            return scoreMax;
        }else{
            float scoreMin = 1000;
            for(int i = 0; i < successeurs.size(); i++){
                scoreMin = Math.min(scoreMin, evaluation(profondeur - 1, successeurs.get(i)));
            }
            return scoreMin;
        }
    }

    /**
     * Permet à l'ordi de faire l'eval0
     * @param e L'état à évaluer
     * @return L'évaluation
     */
    public float eval0(Etats e){
        float res;
        if(e.getJoueurQuiJoue() == 0){
            res = e.getScoreNoir() - e.getScoreBlanc();
        }else{
            res = e.getScoreBlanc() - e.getScoreNoir();
        }
        return res;
    }

    public float evalx0(Etats e, int joueur, double[] x){
        /*on calcul selon les différents critère le score possible*/
        int nbPionsJoueur = 0;
        int nbPionsAdverssaire = 0;
        if(joueur == 0){
            nbPionsJoueur = e.getScoreNoir();
            nbPionsAdverssaire = e.getScoreBlanc();
        }else{
            nbPionsJoueur = e.getScoreBlanc();
            nbPionsAdverssaire = e.getScoreNoir();
        }
        float diffPions = nbPionsJoueur - nbPionsAdverssaire;

        int nbPionsCoinsJoueur = e.getCoins(joueur);
        int nbPionsCoinsAdverssaire = 0;
        if(joueur == 0){
            nbPionsCoinsAdverssaire = e.getCoins(1);
        }else{
            nbPionsCoinsAdverssaire = e.getCoins(0);
        }
        float diffCoins = nbPionsCoinsJoueur - nbPionsCoinsAdverssaire;

        int nbPionsBordsJoueur = e.getBords(joueur);
        int nbPionsBordsAdverssaire = 0;
        if(joueur == 0){
            nbPionsBordsAdverssaire = e.getBords(1);
        }else{
            nbPionsBordsAdverssaire = e.getBords(0);
        }
        float diffBords = nbPionsBordsJoueur - nbPionsBordsAdverssaire;
        /*le tableau x correspond à l'importance des différents critères ( si l'on privillégie les coins, les bords ou le nombre de pions actuel au score)*/
        float res = (float) (x[0] * diffPions + x[1] * diffCoins + x[2] * diffBords);

        return res;
    }
}
