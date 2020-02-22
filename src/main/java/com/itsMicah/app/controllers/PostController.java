package com.itsMicah.app.controllers;

import com.itsMicah.app.domain.Post;
import com.itsMicah.app.services.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@RestController
@RequestMapping(value = "/blog")
public class PostController {

    @Autowired
    private PostService postService;

    @RequestMapping(value = "",
            method = RequestMethod.GET,
            produces = {"application/json"})
    @ResponseStatus(HttpStatus.CREATED)
    public Post createPost(@RequestBody Post post, HttpServletRequest request, HttpServletResponse response) {
        return postService.createPost(post);
    }

}
