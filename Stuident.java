public class Stuident {
    private int no;
    private static int count = 1;
    private String name;
    private String password;
    private boolean loggedin;
    static String college = "it";

    Stuident(String name, String password) {
        this.no = count;
        this.name = name;
        this.password = password;
        count++;
    }

    public boolean logIn(int enterdNo, String enteredpassword) {
        if (enterdNo == no && enteredpassword.equals(password)) {
            loggedin = true;
            return true;
        } else {
            return false;
        }
    }

    @Override
    public String toString() {
        return "student {" + "no=" + no + "name=" + name + "}";
    }
}
/*
 * public class Main {
 * public static void main(String[] args) {
 * Stuident S1 = new Stuident("abdo", "12334");
 * Stuident S3 = new Stuident("abdelkhalek", "2345");
 * Stuident S2 = new Stuident("belarbi", "2346");
 * System.out.println(S1.logIn(1, "12334"));
 * System.out.println(S2.logIn(2, "2345"));
 * System.out.println(S3.logIn(3, "2346"));
 * }
 * }
 */