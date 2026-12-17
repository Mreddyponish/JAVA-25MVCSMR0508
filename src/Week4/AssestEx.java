package Week4;

class Reddy {
    int asset() {
        return 500000;
    }
}

class Naveen extends Reddy {
    @Override
    int asset() {
        return 600000;
    }
}

public class AssestEx {
    public static void main(String[] args) {

        Reddy obj1 = new Reddy();
        System.out.println(obj1.asset());

        Naveen obj2 = new Naveen();
        System.out.println(obj2.asset());
    }
}