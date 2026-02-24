package org.example.firstdemo.dao;

import org.example.firstdemo.entity.Movie;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;



public class MovieDaoImpl implements MovieDao{
    Map<Integer, Movie> m=new HashMap<>();
    @Override
    public Movie save(Movie movie) {
        m.put(movie.getId(), movie);
        return movie;
    }
    public int deleteById(int id){
        m.remove(id);
        return id;
    }


}
