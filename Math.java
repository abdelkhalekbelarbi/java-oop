public class Math {
    int val;

    public Math() {
    }

    public Math(int val) {
        this.val = val;
    }

    static Math add(Math a, Math b) {
        Math c = new Math();
        c.val = a.val + b.val;
        return c;
    }

}
/*
 * Math obj1 = new Math(20);
 * Math obj2 = new Math(1);
 * Math obj3 = Math.add(obj1, obj2);
 * System.out.println("obj3:" + obj3.val);
 * 
 */