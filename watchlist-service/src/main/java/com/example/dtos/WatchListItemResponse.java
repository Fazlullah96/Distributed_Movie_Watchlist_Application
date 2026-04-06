package com.example.dtos;

import com.example.models.WatchListItem;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class WatchListItemResponse {
    private Integer id;
    private Integer userId;
    private Integer movieId;
    private WatchListItem.Status status;
    private LocalDateTime createdAt;
}
