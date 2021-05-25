package com.itsMicah.app.services

import com.itsMicah.app.domain.Post
import com.itsMicah.app.repositories.PostRepository
import spock.lang.Specification

class PostServiceSpec extends Specification {
    PostService postService
    Post post

    void setup() {
        postService = new PostService()
        postService.postRepository = Mock(PostRepository)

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
        Optional actual = postService.getPost(post.id)

        then:
        actual.get() == post
        1 * postService.postRepository.findById(_) >> Optional.of(post)
    }

    void 'delete post by id'() {
        when:
        postService.deletePost(post.id)

        then:
        1 * postService.postRepository.deleteById(_)
    }
}
