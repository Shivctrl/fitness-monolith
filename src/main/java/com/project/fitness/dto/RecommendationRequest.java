package com.project.fitness.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
public class RecommendationRequest {
    private String userId;

    private String activityId;

    private List<String> improvements;

    private List<String> suggestions;

    private List<String> safety;

}
