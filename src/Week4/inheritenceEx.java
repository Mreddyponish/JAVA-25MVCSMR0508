package Week4;
class bruh{
    int height(){
        return 6;
    }
}
class bruh1 extends bruh{
    int height(){
        return 7;
    }

}
public class inheritenceEx {
    public static void main(String[] args) {
        bruh1 obj=new bruh1();
        System.out.println(obj.height());


    }
}

/*
Inheritance
acquiring properties & methods from 1 class to another class

1.Single-one class extends to another class
2.Multilevel
3.Hierarchical
4.Multiple
5.Hybrid

-> java doesn't support multiple and hybrid
 */