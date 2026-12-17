package week4;



class TanuDad{
    int height(){
        return 6;
    }
}
class Tanu extends  TanuDad{
    int height(){
        return 7;
    }

}

public class InheritanceEx {
    public static void main(String[] args) {
        Tanu obj = new Tanu();
        System.out.println(obj.height());
    }

}

/*
Inheritance
acquiring properties & methods from 1 class to another class
total 5
single
multi level
hierarchial

java doesnt support multiple & hybrid
 */
