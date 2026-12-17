package week4;
class Mahesh{
    int asset(){
        return 500000;
    }
}
class Shivani extends Mahesh{
    int asset(){
        return 1000000;
    }
}

public class AssetEx {
    public static void main(String[] args) {
        Mahesh obj = new Mahesh();
        System.out.println(obj.asset());

        Shivani obj1= new Shivani();
        System.out.println(obj1.asset());
    }
}
