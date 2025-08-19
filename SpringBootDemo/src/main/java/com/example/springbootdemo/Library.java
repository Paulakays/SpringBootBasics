package com.example.springbootdemo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

//Required for spring boot to handle java objects
@Component
public class Library {
    String name;
    int numberOfBooks;
    String address;
    String phoneNumber;
    String email;
    String website;
    String operatingHours;

    public Library(String name, int numberOfBooks, String address, String phoneNumber, String email, String website, String operatingHours) {
        this.name = name;
        this.numberOfBooks = numberOfBooks;
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.website = website;
        this.operatingHours = operatingHours;
    }


    public void setName(String name) {
        this.name = name;
    }


    public void setNumberOfBooks(int numberOfBooks) {
        this.numberOfBooks = numberOfBooks;
    }


    public void setAddress(String address) {
        this.address = address;
    }


    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }


    public void setEmail(String email) {
        this.email = email;
    }


    public void setWebsite(String website) {
        this.website = website;
    }


    public void setOperatingHours(String operatingHours) {
        this.operatingHours = operatingHours;
    }

    public void libraryDetails() {
        System.out.println("Library: " + name + " Address: " + address + " Email: " + email + " Website: " + website + " Operating Hours: " + operatingHours + " Phone number: " + phoneNumber + " Number of Books: " + numberOfBooks);
        book.displayBookDetails();
    }


    public Library() {

    }

    //Handles another class related to this class
    @Autowired
    Book book = new Book();


}
