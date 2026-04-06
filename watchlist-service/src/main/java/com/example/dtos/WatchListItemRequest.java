package com.example.dtos;

import com.example.models.WatchListItem;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class WatchListItemRequest {
    private Integer userId;
    private Integer movieId;
    private WatchListItem.Status status;
}
