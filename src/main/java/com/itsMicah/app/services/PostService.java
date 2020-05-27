package com.itsMicah.app.services;

import com.itsMicah.app.domain.Post;
import com.itsMicah.app.repositories.PostRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class PostService {

    PostRepository postRepository;

    @Autowired
    public PostService(PostRepository postRepository) {
        this.postRepository = postRepository;
    }

    public Post savePost(Post post) {
        return postRepository.save(post);
    }

    public Optional<Post> getPost(Long id) {
        return postRepository.findById(id);
    }

    public Page<Post> listAllByPage(Pageable pageable) {
        return postRepository.findAll(pageable);
    }

    public Page<Post> searchAllByPage(Pageable pageable, List<String> tags) {
        return postRepository.searchPostsByTags(pageable, tags);
    }

    public void deletePost(Long id) {
        postRepository.deleteById(id);
    }

}
