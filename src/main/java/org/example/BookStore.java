package org.example;


import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

public class BookStore {
    private ArrayList <Book> books = new ArrayList<>();

    public void addBook(Book book) {
        if (searchByIsBN(book.getIsBN()) == null) {
            books.add(book);
            saveToFile();
            System.out.println("Book added successfully.");
        } else {
            System.out.println("Book with this ISBN exists.");
        }
    }
    public Book searchByIsBN(String isbn) {
        for(Book b:books) {
            if(b.getIsBN().equals(isbn)) {
                return b;
            }

        }
        return null;
    }

    public void displayBooks() {

        if(books.isEmpty()) {
            System.out.println("no books");
            return ;
        }
        for(Book b:books) {
            System.out.println(b);
        }
    }
    public void deleteByIsBN(String isbn) {
        for(int i=0;i<books.size();i++) {
            if(books.get(i).getIsBN().equals(isbn)) {
                books.remove(i);
                saveToFile();

                System.out.println("Book is removed");
                return;
            }

        }
        System.out.println("Book is not found");
    }

    public void saveToFile() {
        try {
            PrintWriter writer = new PrintWriter(new FileWriter("books.txt"));
            for (Book b : books) {
                writer.println(b.getIsBN()+","+b.getTitle()+"," +b.getAuthor()+"," +b.getPrice());
            }
            writer.close();
            System.out.println("Books saved to file.");
        } catch (IOException e) {
            System.out.println("Error saving books to file.");
        }
    }
    public void loadFromFile() {
        try {
            File file = new File("books.txt");
            if (!file.exists()) {
                return;
            }

            Scanner sc = new Scanner(file);

            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                String[] parts = line.split(",");

                if (parts.length == 4) {
                    String isbn = parts[0];
                    String title = parts[1];
                    String author = parts[2];
                    double price = Double.parseDouble(parts[3]);
                    Book b = new Book(isbn, title, author, price);
                    books.add(b);
                }
            }

            sc.close();
        } catch (FileNotFoundException e) {
            System.out.println("File not found.");
        }
    }




}
