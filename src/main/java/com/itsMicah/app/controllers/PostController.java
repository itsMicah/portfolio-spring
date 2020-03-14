package com.itsMicah.app.controllers;

import com.itsMicah.app.domain.Post;
import com.itsMicah.app.services.PostService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.util.ReflectionUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;

import javax.validation.Valid;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;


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
        System.out.println("Hello!");
        logger.debug("Creating post", post);
//        response.setStatus(201);
        return postService.savePost(post);
    }

    @RequestMapping(value = "/{id}",
            method = RequestMethod.PATCH,
            produces = {"application/json"})
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void editPost(@PathVariable Long id, @Valid @RequestBody Post post) throws InstantiationException, IllegalAccessException {
        Post updatedPost = postService.getPost(id);

        Field[] fields = Post.class.getDeclaredFields();
        Map<Object, Object> myObjectAsDict = new HashMap<>();
        for (Field field : fields) {
            Class<?> targetType = field.getType();
            Object objectValue = targetType.newInstance();
            Object value = field.get(objectValue);
            myObjectAsDict.put(field.getName(), value);
        }

        myObjectAsDict.forEach((k, v) -> {
            // use reflection to get field k on manager and set it to value k
            Field field = ReflectionUtils.findField(Post.class, (org.springframework.util.ReflectionUtils.FieldFilter) k);
            ReflectionUtils.setField(field, updatedPost, v);
        });

        postService.savePost(updatedPost);
    }

    @RequestMapping(value = "/{id}",
            method = RequestMethod.GET,
            produces = {"application/json"})
    @ResponseStatus(HttpStatus.OK)
    @ResponseBody
    public Post getPost(@PathVariable Long id) {
        Post post = postService.getPost(id);
        return post;
    }

}
