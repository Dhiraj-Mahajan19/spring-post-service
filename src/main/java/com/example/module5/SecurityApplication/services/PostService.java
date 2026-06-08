package com.example.module5.SecurityApplication.services;

import com.example.module5.SecurityApplication.dtos.PostDTO;

import java.util.List;

public interface PostService {

    List<PostDTO> allPosts();

    PostDTO addNewEntry(PostDTO newEntry);

    PostDTO getSinglePost(Long id);

    PostDTO updateDB(PostDTO updatedEntry, Long id);
}
