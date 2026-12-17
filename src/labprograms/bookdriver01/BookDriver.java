package labprograms.bookdriver01;
class Book{
    //Instance variables
    int bookId;
    String bookName;
    String author;
    double price;

    //1.Default Constructor
    Book(){
        bookId= 101;
        bookName="Unknown";
        author="Unknown";
        price =0.0;
    }
    //2.Prametered Constructor(4 parameters)
    Book(int bookId,String bookName ,String author,double price ){
        this.bookId=bookId;
        this.bookName=bookName;
        this.author=author;
        this.price=price;
    }
    //3.Overload Constructor (2 parameters)
    Book(int bookId,String bookName){
        this.bookId=bookId;
        this.bookName=bookName;
        this.author="Not Assigned";
        this.price=0.0;
    }
    //4.Overloaded Constructor(3 parameters)
    Book(int bookId,String bookName ,String author ){
        this.bookId=bookId;
        this.bookName=bookName;
        this.author=author;
        this.price=0.0;
    }
    //Display method
    void display(){
        System.out.println("Book ID   :" + bookId);
        System.out.println("Book Name :" + bookName);
        System.out.println("Author    :" + author);
        System.out.println("Price     :" + price);
        System.out.println("-----------------");


    }
}


public class BookDriver {
    public static void main(String[] args) {
        //1 calling default constructor
        Book b1= new Book();

        //2 calling overload constructor(4 parameters)
        Book b2=new Book(102,"java Programming","james Gosling",65000);

        //3 calling overloaded constructor(2 parameters)
        Book b3=new Book(103,"python programming");
        //4 calling overloaded constructor(3 parameters)
        Book b4 =new Book(104,"Effective Java","Joshua Bloch");
        //display all objects
        b1.display();
        b2.display();
        b3.display();
        b4.display();
    }
}