public class Addresse {
    int numero;
    String nomRue;
    long codePostal;
    String ville;

    public Addresse() {
        this.numero = 11;
        this.nomRue = "R1";
        this.codePostal = 10000;
        this.ville = "mostagannem";
    }

    public void affichier() {
        System.out.println("this numero is :" + numero);
        System.out.println("this nomRue is : " + nomRue);
        System.out.println("this codePostal is " + codePostal);
        System.out.println("this ville is :" + ville);
    }

    public int getModify(int n1) {
        n1++;
        return this.numero = n1;
    }

}
/*
 * public class Main {
 * 
 * public static void main(String[] args) {
 * Addresse A1 = new Addresse();
 * A1.affichier();
 * int res = A1.getModify(12);
 * System.out.println("the res of new numero is :" + res);
 * }
 * }
 */