package org.example.firstdemo;

import org.example.firstdemo.entity.Movie;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class FirstdemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(FirstdemoApplication.class, args);
    }
                        Movie m=new Movie(1,"RRR","Rajamouli","action");

}
