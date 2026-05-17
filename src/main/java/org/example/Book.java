package org.example;
public class Book {
    private String isBN;
    private String title;
    private String author;
    private double price;

    public Book(String isBN, String title, String author, double price) {
        this.isBN = isBN;
        this.title = title;
        this.author = author;
        this.price = price;

    }

    public String getIsBN() {
        return isBN;
    }

    public void setIsBN(String isBN) {
        this.isBN = isBN;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Book [isBN=" + isBN + ", title=" + title + ", author=" + author + ", price=" + price + "]";
    }

}
