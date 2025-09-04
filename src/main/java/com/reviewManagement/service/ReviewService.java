package com.reviewManagement.service;

import com.reviewManagement.model.Cursor;
import com.reviewManagement.model.GetAllReviewResponse;
import com.reviewManagement.model.Review;
import com.reviewManagement.repository.ReviewRepository;

import java.util.List;
import java.util.Optional;
import java.util.SortedMap;

public class ReviewService {
    private ReviewRepository reviewRepository;
    public ReviewService(ReviewRepository reviewRepository){
        this.reviewRepository = reviewRepository;
    }
    public Review addReview(int productId, int customerId, String content, int rating){
        Review review = new Review(productId, customerId, content, rating);
        return reviewRepository.save(review);
    }
    public boolean editReview(int reviewId, String content, int rating)
    {
        Optional<Review> review = reviewRepository.findById(reviewId);
        if(review.isPresent()){
            Review obj = review.get();
            obj.setRating(rating);
            obj.setContent(content);
            reviewRepository.save(obj);
            return true;
        }
        return false;
    }
    public boolean deleteReview(int reviewId){
        Optional<Review> review = reviewRepository.findById(reviewId);
        if(review.isPresent()){
            reviewRepository.deleteById(reviewId);
            return true;
        }
        return false;
    }
    public GetAllReviewResponse getReviews(int productId, int offset, int limit){
      List<Review>reviews = reviewRepository.findAllByProductId(productId, PageRequest.of(offset,limit, Sort.by("reviewId")));
        Cursor prevCursor = new Cursor();
        Cursor nextCursor = new Cursor();
      if(reviews.size()< limit){
          nextCursor = null;
      }else{
          int nextOffset = offset+1;
          nextCursor.setOffset(nextOffset);
          nextCursor.setLimit(limit);
      }
      if(offset == 0){
          prevCursor = null;
      }else{
          int prevOffset = offset-1;
          prevCursor.setOffset(prevOffset);
          prevCursor.setLimit(limit);
      }

        GetAllReviewResponse response = new GetAllReviewResponse(reviews,prevCursor,nextCursor);
        return response;
    }
    // previous
    // {offset-limit, limit}
    // next
    //{
    // cta
    // number*limit
    // offset , limit
    // func(offset, limit, productId)
    // List<Review>reviews
    public
}
