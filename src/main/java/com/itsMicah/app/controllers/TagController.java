package com.itsMicah.app.controllers;

import com.itsMicah.app.domain.File;
import com.itsMicah.app.exceptions.FileNotFoundException;
import com.itsMicah.app.exceptions.PostNotFoundException;
import com.itsMicah.app.domain.Post;
import com.itsMicah.app.domain.Tag;
import com.itsMicah.app.exceptions.TagNotFoundException;
import com.itsMicah.app.services.FileService;
import com.itsMicah.app.services.PostService;
import com.itsMicah.app.services.TagService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/tag")
public class TagController {

    Logger logger = LoggerFactory.getLogger(TagController.class);

    public FileService fileService;
    public TagService tagService;
    public PostService postService;

    public TagController() { }

    @Autowired
    public TagController(TagService tagService, PostService postService, FileService fileService) {
        this.fileService = fileService;
        this.tagService = tagService;
        this.postService = postService;
    }

    @PostMapping("/post/{postId}")
    public void associatePostTag(@PathVariable Long postId, @Valid @RequestBody List<String> tags) {
        logger.info("Associating tags to post");
        Optional<Post> post = this.postService.getPost(postId);
        if (! post.isPresent()) {
            throw new PostNotFoundException(postId);
        }

        for (String tagName : tags) {
            tagService.associatePostTag(postId, tagName.toLowerCase().trim());
        }
    }

    @DeleteMapping("/post/{postId}")
    public void dissociatePostTag(@PathVariable Long postId, @Valid @RequestBody List<String> tags) {
        Optional<Post> post = this.postService.getPost(postId);
        if (! post.isPresent()) {
            throw new PostNotFoundException(postId);
        }
        for (String tagName : tags) {
            tagService.dissociatePostTag(postId, tagName.toLowerCase().trim());
        }
    }

    @PostMapping("/file/{fileId}")
    public void associateFileTag(@PathVariable Long fileId, @Valid @RequestBody List<String> tags) {
        logger.info("Associating tags to file");
        Optional<File> file = this.fileService.getFile(fileId);
        if (! file.isPresent()) {
            throw new FileNotFoundException(fileId);
        }

        for (String tagName : tags) {
            tagService.associateFileTag(fileId, tagName.toLowerCase().trim());
        }
    }

    @DeleteMapping("/file/{fileId}")
    public void dissociateFileTag(@PathVariable Long fileId, @Valid @RequestBody List<String> tags) {
        Optional<File> file = this.fileService.getFile(fileId);
        if (! file.isPresent()) {
            throw new FileNotFoundException(fileId);
        }
        for (String tagName : tags) {
            tagService.dissociateFileTag(fileId, tagName.toLowerCase().trim());
        }
    }

    @GetMapping("/{tagId}")
    public Tag getTag(@PathVariable Long tagId) {
        logger.info("Get Tag (" + tagId + ")");
        Optional<Tag> tag = this.tagService.getTag(tagId);
        if (! tag.isPresent()) {
            throw new TagNotFoundException(tagId);
        }
        return tag.get();
    }

    @PutMapping("/{tagId}")
    public void editTag(@PathVariable Long tagId, @Valid @RequestBody Tag editedTag) {
        Tag tag = this.tagService.getTag(tagId).orElseThrow(() -> new TagNotFoundException(tagId));
        logger.info("Editing Tag name from (" + tag.getName() + ") to (" + editedTag.getName() + ")");
        tag.setName(editedTag.getName());
        tagService.saveTag(tag);
    }

    @GetMapping(params = { "page", "size" })
    public Page<Tag> getAllTags(@RequestParam(name = "page", defaultValue = "0", required = false) int page,
                                  @RequestParam(name = "size", defaultValue = "10", required = false) int size, UriComponentsBuilder uriBuilder,
                                  HttpServletResponse response) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Order.desc("createdAt")));
        return tagService.listAllByPage(pageable);
    }
}
