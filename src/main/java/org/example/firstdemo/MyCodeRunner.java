package org.example.firstdemo;

import org.example.firstdemo.entity.Movie;
import org.example.firstdemo.service.MovieService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.stereotype.Component;

@Component
public class MyCodeRunner implements CommandLineRunner {
    @Override
    public void run(String... args) throws Exception {
        System.out.println("Hello, this is my code runner!");
        ApplicationContext context = new AnnotationConfigApplicationContext(MyCustomAppConfig.class);
        MovieService movieService = context.getBean(MovieService.class);
        Movie movie = new Movie(1,"Inception", "Christopher Nolan", "Sci-Fi");
        movieService.save(movie);
        movieService.deleteById(-1);


    }
}
