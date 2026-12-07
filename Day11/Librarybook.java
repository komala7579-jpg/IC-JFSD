class Book{
    private int bookId;
    private String bookName;
    private boolean available=true;
    Book(int bookId,String bookName){
        this.bookId=bookId;
        this.bookName=bookName;
    }
    public String getBookName(){
        return bookName;
    }
    public boolean isAvailable(){
        return available;
    }
    public void setAvailable(boolean available){
        this.available=available;
    }
}
class Member{
    private int memberId;
    private String memberName;
    Member(int memberId,String memberName){
        this.memberId=memberId;
        this.memberName=memberName;
    }
    void borrowBook(Book b){
        if(b.isAvailable()){
            b.setAvailable(false);
            System.out.println(memberName+" borrowed "+b.getBookName());
        }
        else{
            System.out.println("Book is already issued");
        }
    }
    void returnBook(Book b){
        if(!b.isAvailable()){
            b.setAvailable(true);
            System.out.println(memberName+" returned "+b.getBookName());
        }
        else{
            System.out.println("Book is already available");
        }
    }
}
class Library{
    void displayBook(Book b){
        System.out.println("Book Name: "+b.getBookName());
        if(b.isAvailable()){
            System.out.println("Status: Available");
        }
        else{
            System.out.println("Status: Issued");
        }
    }
}
public class Librarybook{
    public static void main(String[] args){
        Book b=new Book(101,"Java Programming");
        Member m=new Member(1,"Ravi");
        Library l=new Library();
        l.displayBook(b);
        m.borrowBook(b);
        m.borrowBook(b);
        l.displayBook(b);
        m.returnBook(b);
        l.displayBook(b);
    }
}