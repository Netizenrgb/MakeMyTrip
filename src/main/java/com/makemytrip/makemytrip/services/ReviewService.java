package com.makemytrip.makemytrip.services;

import com.makemytrip.makemytrip.models.Review;
import com.makemytrip.makemytrip.repositories.ReviewRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ReviewService {

    @Autowired
    private ReviewRepository reviewRepository;

    // -------- ADD REVIEW --------
    public Review addReview(
            String userId,
            String serviceType,
            String serviceId,
            int rating,
            String comment
    ) {
        if (rating < 1 || rating > 5) {
            throw new RuntimeException("Rating must be between 1 and 5");
        }

        Review review = new Review();
        review.setUserId(userId);
        review.setServiceType(serviceType);
        review.setServiceId(serviceId);
        review.setRating(rating);
        review.setComment(comment);

        return reviewRepository.save(review);
    }

    // -------- GET REVIEWS --------
    public List<Review> getReviews(String serviceType, String serviceId) {
        return reviewRepository.findByServiceTypeAndServiceId(serviceType, serviceId);
    }

    public Review flagReview(String reviewId) {

        Review review = reviewRepository.findById(reviewId)
                .orElseThrow(() -> new RuntimeException("Review not found"));

        review.setFlagged(true);

        return reviewRepository.save(review);
    }

    public Review addPhotos(String reviewId, List<String> photoUrls) {
        Review review = reviewRepository.findById(reviewId)
                .orElseThrow(() -> new RuntimeException("Review not found"));

        review.getPhotoUrls().addAll(photoUrls);
        return reviewRepository.save(review);
    }


    public Review markHelpful(String reviewId) {
        Review review = reviewRepository.findById(reviewId)
                .orElseThrow(() -> new RuntimeException("Review not found"));

        review.setHelpfulCount(review.getHelpfulCount() + 1);
        return reviewRepository.save(review);
    }

    public Review replyToReview(String reviewId, String reply) {
        Review review = reviewRepository.findById(reviewId)
                .orElseThrow(() -> new RuntimeException("Review not found"));

        review.setReply(reply);
        review.setRepliedAt(LocalDateTime.now().toString());

        return reviewRepository.save(review);
    }



    // -------- SORT BY MOST HELPFUL --------
    public List<Review> getMostHelpfulReviews(String serviceType, String serviceId) {
        return reviewRepository
                .findByServiceTypeAndServiceIdOrderByHelpfulCountDesc(serviceType, serviceId);
    }
}
