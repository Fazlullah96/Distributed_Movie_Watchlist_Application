package com.example.controller;

import com.example.dtos.WatchListItemRequest;
import com.example.dtos.WatchListItemResponse;
import com.example.service.WatchListService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/watchlist")
@RequiredArgsConstructor
@Slf4j
public class WatchListController {
    private final WatchListService watchListService;

    @GetMapping("/home")
    public ResponseEntity<String> getHome(){
        return new ResponseEntity<>(watchListService.getHome(), HttpStatus.OK);
    }

    @PostMapping("/add")
    public ResponseEntity<WatchListItemResponse> addWatchListItem(@RequestBody WatchListItemRequest request){
        log.info("Currently in AddWatchListItem");
        return new ResponseEntity<>(watchListService.addWatchListItem(request), HttpStatus.CREATED);
    }
}
