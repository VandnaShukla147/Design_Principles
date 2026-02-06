package com.epam.campus;

import java.util.ArrayList;
import java.util.List;

public class BookManager {
    private List<String> books;

    //Constructor
    public BookManager(){
        this.books = new ArrayList<>();
    }

    public void addBook(String bookName){
        if(bookName == null || bookName.isEmpty()){
            throw new IllegalArgumentException("Book name cannot be empty.");
        }
        books.add(bookName);
    }
    public void removeBooks(String bookName){
        books.remove(bookName);
    }

    public List<String> getBooks(){
        return new ArrayList<>(books);
    }
}