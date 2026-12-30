package week6;

abstract class VijayShanker {
    abstract void helicopterShot();

    void drive() {
        System.out.println("i know drive");
    }

}

class Dhoni extends VijayShanker {
    @Override
    void helicopterShot() {
        System.out.println("i know helicopterShot");
    }
}

public class CricketExample {
    public static void main(String[] args) {
        VijayShanker obj = new Dhoni();
        obj.helicopterShot();
        obj.drive();
    }
}
