package Week4;

class tiger{
    void eat(){
        System.out.println("simple eating");
    }
    void eat(String chicken){
        System.out.println(chicken);
    }
    void eat(int bisleri){
        System.out.println(bisleri);
    }
}

public class AnimalEX {
    public static void main(String[] args) {
        tiger obj = new tiger();
        obj.eat();
        obj.eat("malla reddy chicken");
        obj.eat(100);

    }
}