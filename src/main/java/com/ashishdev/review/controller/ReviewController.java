package com.ashishdev.review.controller;


import com.ashishdev.review.dto.ReviewRequestDTO;
import com.ashishdev.review.dto.ReviewResponseDTO;
import com.ashishdev.review.service.ReviewService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/api/v1/review")
public class ReviewController {

    private final ReviewService reviewService;

    public ReviewController(ReviewService reviewService){
        this.reviewService = reviewService;
    }

    @PostMapping("/addreview")
    public ResponseEntity<ReviewResponseDTO> addReview(@RequestBody ReviewRequestDTO reviewRequestDTO){
        return reviewService.addReview(reviewRequestDTO);
    }

    @GetMapping("/getallreviews")
    public ResponseEntity<List<ReviewResponseDTO>> getAllReview(){
        return reviewService.getAllReview();
    }

    @GetMapping("/getreview/{id}")
    public ResponseEntity<ReviewResponseDTO> getReview(@PathVariable Long id){
        return reviewService.getReview(id);
    }

    @GetMapping("/getreviewbyQuestion/{questionId}")
    public ResponseEntity<List<ReviewResponseDTO>> getReviewByQuestionId(@PathVariable Long questionId){
        return reviewService.getReviewByQuestionId(questionId);
    }

    @PatchMapping("/updatereview/{id}")
    public ResponseEntity<ReviewResponseDTO> updateReview(@RequestBody ReviewRequestDTO reviewRequestDTO, @PathVariable Long id){
        return reviewService.updateReview(reviewRequestDTO, id);
    }

    @DeleteMapping("/deletereview/{id}")
    public ResponseEntity<String> deleteReview(@PathVariable Long id) {
        return reviewService.deleteReview(id);
    }

    @GetMapping("/averagerating/{questionId}")
    public ResponseEntity<Double> getAverageRating(@PathVariable Long questionId) {

        return reviewService.getAverageRating(questionId);
    }
}
