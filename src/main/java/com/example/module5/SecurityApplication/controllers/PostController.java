package com.example.module5.SecurityApplication.controllers;

import com.example.module5.SecurityApplication.dtos.PostDTO;
import com.example.module5.SecurityApplication.services.PostService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/posts")
public class PostController {

    private final PostService postService;

    public PostController(PostService postService) {
        this.postService = postService;
    }

    @GetMapping
    public List<PostDTO> getAllPosts() {
        return postService.allPosts();
    }

    @GetMapping("/{postId}")
    public PostDTO getPost(@PathVariable Long postId) {
        return postService.getSinglePost(postId);
    }

    @PostMapping
    public PostDTO addNewEntry(@RequestBody PostDTO newEntry) {
        return postService.addNewEntry(newEntry);
    }

    @PutMapping("/{id}")
    public PostDTO updateOneEntry(@PathVariable Long id, @RequestBody PostDTO updatedEntry) {
        return postService.updateDB(updatedEntry, id);
    }



}
