package com.itsMicah.app.services;

import com.itsMicah.app.domain.PostTag;
import com.itsMicah.app.domain.Tag;
import com.itsMicah.app.repositories.PostTagRepository;
import com.itsMicah.app.repositories.TagRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class PostTagService {

    @Autowired
    PostTagRepository postTagRepository;

    public PostTag savePostTag(long postId, long tagId) {
        PostTag postTag = new PostTag(postId, tagId);
        return postTagRepository.save(postTag);
    }

}
