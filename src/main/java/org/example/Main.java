package org.example;

import java.util.Scanner;

public class Main {
    public static void Main(String [] args) {
        BookStore bs = new BookStore();
        bs.loadFromFile();

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            choice = displayMenu(sc);
            sc.nextLine();

            switch(choice) {
                case 1 :
                    String isbn ;
                    do {
                        System.out.println("Enter ISBN: ");
                        isbn = sc.nextLine();
                        if(isbn.isEmpty()) {
                            System.out.println("ISBN should not be empty, please fill it.");
                        }
                    }while(isbn.isEmpty());

                    String title;
                    do {
                        System.out.print("Enter title: ");
                        title = sc.nextLine();

                        if (title.isEmpty()) {
                            System.out.println("Title should not be empty, please fill it. ");
                        }

                    } while (title.isEmpty());


                    double price ;
                    do {
                        System.out.println("Enter price. ");
                        price = sc.nextDouble();
                        sc.nextLine();

                        if(price<=0) {
                            System.out.println("Price must be positive.");
                        }

                    }while(price <= 0);

                    String author;
                    do {
                        System.out.println("Enter author: ");
                        author = sc.nextLine();

                        if (author.isEmpty()) {
                            System.out.println("Author should not be empty, please fill it.");
                        }

                    } while (author.isEmpty());

                    Book b = new Book(isbn,title,author,price);
                    bs.addBook(b);
                    break;
                case 2:
                    System.out.println("Enter ISBN: ");
                    String findByisbn = sc.nextLine();
                    Book found = bs.searchByIsBN(findByisbn);

                    if(found != null) {
                        System.out.println(found);
                    }else {
                        System.out.println("book not found");
                    }
                    break;

                case 3: bs.displayBooks();
                    break;

                case 4: System.out.println("Enter isBN: ");
                    String deleteByISBN = sc.nextLine();
                    bs.deleteByIsBN(deleteByISBN);
                    break;

                case 5: System.out.println("Thank you.");
                    bs.saveToFile();
                    break;
                default: System.out.println("Enter from the menu. ");
            }


        }
        while(choice != 5);
        sc.close();




    }
    public static int displayMenu(Scanner sc) {
        System.out.println("Welcome to Book Store Management System. ");
        System.out.println("Choose from the menu: ");
        System.out.println("1. Add Book. ");
        System.out.println("2. Search by ISBN: ");
        System.out.println("3. Display All Books: ");
        System.out.println("4. Delete by ISBN: ");
        System.out.println("5. Exit. ");

        return sc.nextInt();

    }
}