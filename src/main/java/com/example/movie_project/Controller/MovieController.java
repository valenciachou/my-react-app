package com.example.movie_project.Controller;

import ch.qos.logback.core.net.SyslogOutputStream;
import com.example.movie_project.DTO.ApiResponse;
import com.example.movie_project.POJO.Movie;
import com.example.movie_project.Service.MovieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
public class MovieController {

    @Autowired
    private MovieService movieService;

    @GetMapping("/movie")
    public ResponseEntity<List<Movie>> getMovie(){
        List<Movie> movies = movieService.getMovies();
        return new ResponseEntity(movies, HttpStatus.OK);
    }

    @GetMapping("/movie/{id}")
    public ResponseEntity<Movie> getMovieById(@PathVariable Long id){
        Movie movie = movieService.getMovieById(id);
        return ResponseEntity.ok(movie);
    }

    @PostMapping("/movie")
    public ResponseEntity<String> createMovie(@RequestBody Movie movie){
        // DB操作
        Movie save = movieService.createMovie(movie);
        // 產生新資源位置:POST 新增後，回傳 201 Created，並在 Header 的 Location 指到新資源的網址。
//        URI location = ServletUriComponentsBuilder
//                .fromCurrentRequest() //拿目前這個 request 的 URL ("/movie")
//                .path("/{id}") // 在後面補id
//                .buildAndExpand(save.getId()) // 把id替換成真的id
//                .toUri(); // 變成URL物件

        System.out.println("Creating movie " + movie);
        return ResponseEntity.status(201).body("Movie created successfully!");

        // 這樣寫public ResponseEntity<Movie>
//        return ResponseEntity.created(location).build();
        // 這樣會寫進返回的Body裡面, public那裡加上ApiResponse<>
//        return ResponseEntity.status(201)
//                .body(new ApiResponse<>("Movie created successfully", movie));


    }




    // other way to set the requestMethod
//    @RequestMapping(value= "/movie", method= RequestMethod.GET)
//    public Movie movie1(@RequestParam(defaultValue = "Movie") String name){
//        return new Movie(counter.incrementAndGet(), template.formatted(name));
//    }

}


