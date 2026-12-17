package Week4;

class Student{
    int sid;
    String sname;

    public int getSid() {
        return sid;
    }

    public void setSid(int sid) {
    if(sid > 0) {
        this.sid = sid;
    }
    }

    public String getSname() {
        return sname;
    }

    public void setSname(String sname) {
        this.sname = sname;
    }
}


public class EncapsulationEx {
    public static void main(String[] args) {
        Student obj=new Student();
        obj.sname="Reddy";
        obj.sid=1011;
    }
}
/*
Binding data & methods together in an entity(to protect the data through methods)

keep variables private,access variables through methods(which are public)
 */