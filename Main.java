import java.util.Arrays;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Etudient E1 = new Etudient();
        E1.affichier();
        System.out.println("THE MOYEN IS :" + E1.moyen(11, 12, 13));
        E1.setsec('A');
        System.out.println("THE ENTER NAME IS :" + E1.getName());
        Etudient E2 = new Etudient();
        E2.affichier();
    }
}