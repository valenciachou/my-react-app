package com.example.movie_project.Repository;

import com.example.movie_project.POJO.Movie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import javax.naming.Name;
import java.util.List;

@Repository
public interface MovieRepository extends JpaRepository<Movie, Long> {
}