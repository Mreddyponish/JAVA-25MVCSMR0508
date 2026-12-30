package Week6;

abstract class VijayShankar {

    abstract void helicoptershot();

    void drive() {
        System.out.println("I know how to drive");
    }
}

class Dhoni extends VijayShankar {

    @Override
    void helicoptershot() {
        System.out.println("I know the helicopter shot");
    }
}

public class Abstraction2 {

    public static void main(String[] args) {

        VijayShankar obj = new Dhoni();

        obj.helicoptershot();
        obj.drive();
    }
}