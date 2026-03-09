public class ProgEtudient {
    long Matricule;
    String nome, prenom, spec;
    char sec;
    float NoteA, NoteB, NoteC;

    public ProgEtudient(long mat, String nome, String prenom, String spec, char sec, float NoteA, float NoteB,
            float NoteC) {
        this.Matricule = mat;
        this.nome = nome;
        this.prenom = prenom;
        this.sec = sec;
        this.spec = spec;
        this.NoteA = NoteA;
        this.NoteB = NoteB;
        this.NoteC = NoteC;
    }

    public void affichier() {
        System.out.println("the matricule is:" + Matricule);
        System.out.println("the nome is :" + nome);
        System.out.println("the prenom :" + prenom);
        System.out.println("the sec is :" + sec);
        System.out.println("the spec is :" + spec);
        System.out.println("the Note A is :" + NoteA);
        System.out.println("the Note B is:" + NoteB);
        System.out.println("the note C is :" + NoteC);
    }

    public float getMoyen(float n1, float n2, float n3) {
        float res = n1 + n2 + n3;
        return res;
    }
}

/*
 * import java.util.Arrays;
 * import java.util.Scanner;
 * public class Main {
 * public static void main(String[] args) {
 * ProgEtudient E1 = new ProgEtudient(512555, "azi", "amine", "isil", 'A', 13,
 * 12, 11);
 * ProgEtudient E2 = new ProgEtudient(512004, "ziane", "maroua", "isil", 'B',
 * 14, 15, 16);
 * E2.affichier();
 * E1.affichier();
 * System.out.println("the moyen of E2 is :" + E2.getMoyen(13, 12, 11));
 * System.out.println("the moyen of E1 is :" + E1.getMoyen(14, 15, 16));
 * }
 * }
 */