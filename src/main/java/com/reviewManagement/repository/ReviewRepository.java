package com.reviewManagement.repository;

import com.reviewManagement.model.Review;

import java.beans.JavaBean;

public interface ReviewRepository extends JpaRepository<Review , Integer>{}

