package week4;
class Student {
    int Sid;
    String Sname;

    public int getSid() {
        return Sid;
    }

    public void setSid(int sid) {
        if (Sid > 0) {
            this.Sid = sid;
        }
    }
    public String getSname() {
        return Sname;
    }

    public void setSname(String sname) {
        Sname = sname;
    }
}

public class EncapsulationEx {
    public static void main(String[] args) {


        System.out.println();
    }
}
/*

Encapsulation
Binding data & methods together in a single entity
(to protect data through methods)

Keep variables private,
access variables through methods(which are public)

 */