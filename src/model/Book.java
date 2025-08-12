package model;

public class Book {

//    bookName to exactly know which book to store
    private String bookName;
//    bookAuthor for identifing the author with the bookName and referencing too
    private String bookAuthor;
//    bookPrice to give the library member the book (issuing the book). and making fine to when the book is not returned.
    private int bookPrice;

    public String getBookName() {
        return bookName;
    }

    public void setBookName(String bookName) {
        this.bookName = bookName;
    }

    public String getBookAuthor() {
        return bookAuthor;
    }

    public void setBookAuthor(String bookAuthor) {
        this.bookAuthor = bookAuthor;
    }

    public int getBookPrice() {
        return bookPrice;
    }

    public void setBookPrice(int bookPrice) {
        this.bookPrice = bookPrice;
    }
}
