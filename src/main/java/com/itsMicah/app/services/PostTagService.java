package com.itsMicah.app.services;

import com.itsMicah.app.domain.PostTag;
import com.itsMicah.app.domain.Tag;
import com.itsMicah.app.repositories.PostRepository;
import com.itsMicah.app.repositories.PostTagRepository;
import com.itsMicah.app.repositories.TagRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PostTagService {

    @Autowired
    PostTagRepository postTagRepository;

    @Autowired
    TagService tagService;

    public PostTag savePostTag(Long postId, Long tagId) {
        PostTag postTag = new PostTag(postId, tagId);
        return postTagRepository.save(postTag);
    }

    public void removePostTag(Long postId, Long tagId) {
        PostTag postTag = postTagRepository.findPostTagByRelation(postId, tagId);
        postTagRepository.deleteById(postTag.getId());
    }
}
