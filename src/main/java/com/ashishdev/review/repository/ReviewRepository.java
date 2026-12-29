package com.ashishdev.review.repository;

import com.ashishdev.review.entity.ReviewEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ReviewRepository extends JpaRepository<ReviewEntity, Long> {
    List<ReviewEntity> findByQuestionId(Long questionId);

    @Query("SELECT AVG(r.rating) FROM ReviewEntity r WHERE r.questionId = :questionId")
    Double findAverageRatingByQuestionId(@Param("questionId") Long questionId);

}
