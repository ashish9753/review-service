package com.ashishdev.review.service;

import com.ashishdev.review.dto.ReviewRequestDTO;
import com.ashishdev.review.dto.ReviewResponseDTO;
import com.ashishdev.review.entity.ReviewEntity;
import com.ashishdev.review.repository.ReviewRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ReviewService {

    private final ReviewRepository reviewRepository;

    public ReviewService(ReviewRepository reviewRepository){
        this.reviewRepository = reviewRepository;
    }

    public ResponseEntity<ReviewResponseDTO> addReview(ReviewRequestDTO reviewRequestDTO){
        ReviewEntity reviewEntity = new ReviewEntity();

        reviewEntity.setUserId(reviewRequestDTO.getUserId());
        reviewEntity.setRating(reviewRequestDTO.getRating());
        reviewEntity.setQuestionId(reviewRequestDTO.getQuestionId());
        reviewEntity.setComment(reviewRequestDTO.getComment());


        ReviewEntity saved = reviewRepository.save(reviewEntity);

        ReviewResponseDTO responseDTO = new ReviewResponseDTO();

        responseDTO.setUserId(saved.getUserId());
        responseDTO.setRating(saved.getRating());
        responseDTO.setQuestionId(saved.getQuestionId());
        responseDTO.setId(saved.getId());
        responseDTO.setCreatedAt(saved.getCreatedAt());
        responseDTO.setComment(saved.getComment());

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(responseDTO);
    }

    public ResponseEntity<List<ReviewResponseDTO>> getAllReview(){
        List<ReviewEntity> reviewEntities = reviewRepository.findAll();

        List<ReviewResponseDTO> responseDTOS = new ArrayList<>();

        for(ReviewEntity r : reviewEntities){
            ReviewResponseDTO dto = new ReviewResponseDTO();

            dto.setUserId(r.getUserId());
            dto.setRating(r.getRating());
            dto.setQuestionId(r.getQuestionId());
            dto.setId(r.getId());
            dto.setCreatedAt(r.getCreatedAt());
            dto.setComment(r.getComment());

            responseDTOS.add(dto);
        }

        return ResponseEntity.status(HttpStatus.OK)
                .body(responseDTOS);
    }

    public ResponseEntity<ReviewResponseDTO> getReview(Long id){
        Optional<ReviewEntity> reviewEntity = reviewRepository.findById(id);

        if(reviewEntity.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .build();
        }

        ReviewEntity reviewEntity1 = reviewEntity.get();

        ReviewResponseDTO responseDTO = new ReviewResponseDTO();

        responseDTO.setUserId(reviewEntity1.getUserId());
        responseDTO.setRating(reviewEntity1.getRating());
        responseDTO.setQuestionId(reviewEntity1.getQuestionId());
        responseDTO.setId(reviewEntity1.getId());
        responseDTO.setCreatedAt(reviewEntity1.getCreatedAt());
        responseDTO.setComment(reviewEntity1.getComment());

        return ResponseEntity.status(HttpStatus.OK)
                .body(responseDTO);

    }

    public ResponseEntity<List<ReviewResponseDTO>> getReviewByQuestionId(Long questionId){
        List<ReviewEntity> reviewEntity = reviewRepository.findByQuestionId(questionId);

        List<ReviewResponseDTO> responseDTOS = new ArrayList<>();

        for(ReviewEntity r: reviewEntity){
            ReviewResponseDTO reviewEntity1 = new ReviewResponseDTO();

            reviewEntity1.setId(r.getId());
            reviewEntity1.setCreatedAt(r.getCreatedAt());
            reviewEntity1.setUserId(r.getUserId());
            reviewEntity1.setRating(r.getRating());
            reviewEntity1.setQuestionId(r.getQuestionId());
            reviewEntity1.setComment(r.getComment());

            responseDTOS.add(reviewEntity1);
        }

        return ResponseEntity.status(HttpStatus.OK)
                .body(responseDTOS);
    }

    public ResponseEntity<ReviewResponseDTO> updateReview(ReviewRequestDTO requestDTO, Long id) {

        Optional<ReviewEntity> reviewOptional = reviewRepository.findById(id);

        if (reviewOptional.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        ReviewEntity review = reviewOptional.get();

        if (requestDTO.getRating() != null) {
            review.setRating(requestDTO.getRating());
        }

        if (requestDTO.getComment() != null) {
            review.setComment(requestDTO.getComment());
        }

        ReviewEntity saved = reviewRepository.save(review);

        ReviewResponseDTO responseDTO = new ReviewResponseDTO();

        responseDTO.setId(saved.getId());
        responseDTO.setUserId(saved.getUserId());
        responseDTO.setQuestionId(saved.getQuestionId());
        responseDTO.setRating(saved.getRating());
        responseDTO.setComment(saved.getComment());
        responseDTO.setCreatedAt(saved.getCreatedAt());

        return ResponseEntity.ok(responseDTO);
    }

    public ResponseEntity<String> deleteReview(Long id) {

        Optional<ReviewEntity> review = reviewRepository.findById(id);

        if (review.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Review not found");
        }

        reviewRepository.delete(review.get());

        return ResponseEntity.ok("Review deleted successfully");
    }

    public ResponseEntity<Double> getAverageRating(Long questionId) {
        Double average = reviewRepository.findAverageRatingByQuestionId(questionId);

        return ResponseEntity.ok(average != null ? average : 0.0);
    }
}
