package com.ashishdev.review.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ReviewResponseDTO {
    private Long id;
    private Long userId;
    private Long questionId;
    private Integer rating;
    private String comment;
    private LocalDateTime createdAt;
}
