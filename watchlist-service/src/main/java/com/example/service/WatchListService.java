package com.example.service;

import com.example.dtos.WatchListItemRequest;
import com.example.dtos.WatchListItemResponse;
import com.example.exception.MovieIdNotFoundException;
import com.example.exception.UserNotFoundException;
import com.example.models.User;
import com.example.models.WatchListItem;
import com.example.repo.UserRepo;
import com.example.repo.WatchListItemRepo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.NonNull;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.reactive.function.client.WebClient;

@Service
@RequiredArgsConstructor
@Slf4j
public class WatchListService {
    private final WatchListItemRepo watchListRepo;
    private final UserRepo userRepo;
    private final WebClient.Builder webclientBuilder;

    public String getHome(){
        String value = webclientBuilder
                .build()
                .get()
                .uri("http://movie-service/api/movie/home")
                .retrieve()
                .bodyToMono(String.class)
                .block();
        return value;
    }

    @Transactional
    public WatchListItemResponse addWatchListItem(@NonNull WatchListItemRequest request){
        log.info("Entering AddWatchListItem");
        User user = userRepo.findById(request.getUserId()).orElseThrow(() -> new UserNotFoundException("User not found for Id : " + request.getUserId()));
        log.info("Found user");
        log.info("Enter webclient");
        Boolean isMovieIdAvailable = webclientBuilder.build()
                .get()
                .uri("http://movie-service/api/movie/exist/{id}", request.getMovieId())
                .retrieve()
                .bodyToMono(Boolean.class)
                .block();
        log.info("Found inMovieIdAvailable");
        if(Boolean.FALSE.equals(isMovieIdAvailable)){
            throw new MovieIdNotFoundException("Movie Id : " + request.getMovieId() + " Not Found");
        }
        log.info("Building WatchListItem");
        WatchListItem watchListItem = WatchListItem
                .builder()
                .user(user)
                .movieId(request.getMovieId())
                .status(request.getStatus())
                .build();
        log.info("Saving WatchListItem in DB");
        WatchListItem savedWatchListItem = watchListRepo.save(watchListItem);
        log.info("Saved WatchListItem in DB");
        log.info("Returning WatchListItemResponse");
        return WatchListItemResponse
                .builder()
                .id(savedWatchListItem.getId())
                .userId(savedWatchListItem.getUser().getId())
                .movieId(savedWatchListItem.getMovieId())
                .status(savedWatchListItem.getStatus())
                .createdAt(savedWatchListItem.getAddedAt())
                .build();
    }
}
