package com.reviewManagement.model;

import javax.annotation.processing.Generated;

public class Review {
    private Integer productId;
    @Id
    @GeneratedValue(strategy=GenerationType.Identity)
    private Integer reviewId;
    private Integer customerId;
    private String content;
    private Integer rating;

    public Review(int productId, int customerId, String content, int rating){
        this.productId = productId;
        this.customerId=customerId;
        this.content=content;
        this.rating=rating;
    }

    public void setContent(String content){
        this.content = content;
    }
    public void setRating(int rating){
        this.rating = rating;
    }

}
