package com.epam.campus;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        BookManager bookManager = new BookManager();
        UserManager userManager = new UserManager();

        bookManager.addBook("Wuthering Heights");
        bookManager.addBook("1984");

        userManager.addUser("Catherine");
        userManager.addUser("George");

        System.out.println("Books in library");
        for(String book : bookManager.getBooks()){
            System.out.println(book);
        }
        
        System.out.println("\nUsers in the library");
        for(String user : userManager.getUsers()){
            System.out.println(user);
        }
    }


}
