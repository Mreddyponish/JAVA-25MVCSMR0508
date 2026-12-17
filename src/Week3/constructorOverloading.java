package Week3;

// Java program to demonstrate constructor overloading

class Student5 {
    int id;
    String name;
    int age;

    // Creating two-argument constructor
    Student5(int i, String n) {
        id = i;
        name = n;
    }

    // Creating three-argument constructor
    Student5(int i, String n, int a) {
        id = i;
        name = n;
        age = a;
    }

    // Display method
    void display() {
        System.out.println(id + " " + name + " " + age);
    }
}

public class constructorOverloading {
    public static void main(String[] args) {

        Student5 s1 = new Student5(111, "Reddy");

        Student5 s2 = new Student5(222, "Ponish", 25);

        s1.display();
        s2.display();
    }
}