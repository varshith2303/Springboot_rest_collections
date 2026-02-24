package org.example.firstdemo.service;

import org.example.firstdemo.dao.MovieDao;
import org.example.firstdemo.entity.Movie;
import org.springframework.stereotype.Component;


public class MovieServiceImpl implements MovieService{
    private MovieDao movieDao;

    public MovieServiceImpl(MovieDao movieDao) {
        this.movieDao = movieDao;
    }
    @Override
    public Movie save(Movie movie) {
        if(movie.getTitle()==null ||movie.getDirector()==null || movie.getGenre()==null){
            System.out.println("Invalid movie data. Title, director, and genre are required.");
            return null;
        }
        System.out.println("Saving movie: " + movie.getTitle());
        return movieDao.save(movie);
    }

    @Override
    public int deleteById(int id) {
        if(id<=0){
            System.out.println("Invalid movie ID. ID must be greater than 0.");
            return 0;
        }
        return movieDao.deleteById(id);
    }
}
