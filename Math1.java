public class Math1 {
    int val;
    // int val2;

    // constructor without paramiters:
    public Math1() {
    }

    // constructor :
    public Math1(int val) {
        this.val = val;
        // this.val2 = val2;
    }

    /// methode to rturn object:
    public static Math1 add(Math1 n1, Math1 n2) {
        Math1 n3 = new Math1();
        n3.val = n1.val + n2.val;
        return n3;
    }

    public boolean isequal(Math1 n1, Math1 n2) {
        if (n1.val == n2.val) {
            return true;
        } else {
            return false;

        }
    }
}
/*
 * public class Main {
 * 
 * public static void main(String[] args) {
 * Math1 M1 = new Math1(2);
 * Math1 M2 = new Math1(2);
 * Math1 M4 = Math1.add(M1, M2);
 * // System.out.println(M4.isequal(M1, M2));
 * System.out.println("the val of math1 is :" + M4.val);
 * // System.out.println("the val2 of math1 is :" + M4.val2);
 * System.out.println("the return value :" + M4.isequal(M1, M2));
 * 
 * }
 * }
 */