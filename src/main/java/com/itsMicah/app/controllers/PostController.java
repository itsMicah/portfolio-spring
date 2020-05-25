package com.itsMicah.app.controllers;

import com.itsMicah.app.domain.Post;
import com.itsMicah.app.domain.PostTag;
import com.itsMicah.app.domain.Tag;
import com.itsMicah.app.exceptions.NotFoundException;
import com.itsMicah.app.exceptions.PostNotFoundException;
import com.itsMicah.app.exceptions.TagNotFoundException;
import com.itsMicah.app.services.PostService;
import com.itsMicah.app.services.TagService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.util.UriComponentsBuilder;

import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import java.util.List;
import java.util.Optional;


@RestController
@RequestMapping("/post")
public class PostController {

    Logger logger = LoggerFactory.getLogger(PostController.class);

    public PostService postService;
    public TagService tagService;

    public PostController() { }

    @Autowired
    public PostController(PostService postService, TagService tagService) {
        this.postService = postService;
        this.tagService = tagService;
    }

    @PostMapping()
    public Long createPost(@Valid @RequestBody Post post) {
        logger.debug("Creating post", post);
        List<String> labelTags = post.getLabelTags();

        post = postService.savePost(post);
        Long postId = post.getId();
        tagService.updatePostTags(labelTags, postId);

        return postId;
    }

    @PutMapping(value = "/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void editPost(@PathVariable Long id, @Valid @RequestBody Post post) {
        Optional<Post> storedPost = postService.getPost(id);
        if (! storedPost.isPresent()) {
            throw new PostNotFoundException(id);
        }

        Post updatedPost = storedPost.get();
        updatedPost.setTitle(post.getTitle());
        updatedPost.setSubtitle(post.getSubtitle());
        updatedPost.setBody(post.getBody());
        updatedPost.setVideo(post.getVideo());
        updatedPost.setPreview(post.getPreview());

        postService.savePost(updatedPost);

        tagService.updatePostTags(post.getLabelTags(), id);
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.GET, produces = {"application/json"})
    @ResponseStatus(HttpStatus.OK)
    @ResponseBody
    public Post getPost(@PathVariable Long id) {
        Optional<Post> post = postService.getPost(id);
        if (! post.isPresent()) {
            throw new PostNotFoundException(id);
        }
        return post.get();
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.DELETE, produces = {"application/json"})
    @ResponseStatus(HttpStatus.OK)
    @ResponseBody
    public boolean deletePost(@PathVariable Long id) {
        postService.deletePost(id);
        return true;
    }

    @GetMapping(params = { "page", "size" })
    public Page<Post> getAllPosts(@RequestParam(name = "page", defaultValue = "0", required = false) int page,
                                    @RequestParam(name = "size", defaultValue = "10", required = false) int size, UriComponentsBuilder uriBuilder,
                                    HttpServletResponse response) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Order.desc("createdAt")));
        return postService.listAllByPage(pageable);
    }

//    @PostMapping(params = { "page", "size" }, value = "/search")
//    public Page<Post> searchPosts(@RequestParam(name = "page", defaultValue = "0", required = false) int page,
//                                    @RequestParam(name = "size", defaultValue = "10", required = false) int size, UriComponentsBuilder uriBuilder,
//                                    HttpServletResponse response) {
//        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Order.desc("createdAt")));
//        return postService.listAllByPage(pageable, Example.of(new Tag()));
//    }


    @PostMapping("/search")
    public void searchPosts(@Valid @RequestBody List<String> tags) {
        for (String tag : tags) {

        }
    }


}
