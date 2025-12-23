package com.example.movie_project.Service;

import com.example.movie_project.POJO.Movie;
import com.example.movie_project.Repository.MovieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class MovieService {

    @Autowired
    private MovieRepository movieRepository;

    // 查詢全部movie
    public List<Movie> getMovies(){
        return movieRepository.findAll();
    }

    //用 id 查詢 movie
    public Movie getMovieById(Long id){
        return movieRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "not found the id:" + id));
    }

    // create movie
    public Movie createMovie(Movie movie){
        System.out.println("Creating movie " + movie);
        // 避免客戶端塞id值，因為是自動增加得auto_increment
        movie.setId(null);
        return movieRepository.save(movie);
    }

}
