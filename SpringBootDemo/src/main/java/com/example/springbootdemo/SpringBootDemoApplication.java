package com.example.springbootdemo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SpringBootDemoApplication {

    public static void main(String[] args) {

        ApplicationContext context = SpringApplication.run(SpringBootDemoApplication.class, args);
        Library obj = context.getBean(Library.class);

        obj.setName("Library of Congress");
        obj.setNumberOfBooks(1000000);
        obj.setAddress("Washington, DC");
        obj.setPhoneNumber("202-555-1212");
        obj.setEmail("congresslibrary@gmail.com");
        obj.setWebsite("www.loc.gov");
        obj.setOperatingHours("Monday-Friday 9am-5pm");


        obj.book.displayBookDetails();
        obj.book.setTitle("The Art of Computer Programming");
        obj.book.setAuthor("Caleb McLaughlin");
        obj.book.setNumberOfPages(400);
        obj.libraryDetails();
    }

}
