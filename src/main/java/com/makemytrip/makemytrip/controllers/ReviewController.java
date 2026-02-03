package com.makemytrip.makemytrip.controllers;

import com.makemytrip.makemytrip.models.Review;
import com.makemytrip.makemytrip.services.ReviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/reviews")
@CrossOrigin(origins = "*")
public class ReviewController {

    @Autowired
    private ReviewService reviewService;

    // -------- ADD REVIEW --------
    @PostMapping("/add")
    public ResponseEntity<Review> addReview(
            @RequestParam String userId,
            @RequestParam String serviceType,
            @RequestParam String serviceId,
            @RequestParam int rating,
            @RequestParam String comment
    ) {
        return ResponseEntity.ok(
                reviewService.addReview(userId, serviceType, serviceId, rating, comment)
        );
    }

    @PostMapping("/flag/{reviewId}")
    public ResponseEntity<Review> flagReview(@PathVariable String reviewId) {
        Review review = reviewService.flagReview(reviewId);
        return ResponseEntity.ok(review);
    }


    // -------- GET REVIEWS --------
    @GetMapping("/list")
    public ResponseEntity<List<Review>> getReviews(
            @RequestParam String serviceType,
            @RequestParam String serviceId
    ) {
        return ResponseEntity.ok(
                reviewService.getReviews(serviceType, serviceId)
        );
    }

    @PostMapping("/reply/{reviewId}")
    public ResponseEntity<Review> reply(
            @PathVariable String reviewId,
            @RequestParam String reply) {

        return ResponseEntity.ok(
                reviewService.replyToReview(reviewId, reply)
        );
    }


    @PostMapping("/photos/{reviewId}")
    public ResponseEntity<Review> addPhotos(
            @PathVariable String reviewId,
            @RequestBody List<String> photoUrls) {

        return ResponseEntity.ok(
                reviewService.addPhotos(reviewId, photoUrls)
        );
    }


    @PostMapping("/helpful/{reviewId}")
    public ResponseEntity<Review> markHelpful(@PathVariable String reviewId) {
        return ResponseEntity.ok(reviewService.markHelpful(reviewId));
    }


    // -------- MOST HELPFUL --------
    @GetMapping("/most-helpful")
    public ResponseEntity<List<Review>> mostHelpful(
            @RequestParam String serviceType,
            @RequestParam String serviceId
    ) {
        return ResponseEntity.ok(
                reviewService.getMostHelpfulReviews(serviceType, serviceId)
        );
    }
}
