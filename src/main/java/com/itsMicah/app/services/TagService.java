package com.itsMicah.app.services;

import com.itsMicah.app.domain.Post;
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

    TagRepository tagRepository;

    PostTagRepository postTagRepository;

    public TagService() { }

    @Autowired
    public TagService(TagRepository tagRepository, PostTagRepository postTagRepository) {
        this.tagRepository = tagRepository;
        this.postTagRepository = postTagRepository;
    }

    public Tag saveTag(Tag tag) {
        return tagRepository.save(tag);
    }

    public Optional<Tag> getTag(Long id) {
        return tagRepository.findById(id);
    }

    public Optional<Tag> findTagByName(String name) { return tagRepository.findByName(name); }

    public void deleteTag(Long id) { tagRepository.deleteById(id); }

    public void autoCleanUpTag(Tag tag) {
        List<PostTag> postTags = postTagRepository.findPostTagsById(tag.getId());
        if (postTags.isEmpty()) {
            logger.info("autoCleanUpTag - Removing tag - No more associations ");
            deleteTag(tag.getId());
        }
    }

    public void updatePostTags(List<String> labelTags, Long postId) {
        postTagRepository.deletePostTagsByPostId(postId);
        if (labelTags != null) {
            for (String tagName : labelTags) {
                associatePostTag(postId, tagName);
            }
        }
    }

    public void dissociatePostTag(Long postId, String tagName) {
        Optional<Tag> tag;
        tag = findTagByName( tagName );
        Long tagId = tag.get().getId();
        removePostTag(postId, tagId);
        logger.info("Dissociate Tag (" + tagName + ") toe post (" + postId + ")");
        autoCleanUpTag(tag.get());
    }

    public void associatePostTag(Long postId, String tagName) {
        Optional<Tag> optionalTag = findTagByName( tagName );
        Tag tag;
        if (optionalTag.isPresent()) {
            tag = optionalTag.get();
        } else {
            tag = new Tag(tagName);
            tag = saveTag(tag);
        }
        logger.info("Associate Tag (" + tagName + ") to post (" + postId + ")");
        savePostTag(postId, tag.getId());
    }

    public PostTag savePostTag(Long postId, Long tagId) {
        PostTag postTag = new PostTag(postId, tagId);
        return postTagRepository.save(postTag);
    }

    public void removePostTag(Long postId, Long tagId) {
        Optional<PostTag> postTag = postTagRepository.findPostTagByRelation(postId, tagId);
        if (postTag.isPresent()) {
            postTagRepository.deleteById(postTag.get().getId());
        }
    }
}
