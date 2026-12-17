package Week5;

class Sherni {
    void eatingGame() {
        System.out.println("Sherni Won");
    }
}

class Sherubeta extends Sherni {
    @Override
    void eatingGame() {
        System.out.println("Sherubeta Won");
    }

    static class Sherubeta2 extends Sherubeta {
        @Override
        void eatingGame() {
            System.out.println("Sherubeta2 Won");
        }
    }

    void ludogame() {
        System.out.println("Sherubeta2 won the game");
    }
}

public class TigerFamily {
    public static void main(String[] args) {

        Sherni obj = new Sherubeta.Sherubeta2();

        obj.eatingGame();
    }
}