package com.itsMicah.app.controllers;

import com.itsMicah.app.exceptions.PostNotFoundException;
import com.itsMicah.app.domain.Post;
import com.itsMicah.app.domain.Tag;
import com.itsMicah.app.exceptions.TagNotFoundException;
import com.itsMicah.app.services.PostService;
import com.itsMicah.app.services.PostTagService;
import com.itsMicah.app.services.TagService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/tag")
public class TagController {

    Logger logger = LoggerFactory.getLogger(TagController.class);

    private TagService tagService;
    private PostService postService;
    private PostTagService postTagService;

    public TagController(TagService tagService, PostService postService, PostTagService postTagService) {
        this.tagService = tagService;
        this.postService = postService;
        this.postTagService = postTagService;
    }

    @PostMapping("/post/{postId}")
    public void associatePostTag(@PathVariable Long postId, @Valid @RequestBody List<String> tags) {
        logger.info("Associating tags to post");
        Optional<Post> post = this.postService.getPost(postId);
        if (post == null) {
            throw new PostNotFoundException(postId);
        }

        for (String tagName : tags) {
            associatePostTag(postId, tagName);
        }
    }

    private void associatePostTag(Long postId, String tagName) {
        Tag tag;
        tag = tagService.findTagByName( tagName );
        if (tag == null) {
            tag = new Tag(tagName);
            tag = tagService.saveTag(tag);
        }
        logger.info("Associate Tag (" + tagName + ") to post (" + postId + ")");
        postTagService.savePostTag(postId, tag.getId());
    }

    @DeleteMapping("/post/{postId}")
    public void dissociatePostTag(@PathVariable Long postId, @Valid @RequestBody List<String> tags) {
        Post post = this.postService.getPost(postId).orElseThrow(() -> new PostNotFoundException(postId));
        for (String tagName : tags) {
            dissociatePostTag(postId, tagName);
        }
    }

    private void dissociatePostTag(Long postId, String tagName) {
        Tag tag;
        tag = tagService.findTagByName( tagName );
        Long tagId = tag.getId();
        postTagService.removePostTag(postId, tagId);
        logger.info("Dissociate Tag (" + tagName + ") to post (" + postId + ")");
        tagService.autoCleanUpTag(tag);
    }

    @GetMapping("/{tagId}")
    public Tag getTag(@PathVariable Long tagId) {
        logger.info("Get Tag (" + tagId + ")");
        return this.tagService.getTag(tagId).orElseThrow(() -> new TagNotFoundException(tagId));
    }


    @PutMapping("/{tagId}")
    public void editTag(@PathVariable Long tagId, @Valid @RequestBody Tag editedTag) {
        Tag tag = this.tagService.getTag(tagId).orElseThrow(() -> new TagNotFoundException(tagId));
        logger.info("Editing Tag name from (" + tag.getName() + ") to (" + editedTag.getName() + ")");
        tag.setName(editedTag.getName());
        tagService.saveTag(tag);
    }

}
