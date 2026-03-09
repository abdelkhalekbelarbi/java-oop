public class Etudient {
    long Matricule;
    String nome, prenom, spec;
    char sec;
    float NoteA, NoteB, NoteC;

    public Etudient() {
        this.Matricule = 12323444;
        this.nome = "belarbi";
        this.prenom = "abdo";
        this.spec = "sigl";
        this.sec = 'A';
        this.NoteA = 11;
        this.NoteB = 12;
        this.NoteC = 13;

    }

    public void affichier() {
        System.out.println("the matricule is :" + Matricule);
        System.out.println("the name is : " + nome);
        System.out.println("the prenom is:" + prenom);
        System.out.println("the spec is:" + spec);
        System.err.println("the section is :" + sec);
        System.out.println("the noteA is :" + NoteA);
        System.out.println("the noteB is :" + NoteB);
        System.out.println("the noteC is :" + NoteC);
    }

    public float moyen(float n1, float n2, float n3) {
        float moyen = (n1 + n2 + n3) / 3;
        return moyen;
    }

    public void setsec(char n) {
        if (n == 'A') {
            this.sec = 'A';
        } else if (n == 'B') {
            this.sec = 'B';
        } else {
            this.sec = 'c';
        }
    }

    public String getName() {
        return this.nome;
    }
}
