package com.project.fitness.dto;

import com.project.fitness.model.ActivityType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Map;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ActivityRequest {
        private String useId;


        private Map<String,Object> additionalMetrics;

        private ActivityType activityType;

        private Integer duration;

        private Integer caloriesBurned;

        private LocalDateTime startTime;


    }
