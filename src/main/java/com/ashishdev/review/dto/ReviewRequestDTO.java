package com.ashishdev.review.dto;


import lombok.Data;

@Data
public class ReviewRequestDTO {
    private Long userId;
    private Long questionId;
    private Integer rating;
    private String comment;
}
