package Week5;
class reddydad{
    void laddu(){
        System.out.println("dad won");
    }
}
class reddy extends reddydad{
    void laddu(){
        System.out.println("reddy won");
    }
    void shoes(){
        System.out.println("nike");
    }

}

public class RuntimeEx {
    public static void main(String[] args) {
//        reddydad obj1=new reddydad();
       reddy obj2=new reddy();

        reddydad obj=new reddy();
        obj.laddu();
        obj2.shoes();


    }
}



/*
reddydad obj = new reddy();
reference     actual object
 */