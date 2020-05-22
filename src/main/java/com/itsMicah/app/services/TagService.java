package com.itsMicah.app.services;

import com.itsMicah.app.domain.PostTag;
import com.itsMicah.app.domain.Tag;
import com.itsMicah.app.repositories.PostTagRepository;
import com.itsMicah.app.repositories.TagRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TagService {

    Logger logger = LoggerFactory.getLogger(TagService.class);

    PostTagService postTagService;

    TagRepository tagRepository;

    PostTagRepository postTagRepository;

    public TagService() { }

    public TagService(PostTagService postTagService, TagRepository tagRepository, PostTagRepository postTagRepository) {
        this.postTagService = postTagService;
        this.tagRepository = tagRepository;
        this.postTagRepository = postTagRepository;
    }

    public Tag saveTag(Tag tag) {
        return tagRepository.save(tag);
    }

    public Optional<Tag> getTag(Long id) {
        return tagRepository.findById(id);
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

    public void dissociatePostTag(Long postId, String tagName) {
        Tag tag;
        tag = findTagByName( tagName );
        Long tagId = tag.getId();
        postTagService.removePostTag(postId, tagId);
        logger.info("Dissociate Tag (" + tagName + ") to post (" + postId + ")");
        autoCleanUpTag(tag);
    }

    public void associatePostTag(Long postId, String tagName) {
        Tag tag;
        tag = findTagByName( tagName );
        if (tag == null) {
            tag = new Tag(tagName);
            tag = saveTag(tag);
        }
        logger.info("Associate Tag (" + tagName + ") to post (" + postId + ")");
        postTagService.savePostTag(postId, tag.getId());
    }
}
