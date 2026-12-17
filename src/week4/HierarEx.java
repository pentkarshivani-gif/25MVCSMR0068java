package week4;
class Mom{
    int height(){
        return 5;
    }

}
class Sister{
    int height(){
        return 5;
    }
}
class Brother extends Mom{
    int height(){
        return 7;
    }

}
public class HierarEx {
    public static void main(String[] args) {
        Mom obj = new Mom();
        System.out.println(obj.height());

        Sister obj1 = new Sister();
        System.out.println(obj1.height());



    }
}
