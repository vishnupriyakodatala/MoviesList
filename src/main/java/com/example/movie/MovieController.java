/*
 * You can use the following import statements
 * 
 * import org.springframework.web.bind.annotation.*;
 * import java.util.*;
 * 
 */

// Write your code here
package com.example.movie;

import org.springframework.web.bind.annotation.*;

import java.util.*;
import com.example.movie.Movie;
import com.example.movie.MovieService;

@RestController
public class MovieController {
    MovieService movieService = new MovieService();


    @GetMapping("/movies")
    public ArrayList<Movie> getMovie(){
        return movieService.getMovies();
    }

    @GetMapping("/movies/{movieId}")
    public Movie getMovieId(@PathVariable("movieId") int movieId) {
        return movieService.getMovieId(movieId);
    }

    @PostMapping("/movies")
    public Movie addMovie(@RequestBody Movie movie) {
        return movieService.addMovie(movie);
    }

    @PutMapping("/movies/{movieId}")
    public Movie updateMovie(@PathVariable("movieId") int movieId, @RequestBody Movie movie) {
        return movieService.updateMovie(movieId, movie);
    }

    @DeleteMapping("/movies/{movieId}")
    public void deleteMovie(@PathVariable("movieId") int movieId) {
        movieService.deleteMovie(movieId);
    }

}