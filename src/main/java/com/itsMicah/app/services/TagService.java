package com.itsMicah.app.services;

import com.itsMicah.app.controllers.TagController;
import com.itsMicah.app.domain.Post;
import com.itsMicah.app.domain.PostTag;
import com.itsMicah.app.domain.Tag;
import com.itsMicah.app.repositories.PostTagRepository;
import com.itsMicah.app.repositories.TagRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TagService {

    Logger logger = LoggerFactory.getLogger(TagService.class);

    @Autowired
    TagRepository tagRepository;

    @Autowired
    PostTagRepository postTagRepository;

    public Tag saveTag(Tag tag) {
        return tagRepository.save(tag);
    }

    public Tag findTagByName(String name) { return tagRepository.findByName(name); }

    public void deleteTag(Long id) { tagRepository.deleteById(id); }

    public void autoCleanUpTag(Tag tag) {
        List<PostTag> postTags = postTagRepository.findPostTagsById(tag.getId());
        if (postTags.isEmpty()) {
            logger.info("autoCleanUpTag - Removing tag - No more associations ");
            deleteTag(tag.getId());
        }
    }
}
