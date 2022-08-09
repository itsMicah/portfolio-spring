package com.itsMicah.app.services

import com.itsMicah.app.domain.Post
import com.itsMicah.app.domain.Slideshow
import com.itsMicah.app.exceptions.PostNotFoundException
import com.itsMicah.app.repositories.PostRepository
import com.itsMicah.app.services.SlideshowService
import spock.lang.Specification

class PostServiceSpec extends Specification {
    PostService postService
    Post post

    void setup() {
        postService = new PostService()
        postService.postRepository = Mock(PostRepository)
        postService.slideshowService = Mock(SlideshowService)

        post = new Post()
        post.id = 1
        post.title = 'test title'
        post.body = 'testing the body'
    }

    void 'save a post'() {
        when:
        Post actual = postService.savePost(post)

        then:
        actual == post
        1 * postService.postRepository.save(_) >> post
    }

    void 'get post by id'() {
        when:
        Post actual = postService.getPost(post.id)

        then:
        actual == post
        1 * postService.postRepository.findById(_) >> Optional.of(post)
    }

    void 'get post by id with slideshow'() {
        given:
        Long slideshowId = 1;
        post.setSlideshowId(slideshowId);
        Post expectedPost = post;
        expectedPost.slideshow = new Slideshow();

        when:
        Post actual = postService.getPost(post.id)

        then:
        actual == expectedPost
        1 * postService.postRepository.findById(_) >> Optional.of(post)
        1 * postService.slideshowService.getSlideshow(_) >> expectedPost.slideshow;
    }

    void 'get non existent post by id'() {
        given:
        Optional<Post> emptyPost = Optional.empty()

        when:
        Optional actual = postService.getPost(post.id)

        then:
        1 * postService.postRepository.findById(_) >> emptyPost
        thrown(PostNotFoundException);
    }

    void 'delete post by id'() {
        when:
        postService.deletePost(post.id)

        then:
        1 * postService.postRepository.deleteById(_)
    }
}
