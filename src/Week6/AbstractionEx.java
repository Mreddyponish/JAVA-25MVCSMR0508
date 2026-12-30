package Week6;

abstract class Rehan {
    abstract void engine();
}

class Venkat extends Rehan {

    @Override
    void engine() {
        System.out.println("I know how engine works");
    }
}

public class AbstractionEx {
    public static void main(String[] args) {

        Rehan obj = new Venkat();
        obj.engine();
    }
}

/*
Abstraction - 2 types

1. Abstract Class
2. Interface

Abstraction:
Hiding implementation details and showing only essential features.

Notes:
1. An abstract class can contain abstract and non-abstract methods.
2. A class that extends an abstract class must implement its abstract methods.
3. If a subclass does not implement all abstract methods,
   it must also be declared abstract.
*/