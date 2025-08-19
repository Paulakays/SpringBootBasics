package com.example.springbootdemo;

import org.springframework.stereotype.Component;

@Component
public class Book {
    private String title;
    private String author;
    private int numberOfPages;

    public Book(String title, String author, int numberOfPages){
        this.title = title;
        this.author = author;
        this.numberOfPages = numberOfPages;
    }
    public Book(){}

    public void displayBookDetails(){
        System.out.println("Title: " + title + " Author: " + author + " Number of Pages: " + numberOfPages);
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setNumberOfPages(int numberOfPages) {
        this.numberOfPages = numberOfPages;
    }
}
