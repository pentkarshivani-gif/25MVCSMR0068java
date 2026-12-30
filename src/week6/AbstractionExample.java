package week6;

abstract class Rehan {
     abstract void engine();
}

class Venkat extends Rehan{
    @Override
    void engine(){
        System.out.println("i know how engine works");
    }

}

public class AbstractionExample {
    public static void main(String[] args) {
        Rehan obj = new Venkat();
        obj.engine();
    }
}
/*
Abstraction - 2 types

abstract class
interface

hiding implementation,showing only essential parts

Note:
if there is 1 abstraction class or 1 interface
there should be atleast 1 class which implements it


-------------------------------------------------------------
abstract class
can have instance varianles
contain constructor
supports only single inheritance
uses exteds keyword
can have abstract or concrere methods
instance & static variable
connot create object

-------------------------------------------------------------------
interface
only public static final variable
no constructor
supports multiple inheritance
uses implements keyword
can have abstract & private,default,static methods
constants only
cannot create object
 */
