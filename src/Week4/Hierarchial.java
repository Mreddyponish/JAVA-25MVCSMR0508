package Week4;

class Ponish {
    void assets() {
        System.out.println("Ponish has 500000 assets");
    }
}

class Kumar extends Ponish {
    void kumarAssets() {
        System.out.println("Kumar has 600000 assets");
    }
}

class Pavan extends Ponish {
    void pavanAssets() {
        System.out.println("Pavan has 700000 assets");
    }
}

public class Hierarchial {
    public static void main(String[] args) {

        Kumar obj1 = new Kumar();
        obj1.assets();
        obj1.kumarAssets();

        Pavan obj2 = new Pavan();
        obj2.assets();
        obj2.pavanAssets();
    }
}