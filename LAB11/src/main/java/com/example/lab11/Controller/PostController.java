package com.example.lab11.Controller;

import com.example.lab11.Api.ApiResponse;
import com.example.lab11.Model.Post;
import com.example.lab11.Service.PostService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/v1/posts")
@RequiredArgsConstructor
public class PostController {

    private final PostService postService;

    @GetMapping("/get")
    public ResponseEntity<?> getPosts() {
        return ResponseEntity.status(200).body(postService.getPosts());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addPost(@RequestBody @Valid Post post, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        postService.addPost(post);
        return ResponseEntity.status(200).body(new ApiResponse("Post added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updatePost(@PathVariable Integer id, @RequestBody @Valid Post post, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        postService.updatePost(id, post);
        return ResponseEntity.status(200).body(new ApiResponse("Post updated successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deletePost(@PathVariable Integer id) {
        postService.deletePost(id);
        return ResponseEntity.status(200).body(new ApiResponse("Post deleted successfully"));
    }

    @GetMapping("/category/{categoryId}")
    public ResponseEntity<?> getPostsByCategory(@PathVariable Integer categoryId) {
        return ResponseEntity.status(200).body(postService.getPostsByCategory(categoryId));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getPostsByUser(@PathVariable Integer userId) {
        return ResponseEntity.status(200).body(postService.getPostsByUser(userId));
    }

    @GetMapping("/title/{title}")
    public ResponseEntity<?> getPostsByTitle(@PathVariable String title) {
        return ResponseEntity.status(200).body(postService.getPostsByTitle(title));
    }

    @GetMapping("/date/{date}")
    public ResponseEntity<?> getPostsByDate(@PathVariable @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") LocalDateTime date) {
        return ResponseEntity.status(200).body(postService.getPostsByPublishDate(date));
    }

    @GetMapping("/date/range/{start}/{end}")
    public ResponseEntity<?> getPostsBetweenDates(@PathVariable @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") LocalDateTime start,
            @PathVariable @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") LocalDateTime end) {
        return ResponseEntity.status(200).body(postService.getPostsBetweenPublishDate(start, end));
    }

    @GetMapping("/search/{word}")
    public ResponseEntity<?> getPostsByContent(@PathVariable String word) {
        return ResponseEntity.status(200).body(postService.getPostsContain(word));
    }
    @GetMapping("/title/search/{title}")
    public ResponseEntity<?> getPostsByTitleContaining(@PathVariable String title) {
        return ResponseEntity.status(200).body(postService.getPostsByTitleContaining(title));
    }

    @GetMapping("/commented-by/{userId}")
    public ResponseEntity<?> getPostsCommentedByUser(@PathVariable Integer userId) {
        return ResponseEntity.status(200).body(postService.getPostsCommentedByUser(userId));
    }
}
