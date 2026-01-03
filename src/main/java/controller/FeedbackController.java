package com.ecommerce.swiftbuy.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class FeedbackController {

    @GetMapping("/feedback")
    public String feedbackPage() {
        return "feedback"; // Show feedback form
    }

    @PostMapping("/feedback/submit")
    public String submitFeedback(@RequestParam String message) {
        // Here you can save the feedback to DB if you want
        System.out.println("Feedback received: " + message);

        // Redirect to dashboard after submitting feedback
        return "redirect:/dashboard";
    }
}
