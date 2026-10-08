import java.util.*;
class book_idCard{
    //variables
    String title;
    String author;
    int book_id;
    double price;
    //constructor
    book_idCard(String title,String author,int book_id,double price){
        this.title=title;
        this.author=author;
        this.book_id=book_id;
        this.price=price;
    }
    //method for displaying book id card
    void displayBookCard(){
        System.out.println();
        System.out.println("-------Book Details-------");
        System.out.println("Title : "+title);
        System.out.println("Author : "+author);
        System.out.println("Book ID : "+book_id);
        System.out.println("Price : "+price);
        System.out.println("--------------------------");
        System.out.println();
    }
}
public class Library{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        book_idCard s1=new book_idCard("Physics for Engineers","Dr.narayana",1234,987.63);
        s1.displayBookCard();
        book_idCard s2=new book_idCard("Advance Data Structure and Algorithm","Prof George",16758,2043.88);
        s2.displayBookCard();
    }
}