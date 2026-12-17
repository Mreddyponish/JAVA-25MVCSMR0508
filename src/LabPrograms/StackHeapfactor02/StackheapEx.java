package LabPrograms.StackHeapfactor02;

class Student {
    int age = 20;
    String name = "Ponish";
}

public class StackheapEx {
    public static void main(String[] args) {

        int a = 10;
        int b = 20;

        Student s1 = new Student();
        Student s2 = new Student();

        s1.age = 25;

        System.out.println("Stack and Heap Memory Example");

        System.out.println("a = " + a);
        System.out.println("b = " + b);

        System.out.println("Student 1 Age: " + s1.age);
        System.out.println("Student 2 Age: " + s2.age);
    }
}