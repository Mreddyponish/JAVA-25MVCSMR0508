package Week3;

public class StringEx {
    public static void main(String[] args) {


    /*
string is Immutable, it creates new object
2 ways to create object:
1)string literal
2)new Keyword
== check address reference.equals checks content value
 */


        String s = "Reddy ";
        s.concat("Ponish");
        String a = new String("Rajkamal");
        System.out.println(s = a);
        System.out.println(s == a);
    }
}

