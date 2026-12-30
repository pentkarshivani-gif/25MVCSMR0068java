package week7;

interface Flyable{
    void fly();
}
class Robo implements Flyable{
    @Override
    public void fly() {
        System.out.println("Robo can fly");
    }
}
class pakshiRaja implements Flyable{
    @Override
    public void fly() {
        System.out.println("Pakshiraja can fly");
    }
}


public class interfaceExample {
    public static void main(String[] args) {
        Flyable obj1 = new Robo();
        Flyable  obj2 = new pakshiRaja();
        obj1.fly();
        obj2.fly();
    }
}
