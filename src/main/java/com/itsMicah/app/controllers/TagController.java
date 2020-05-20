package com.itsMicah.app.controllers;

import com.itsMicah.app.PostNotFoundException;
import com.itsMicah.app.domain.Post;
import com.itsMicah.app.domain.PostTag;
import com.itsMicah.app.domain.Tag;
import com.itsMicah.app.exceptions.NotFoundException;
import com.itsMicah.app.services.PostService;
import com.itsMicah.app.services.PostTagService;
import com.itsMicah.app.services.TagService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/tag")
public class TagController {

    Logger logger = LoggerFactory.getLogger(PostController.class);

    private TagService tagService;
    private PostService postService;
    private PostTagService postTagService;

    public TagController(TagService tagService, PostService postService, PostTagService postTagService) {
        this.tagService = tagService;
        this.postService = postService;
        this.postTagService = postTagService;
    }

    @PostMapping("/post/{postId}")
    public void associatePostTag(@PathVariable long postId, @Valid @RequestBody List<String> tags) {
        Post post = this.postService.getPost(postId);
        if (post == null) {
            throw new PostNotFoundException(postId);
        }

        for (String tagName : tags) {
            associatePostTag(postId, tagName);
        }
    }

    private void associatePostTag(long postId, String tagName) {
        Tag tag;
        tag = tagService.findTagByName( tagName );
        if (tag == null) {
            tag = new Tag(tagName);
            tag = tagService.saveTag(tag);
        }
        postTagService.savePostTag(postId, tag.getId());
    }

}
