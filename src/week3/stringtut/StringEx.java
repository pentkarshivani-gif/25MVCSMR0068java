package week3.stringtut;

public class StringEx {
    public static void main(String[] args) {
        String s="shivv";
       s =  s.concat("uuuu");
        System.out.println(s);

        String a=new String("mahii");
        System.out.println(a);

        String s1="shivv";
        String a1=new String("shivv");
        System.out.println(s1.equals(a1));
        System.out.println(s == a);

    }
}
/*
string is Immuatable ,it creates new object
2 ways increate object

1) string literal
2)new keyword

== checks addess references
.equals checks content value
 */