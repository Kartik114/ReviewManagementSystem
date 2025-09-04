package com.reviewManagement.controller;

import com.reviewManagement.model.Cursor;
import com.reviewManagement.model.GetAllReviewResponse;
import com.reviewManagement.model.Review;
import com.reviewManagement.service.ReviewService;

import java.util.List;

@RestController
public class ReviewController{

    public ReviewService reviewService;

    public ReviewService(ReviewService reviewService){
        this.reviewService = reviewService;
    }
    @PostMapping({"/review"})
    public Review addReview(@pathVariable int productId,@RequestParam int customerId,@RequestParam String content,@RequestParam int rating){
        return reviewService.addReview(productId,customerId,content,rating);
    }

    @PutMapping({"/review/{reviewId}"})
    public boolean editReview(@pathVariable int reviewId,@RequestParam String content,@RequestParam int rating){
        return reviewService.editReview(reviewId,content,rating);
    }

    @DeleteMapping({"/review/{reviewId}"})
    public boolean deleteReview(@pathVariable int reviewId){
        return reviewService.deleteReview(reviewId);
    }

    @GetMapping({"/review/{productId}"})
    public GetAllReviewResponse getAllReviewResponse(@pathVariable int productId,@RequestParam int limit,@RequestParam int  offset){
        return reviewService.getReviews(productId,offset,limit);
    }


}