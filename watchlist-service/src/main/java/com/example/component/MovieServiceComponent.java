package com.example.component;

import com.example.exception.MovieServiceUnavailableException;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import io.github.resilience4j.timelimiter.annotation.TimeLimiter;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.concurrent.CompletableFuture;

@Component
@RequiredArgsConstructor
@Slf4j
public class MovieServiceComponent {
    private final WebClient.Builder webClientBuilder;

    @CircuitBreaker(name = "watchlist", fallbackMethod = "fallBackIsMovieIdAvailable")
    @Retry(name = "watchlist")
    @TimeLimiter(name = "watchlist")
    public CompletableFuture<Boolean> isMovieIdAvailable(int id){
        return CompletableFuture.supplyAsync(() -> webClientBuilder.build()
                .get()
                .uri("http://movie-service/api/movie/exist/{id}", id)
                .retrieve()
                .bodyToMono(Boolean.class)
                .block());
    }

    public CompletableFuture<Boolean> fallBackIsMovieIdAvailable(int id, Exception ex){
        log.error("Movie service is Down or Timeout for MovieId {}", id);
        throw new MovieServiceUnavailableException("Movie Service is Down or TimedOut Try again later sometimes");
    }
}
