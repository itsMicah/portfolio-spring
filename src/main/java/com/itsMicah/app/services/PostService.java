package com.itsMicah.app.services;

import com.itsMicah.app.PostNotFoundException;
import com.itsMicah.app.domain.Post;
import com.itsMicah.app.repositories.PostRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class PostService {

    @Autowired
    PostRepository postRepository;

    public Post savePost(Post post) {
        return postRepository.save(post);
    }

    public Post getPost(long id) {
        return postRepository.findById(id);
    }

    public Page<Post> listAllByPage(Pageable pageable) { return postRepository.findAll(pageable); }

    public void deletePost(Long id) { postRepository.deleteById(id); }
}
