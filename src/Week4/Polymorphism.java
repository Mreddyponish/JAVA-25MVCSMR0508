package Week4;

class mat {
    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }
}

public class Polymorphism {
    public static void main(String[] args) {
        mat obj = new mat();
        System.out.println(obj.add(10, 20));
        System.out.println(obj.add(10, 20, 30));
    }
}
/*
polymorphism - 2 types

compileTime polymorphism (Method overloading )
Runtime polymorphism (Method overriding )

compileTime Polymorphism (Method overloading)
----------------------------
same class
Method name should be same
Return type should be same
no of parameter should be different

--------------------------------------------
Runtime polymorphism (method overriding)
------------------------
Multiple classes
method name should be same
return type should be same
no of parameters should be same
 */

