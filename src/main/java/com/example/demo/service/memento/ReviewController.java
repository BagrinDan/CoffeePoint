package com.example.demo.service.memento;


import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;


@Controller
@RequestMapping("/private/review")  // ← отдельный префикс
public class ReviewController {

    private final ReviewMemService service;

    public ReviewController(ReviewMemService service) {
        this.service = service;
    }

    @GetMapping("/page")
    public String getPage() {
        return "private/coffee_review";
    }

    @PostMapping("/{id}")
    @ResponseBody
    public ResponseEntity<String> create(
            @PathVariable String id,
            @RequestParam String customerName,
            @RequestParam String reviewText,
            @RequestParam(defaultValue = "5") int rating) {
        return ResponseEntity.ok("Draft saved: " + service.createReview(id, customerName, reviewText, rating, "GENERAL"));
    }

    @PostMapping("/{id}/preview")
    @ResponseBody
    public ResponseEntity<String> preview(@PathVariable String id) {
        System.out.println("[PREVIEW]!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!" + service.getReview(id).toString());
        return ResponseEntity.ok("Preview: " + service.getReview(id).toString());
    }

    @PostMapping("/{id}/undo")
    @ResponseBody
    public ResponseEntity<String> undo(@PathVariable String id) {
        System.out.println("[UNDO]!!!!!!!!!!!!!!!!!!!!!!!!!!1" + service.undo(id));
        return ResponseEntity.ok("Undo: " + service.undo(id));
    }

    @PostMapping("/{id}/submit")
    @ResponseBody
    public ResponseEntity<String> submit(@PathVariable String id) {
        return ResponseEntity.ok(service.submit(id));
    }

    @GetMapping("/{id}")
    @ResponseBody
    public ResponseEntity<String> get(@PathVariable String id) {
        return ResponseEntity.ok(service.getReview(id).toString());
    }
}
