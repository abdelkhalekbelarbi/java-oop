public class Person {
    String nome, prenom;
    Addresse addresse;

    public Person() {
        this.nome = "belarbi";
        this.addresse = addresse;
        this.prenom = "abdo";
    }

    public void affichier() {
        System.out.println("the nome is :" + nome);
        System.out.println("the addresse is :" + addresse);
        System.out.println("the prenom is :" + prenom);

    }

    public Addresse getModify(Addresse a) {
        return a;
    }
}
