public class Car {
    private String name;
    private int maxSpeed;
    private int model;
    private float price;

    public void setName(String n) {
        this.name = n;
        // this.maxSpeed = m;
        // this.model = model;
        // this.price = p;
    }

    public String getName() {
        return name;

    }

    /// methode setModel:
    public void setModel(int m) {
        if (m > 2015) {
            this.model = m;
        } else {
            System.out.println("we cant take this car  anymore");
        }
    }

    /// methode getModel:
    public int getModel() {
        return model;
    }

    /// methode setMaxSpeeed:
    public void setMaxSpeed(int l) {
        if (l > 230) {
            System.out.println("you broke the rule you deserve go the jail");
        } else {
            this.maxSpeed = l;
        }
    }

    public int getMaxSpeed() {
        return maxSpeed;
    }

    /// methode setPrice:
    public void setPrice(float P) {
        if (P > 120) {
            System.out.println("the price is to hight  so get lost ");
        } else {
            this.price = P;
        }
    }

    public float getPrice() {
        return price;
    }
}

/*
 * public class Main {
 * public static void main(String[] args) {
 * Car C1 = new Car();
 * // C1.setName("kia");
 * // System.out.println("maxspeed is :" + C1.maxSpeed);
 * // System.out.println("model is :" + C1.model);
 * // System.out.println(C1.getName());
 * // C1.setModel(2018);
 * C1.setModel(2011);
 * System.out.println(C1.getModel());
 * C1.setMaxSpeed(250);
 * System.out.println(C1.getMaxSpeed());
 * C1.setPrice(139);
 * System.out.println(C1.getPrice());
 * }
 * }
 */