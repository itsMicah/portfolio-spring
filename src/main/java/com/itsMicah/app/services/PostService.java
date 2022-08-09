package com.itsMicah.app.services;

import com.itsMicah.app.domain.Post;
import com.itsMicah.app.domain.Slideshow;
import com.itsMicah.app.exceptions.PostNotFoundException;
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

    public PostService() {}

    @Autowired
    public PostService(PostRepository postRepository, SlideshowService slideshowService) {
        this.postRepository = postRepository;
        this.slideshowService = slideshowService;
    }

    public Post savePost(Post post) {
        return postRepository.save(post);
    }

    public Post getPost(Long id) {
        Optional<Post> postOptional = postRepository.findById(id);

        if (! postOptional.isPresent()) {
            throw new PostNotFoundException(id);
        }

        Post post = postOptional.get();

        if (post.getSlideshowId() != null) {
            Slideshow slideshow = slideshowService.getSlideshow(post.getSlideshowId());
            post.setSlideshow(slideshow);
        }

        return post;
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
