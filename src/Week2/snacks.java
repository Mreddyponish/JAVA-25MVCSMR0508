package Week2;
class chat{
    int puri=20;
    int idli=30;

    void idlimaking(){
        System.out.println(idli);
    }
    void purimaking(){
        System.out.println(puri);
    }
}

public class snacks {
    public static void main(String[] args) {
        chat obj=new chat();
        obj.purimaking();
        obj.idlimaking();

    }
}
