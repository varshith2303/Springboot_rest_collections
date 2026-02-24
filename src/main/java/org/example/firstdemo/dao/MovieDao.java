package org.example.firstdemo.dao;

import org.example.firstdemo.entity.Movie;
import org.springframework.stereotype.Component;



public interface MovieDao {
    Movie save(Movie movie);
    int deleteById(int id);
}
