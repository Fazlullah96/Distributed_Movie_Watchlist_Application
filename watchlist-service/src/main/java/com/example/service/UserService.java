package com.example.service;

import com.example.dtos.UserRegistrationRequest;
import com.example.dtos.UserResponse;
import com.example.dtos.WatchListItemResponse;
import com.example.exception.UserNotFoundException;
import com.example.models.User;
import com.example.models.WatchListItem;
import com.example.repo.UserRepo;
import com.example.repo.WatchListItemRepo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepo userRepo;
    private final WatchListItemRepo watchListItemRepo;

    @Transactional
    public void registerUser(UserRegistrationRequest request){
        User user = User
                .builder()
                .username(request.getUsername())
                .email(request.getEmail())
                .password(request.getPassword())
                .build();
        userRepo.save(user);
    }

    @Transactional(readOnly = true)
    public UserResponse getUserById(int id){
        User user = userRepo.findById(id).orElseThrow(() -> new UserNotFoundException("User Not Found With Id: " + id));
        List<WatchListItem> watchList = watchListItemRepo.findAllByUserId(user.getId());
        List<WatchListItemResponse> watchListResponse = watchList
                .stream()
                .map(watchListItem -> toWatchListResponse(watchListItem))
                .collect(Collectors.toList());
        log.info("Currently in GetUserById Method");
        return UserResponse
                .builder()
                .id(user.getId())
                .email(user.getEmail())
                .username(user.getUsername())
                .watchList(watchListResponse)
                .createdAt(user.getCreatedAt())
                .build();
    }
    public WatchListItemResponse toWatchListResponse(WatchListItem request){
        return WatchListItemResponse
                .builder()
                .id(request.getId())
                .userId(request.getUser().getId())
                .movieId(request.getMovieId())
                .status(request.getStatus())
                .createdAt(request.getAddedAt())
                .build();
    }
}
