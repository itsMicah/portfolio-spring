package com.itsMicah.app.controllers;

import com.itsMicah.app.domain.Post;
import com.itsMicah.app.domain.PostTag;
import com.itsMicah.app.domain.Tag;
import com.itsMicah.app.exceptions.NotFoundException;
import com.itsMicah.app.exceptions.TagNotFoundException;
import com.itsMicah.app.services.PostService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.util.UriComponentsBuilder;

import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import java.util.List;


@RestController
@RequestMapping("/post")
public class PostController {

    Logger logger = LoggerFactory.getLogger(PostController.class);

    private PostService postService;

    public PostController(PostService postService) {
        this.postService = postService;
    }

    @PostMapping()
    public Post createPost(@Valid @RequestBody Post post) {
        logger.debug("Creating post", post);
        for (Tag tag : post.getTags()) {
            post.addTag(tag);
        }
        return postService.savePost(post);
    }

    @PutMapping(value = "/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void editPost(@PathVariable Long id, @Valid @RequestBody Post post) throws InstantiationException, IllegalAccessException {
        Post updatedPost = postService.getPost(id).orElseThrow(() -> new NotFoundException());

        updatedPost.setTitle(post.getTitle());
        updatedPost.setSubtitle(post.getSubtitle());
        updatedPost.setBody(post.getBody());
        updatedPost.setVideo(post.getVideo());
        updatedPost.setPreview(post.getPreview());
        updatedPost.setTags(post.getTags());

        postService.savePost(updatedPost);
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.GET, produces = {"application/json"})
    @ResponseStatus(HttpStatus.OK)
    @ResponseBody
    public Post getPost(@PathVariable Long id) {
        Post post = postService.getPost(id).orElseThrow(() -> new NotFoundException());
        return post;
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.DELETE, produces = {"application/json"})
    @ResponseStatus(HttpStatus.OK)
    @ResponseBody
    public boolean deletePost(@PathVariable Long id) {
        postService.deletePost(id);
        return true;
    }

    @GetMapping(params = { "page", "size" })
    public Page<Post> findPaginated(@RequestParam(name = "page", defaultValue = "0", required = false) int page,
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
