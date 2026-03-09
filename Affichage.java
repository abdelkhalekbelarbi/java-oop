import java.util.Scanner;

public class Affichage {
    public static void main(String[] args) {

        /*
         * Scanner input = new Scanner(System.in);
         * System.out.println("enter number integer");
         * int A = input.nextInt();
         * System.out.println("the number is " + A);
         * System.out.println("enter num");
         * Scanner output = new Scanner(System.in);
         * String name = output.nextLine();
         * System.out.println("the name is " + name);
         * 
         * int i = 0;
         * while (i++ <= 5) {// i=1;
         * System.out.println("count #" + i);
         * 
         * }
         * System.out.println("count " + i);
         */
        int count = 1;
        /*
         * do {
         * System.out.println("count  #" + count);
         * count++;
         * } while (count <= 8);
         * System.out.println(count);
         */
        int i = 0;
        for (i = 0; i < 5; i++) {
            System.out.println("count" + i);
        }
        System.out.println("count #" + i);
    }
}
