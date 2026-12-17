package Week2;
class cricket{
    int overs;
    void bowling(){
        System.out.println("Bumrah is bowling");
    }
}

public class CricketExample {
    public static void main(String[] args){
        cricket obj = new cricket();
        obj.overs = 20;

        obj.bowling();
    }
}
