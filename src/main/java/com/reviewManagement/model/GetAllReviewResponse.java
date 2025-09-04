package com.reviewManagement.model;

import java.util.List;

public class GetAllReviewResponse
{
    List<Review>allReviews;
    Cursor prevCursor;
    Cursor nextCursor;
    public GetAllReviewResponse(List<Review>allReviews, Cursor prevCursor, Cursor nextCursor){
        this.allReviews = allReviews;
        this.prevCursor = prevCursor;
        this.nextCursor = nextCursor;
    }
}
