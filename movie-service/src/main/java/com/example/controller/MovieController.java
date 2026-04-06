package com.example.controller;

import com.example.dtos.MovieRequestDto;
import com.example.dtos.MovieResponseDto;
import com.example.service.MovieService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/movie")
@RequiredArgsConstructor
@Slf4j
public class MovieController {
    private final MovieService movieService;

    @PostMapping("")
    public ResponseEntity<MovieResponseDto> addMovie(@RequestBody MovieRequestDto request){
        return new ResponseEntity<>(movieService.addMovie(request), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<MovieResponseDto> getMovieById(@PathVariable int id){
        return new ResponseEntity<>(movieService.getMovieById(id),HttpStatus.OK);
    }

    @GetMapping("/home")
    public ResponseEntity<String> welcome(){
        return new ResponseEntity<>(movieService.getWelcome(), HttpStatus.OK);
    }

    @GetMapping("/exist/{id}")
    public ResponseEntity<Boolean> doesMovieExist(@PathVariable int id){
        log.info("Entering Movie Controller for Movie Id exist");
        return new ResponseEntity<>(movieService.doesMovieExist(id), HttpStatus.OK);
    }
}
