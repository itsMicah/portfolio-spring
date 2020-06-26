package com.itsMicah.app.controllers

import com.itsMicah.app.controllers.TagController
import com.itsMicah.app.domain.Post
import com.itsMicah.app.domain.PostTag
import com.itsMicah.app.domain.Tag
import com.itsMicah.app.exceptions.PostNotFoundException
import com.itsMicah.app.exceptions.TagNotFoundException
import com.itsMicah.app.repositories.PostTagRepository
import com.itsMicah.app.repositories.TagRepository
import com.itsMicah.app.services.PostService
import com.itsMicah.app.services.TagService
import spock.lang.Specification

class TagControllerSpec extends Specification {

    def tagController

    def tagService
    def postService
    def tagRepository
    def postTagRepository

    Tag tag
    Post post
    Long id
    List<String> tags = ["micah", "new", "music", "series"];

    def setup() {
        tagController = new TagController()
        tagService = Mock(TagService)
        postService = Mock(PostService)
        tagController.tagService = tagService
        tagController.postService = postService

        tag = new Tag("Test Tag")
        post = new Post("Title", "test post", "subtitle is here")
        id = 100
    }

    void "verify ability to associate a tag to a post"() {
        when:
            tagController.associatePostTag(id, tags)

        then:
        1 * tagController.postService.getPost(_) >> Optional.of(post)
        4 * tagController.tagService.associatePostTag(*_)
    }

    void "verify PostNotFoundException is thrown when post not found"() {
        when:
        tagController.associatePostTag(id, tags)

        then:
        1 * tagController.postService.getPost(_) >> { throw new PostNotFoundException(id) }
        thrown PostNotFoundException
        0 * tagController.tagService.associatePostTag(*_)
    }

    void "verify ability to dissociate a tag from a post"() {
        when:
        tagController.dissociatePostTag(id, tags)

        then:
        1 * tagController.postService.getPost(_) >> Optional.of(post)
        4 * tagController.tagService.dissociatePostTag(*_)
    }

    void "dissociate verify PostNotFoundException is thrown when post not found"() {
        when:
        tagController.dissociatePostTag(id, tags)

        then:
        1 * tagController.postService.getPost(_) >> { throw new PostNotFoundException(id) }
        thrown PostNotFoundException
        0 * tagController.tagService.dissociatePostTag(*_)
    }

    void "get existing tag by id"() {
        when: tagController.getTag(id)

        then:
        1 * tagController.tagService.getTag(_) >> Optional.of(tag)
    }

    void "get non-existing tag by id"() {
        given:
        Optional<Tag> emptyTag = Optional.empty();

        when: tagController.getTag(id)

        then:
        1 * tagController.tagService.getTag(_) >> emptyTag
        thrown(TagNotFoundException)
    }
}