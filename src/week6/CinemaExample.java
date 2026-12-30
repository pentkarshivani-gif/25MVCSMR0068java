package week6;

abstract class Edocinema {
    abstract void avatarTechnology();
}

class Avatar extends Edocinema{
    @Override
    void avatarTechnology(){
        System.out.println("i know avatar technology");
    }
}

public class CinemaExample {
    public static void main(String[] args) {
        Edocinema obj = new Avatar();
        obj.avatarTechnology();
    }
}
