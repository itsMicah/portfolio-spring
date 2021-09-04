package com.itsMicah.app.services;

import com.itsMicah.app.domain.Post;
import com.itsMicah.app.domain.Slideshow;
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
    SlideshowService slideshowService;

    @Autowired
    public PostService(PostRepository postRepository, SlideshowService slideshowService) {
        this.postRepository = postRepository;
        this.slideshowService = slideshowService;
    }

    public Post savePost(Post post) {
        if (post.getSlideshowId() != null) {
            Slideshow slideshow = slideshowService.getSlideshow(post.getSlideshowId());
            post.setSlideshow(slideshow);
        }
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
