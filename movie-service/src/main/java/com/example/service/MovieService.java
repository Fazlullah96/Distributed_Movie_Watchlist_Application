package com.example.service;

import com.example.dtos.MovieRequestDto;
import com.example.dtos.MovieResponseDto;
import com.example.exception.MovieNotFoundException;
import com.example.model.Movie;
import com.example.repo.MovieRepo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class MovieService {
    private final MovieRepo movieRepo;

    @CachePut(key = "#result.id", value = "MOVIE_CACHE")
    @Transactional
    public MovieResponseDto addMovie(MovieRequestDto request){
        Movie movie = Movie
                .builder()
                .title(request.getTitle())
                .genre(request.getGenre())
                .director(request.getDirector())
                .releaseYear(request.getReleaseYear())
                .build();
        Movie savedMovie = movieRepo.save(movie);
        return MovieResponseDto
                .builder()
                .id(savedMovie.getId())
                .title(savedMovie.getTitle())
                .genre(savedMovie.getGenre())
                .releaseYear(savedMovie.getReleaseYear())
                .build();
    }

    @Cacheable(key = "#id", value = "MOVIE_CACHE")
    @Transactional(readOnly = true)
    public MovieResponseDto getMovieById(int id){
        Movie movie = movieRepo.findById(id).orElseThrow(() -> new MovieNotFoundException("Movie Not found for Id : " + id));
        return MovieResponseDto
                .builder()
                .id(movie.getId())
                .title(movie.getTitle())
                .genre(movie.getGenre())
                .releaseYear(movie.getReleaseYear())
                .build();
    }


    public boolean doesMovieExist(int id){
        log.info("Inside doesMovieExist");
        return movieRepo.existsById(id);
    }

    public String getWelcome(){
        return "Welcome to Movie Service";
    }
}
