package week5;
class ShivaniDad{
    void laddu(){
        System.out.println("Shivani dad won");
    }

}
class Shivani extends  ShivaniDad{
    void laddu(){
        System.out.println("Shivani  won");
    }
    void jumka(){
        System.out.println("lakme junka");
    }
}
public class RuntimePolymorphismEx {
    public static void main(String[] args) {

//        ShivaniDad obj1 = new ShivaniDad();
        Shivani obj2 = new Shivani();

        ShivaniDad obj = new Shivani();
        obj.laddu();
        obj2.jumka();
    }

}


/*
ShivaniDad obj = new Shivani();
reference            actual object
 */