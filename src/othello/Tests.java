package othello;

import othello.*;

public class Tests{
    public static void main(){
        test1();
    }

    public static void test1(){
        Etats etats = new Etats(new Monde());
        System.out.println(etats.toString());
    }
}
