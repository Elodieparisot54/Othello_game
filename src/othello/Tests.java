package othello;

import othello.*;

import java.util.ArrayList;

public class Tests{
    public static void main(String[] argv){
        System.out.println("Test 1: ");
        test1();
        System.out.print("\n");
        System.out.println("Test 2: ");
        test2();
        System.out.print("\n");
        System.out.println("Test 3: ");
        testCheckAdverssaire();
        System.out.print("\n");
        System.out.println("Test 4: ");
        testCheckJoueur();
        System.out.print("\n");
        System.out.println("Test 5: ");
        testDansPlateau();
        System.out.print("\n");
        System.out.println("Test 6: ");
        testCoupValide();
        System.out.print("\n");
        System.out.println("Test 7: ");
        testTempsProf1();
        System.out.print("\n");
        System.out.println("Test 8: ");
        testTempsProf2();
        System.out.print("\n");
        System.out.println("Test 9: ");
        testTempsProf3();
        System.out.print("\n");
        System.out.println("Test 10: ");
        testTempsProf4();
        System.out.print("\n");
    }

    public static void test1(){
        Etats etats = new Etats();
        ArrayList<Etats> liste = etats.ListeEtatsSuccesseurs(etats, 0);
        for(int i = 0; i < liste.size(); i++){
            liste.get(i).afficherEtat();
        }
    }

    public static void test2(){
        Etats etats = new Etats();
        etats.afficherEtat();
        etats.setCase(1, 1, 'T');
        etats.afficherEtat();
    }

    public static void testCheckAdverssaire(){
        Etats etats = new Etats();
        System.out.print("Le joueur qui joue Noir: adverssaire Blanc\n");
        System.out.println(etats.checkAdversaire('B', 0));
        System.out.print("Le joueur qui joue Noir: adverssaire Noir\n");
        System.out.println(etats.checkAdversaire('N', 0));
        System.out.print("Le joueur qui joue Blanc: adverssaire Noir\n");
        System.out.println(etats.checkAdversaire('N', 1));
        System.out.print("Le joueur qui joue Blanc: adverssaire Blanc\n");
        System.out.println(etats.checkAdversaire('B', 1));
    }

    public static void testCheckJoueur(){
        Etats etats = new Etats();
        System.out.print("Le joueur qui joue Noir: Joueur Noir\n");
        System.out.println(etats.checkJoueur('N', 0));
        System.out.print("Le joueur qui joue Noir: Joueur Blanc\n");
        System.out.println(etats.checkJoueur('B', 0));
        System.out.print("Le joueur qui joue Blanc: Joueur Blanc\n");
        System.out.println(etats.checkJoueur('B', 1));
        System.out.print("Le joueur qui joue Blanc: Joueur Noir\n");
        System.out.println(etats.checkJoueur('N', 1));
    }

    public static void testDansPlateau(){
        Etats etats = new Etats();
        System.out.print("Le coup est (1,1) est dans le plateau: " + etats.estDansLePlateau(1, 1) + "\n");
        System.out.print("Lecoup est (-1, 150) est dans le plateau: " + etats.estDansLePlateau(-1, 150) + "\n");
    }

    public static void testCoupValide(){
        Etats etats = new Etats();
        etats.afficherEtat();
        System.out.print("Le coup est (8,8) est valide: " + etats.estCoupValide(7, 7, 0) + "\n");
        System.out.print("Le coup est (6,5) est valide: " + etats.estCoupValide(5, 4, 0) + "\n");
    }

    public static void testTempsProf1(){
        IA ordi = new IA(0);
        long debutCalcul = System.nanoTime();
        ordi.minimax(new Etats(), 1);
        long finCalcul = System.nanoTime();
        System.out.println("Pour une profondeur de 1 on a: ");
        System.out.println("Temps de calcul: " + (finCalcul - debutCalcul)/1e6 + " ms");
    }

    public static void testTempsProf2(){
        IA ordi = new IA(0);
        long debutCalcul = System.nanoTime();
        ordi.minimax(new Etats(), 2);
        long finCalcul = System.nanoTime();
        System.out.println("Pour une profondeur de 1 on a: ");
        System.out.println("Temps de calcul: " + (finCalcul - debutCalcul)/1e6 + " ms");
    }

    public static void testTempsProf3(){
        IA ordi = new IA(0);
        long debutCalcul = System.nanoTime();
        ordi.minimax(new Etats(), 3);
        long finCalcul = System.nanoTime();
        System.out.println("Pour une profondeur de 1 on a: ");
        System.out.println("Temps de calcul: " + (finCalcul - debutCalcul)/1e6 + " ms");
    }

    public static void testTempsProf4(){
        IA ordi = new IA(0);
        long debutCalcul = System.nanoTime();
        ordi.minimax(new Etats(), 4);
        long finCalcul = System.nanoTime();
        System.out.println("Pour une profondeur de 1 on a: ");
        System.out.println("Temps de calcul: " + (finCalcul - debutCalcul)/1e6 + " ms");
    }
}
