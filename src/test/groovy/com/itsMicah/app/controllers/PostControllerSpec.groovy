package com.itsMicah.app.controllers

import com.itsMicah.app.controllers.TagController
import com.itsMicah.app.domain.Post
import com.itsMicah.app.domain.Tag
import com.itsMicah.app.exceptions.PostNotFoundException
import com.itsMicah.app.exceptions.TagNotFoundException
import com.itsMicah.app.services.PostService
import com.itsMicah.app.services.TagService
import org.springframework.data.domain.Page
import spock.lang.Specification

class PostControllerSpec extends Specification {

    def postController

    def tagService
    def postService

    Post post = new Post("Title", "test post", "subtitle is here")
    Long id = 100
    List<String> tags = ["micah", "new", "music", "series"];

    def setup() {
        postController = new PostController()
        postService = Mock(PostService)
        tagService = Mock(TagService)
        postController.postService = postService
        postController.tagService = tagService
    }

    void "create post with tags"() {
        given:
        post.setLabelTags(tags)

        when:
        postController.createPost(post)

        then:
        1 * postController.postService.savePost(_) >> post
        1 * postController.tagService.updatePostTags(*_)
    }

    void "create post without tags"() {
        when:
        postController.createPost(post)

        then:
        1 * postController.postService.savePost(_) >> post
        0 * postController.tagService.associatePostTag(*_)
    }

    void "get post by id"() {
        when:
        postController.getPost(id)

        then:
        1 * postController.postService.getPost(_) >> Optional.of(post)
        notThrown(PostNotFoundException);
    }

    void "get non-existent post by id"() {
        given:
        Optional<Post> emptyPost = Optional.empty()

        when:
        postController.getPost(id)

        then:
        1 * postController.postService.getPost(_) >> emptyPost
        thrown(PostNotFoundException);
    }

    void "edit post by id"() {
        when:
        postController.editPost(id, post)

        then:
        1 * postController.postService.getPost(_) >> Optional.of(post)
        notThrown(PostNotFoundException)
        1 * postController.postService.savePost(_)
        1 * postController.tagService.updatePostTags(*_)
    }

    void "edit non-existing post by id"() {
        when:
        postController.editPost(id, post)

        then:
        1 * postController.postService.getPost(_) >> Optional.empty()
        thrown(PostNotFoundException)
        0 * postController.postService.savePost(_)
        0 * postController.tagService.updatePostTags(*_)
    }

    void "get delete post by id"() {
        when:
        postController.deletePost(id)

        then:
        1 * postController.postService.deletePost(_)
    }
}