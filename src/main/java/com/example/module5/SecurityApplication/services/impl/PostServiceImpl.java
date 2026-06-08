package com.example.module5.SecurityApplication.services.impl;

import com.example.module5.SecurityApplication.dtos.PostDTO;
import com.example.module5.SecurityApplication.entities.PostEntity;
import com.example.module5.SecurityApplication.exceptions.ResourceNotFoundException;
import com.example.module5.SecurityApplication.repositories.PostRepository;
import com.example.module5.SecurityApplication.services.PostService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PostServiceImpl implements PostService {

    private final PostRepository postRepository;
    private final ModelMapper mapper;

    @Override
    public List<PostDTO> allPosts() {
        List<PostEntity> required = postRepository.findAll();
        return required.stream()
                .map(entity -> mapper.map(entity, PostDTO.class))
                .toList();
    }

    @Override
    public PostDTO addNewEntry(PostDTO newEntry) {
        PostEntity newEntryEntity = mapper.map(newEntry, PostEntity.class);
        PostEntity returnedValue = postRepository.save(newEntryEntity);
        return mapper.map(returnedValue, PostDTO.class);
    }

    @Override
    public PostDTO getSinglePost(Long id) {
        PostEntity requiredEntity = postRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Post not found with id: " + id));
        return mapper.map(requiredEntity, PostDTO.class);
    }

    @Override
    public PostDTO updateDB(PostDTO updatedEntry, Long id) {
        PostEntity elementToUpdate = postRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Post was not found with id: " + id));
        updatedEntry.setId(id);
        mapper.map(updatedEntry, elementToUpdate);
        PostEntity required = postRepository.save(elementToUpdate);
        return mapper.map(required, PostDTO.class);
    }


}
