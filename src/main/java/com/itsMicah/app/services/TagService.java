package com.itsMicah.app.services;

import com.itsMicah.app.domain.FileTag;
import com.itsMicah.app.domain.Post;
import com.itsMicah.app.domain.PostTag;
import com.itsMicah.app.domain.Tag;
import com.itsMicah.app.repositories.FileTagRepository;
import com.itsMicah.app.repositories.PostTagRepository;
import com.itsMicah.app.repositories.TagRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.sql.SQLIntegrityConstraintViolationException;
import java.util.List;
import java.util.Optional;

@Service
public class TagService {

    Logger logger = LoggerFactory.getLogger(TagService.class);

    TagRepository tagRepository;

    PostTagRepository postTagRepository;
    FileTagRepository fileTagRepository;

    public TagService() { }

    @Autowired
    public TagService(TagRepository tagRepository, PostTagRepository postTagRepository, FileTagRepository fileTagRepository) {
        this.tagRepository = tagRepository;
        this.postTagRepository = postTagRepository;
        this.fileTagRepository = fileTagRepository;
    }

    public Page<Tag> listAllByPage(Pageable pageable) {
        return tagRepository.findAll(pageable);
    }

    public Tag saveTag(Tag tag) {
        try {
            return tagRepository.save(tag);
        } catch(DataIntegrityViolationException e) {
            logger.error(
                    String.format("Error saving tag %s", tag.getName()), e
            );
            return null;
        }
    }

    public Optional<Tag> getTag(Long id) {
        return tagRepository.findById(id);
    }

    public Optional<Tag> findTagByName(String name) { return tagRepository.findByName(name); }

    public void deleteTag(Long id) { tagRepository.deleteById(id); }

    public void autoCleanUpTag(Tag tag) {
        List<PostTag> postTags = postTagRepository.findPostTagsById(tag.getId());
        List<FileTag> fileTags = fileTagRepository.findFileTagsById(tag.getId());
        if (postTags.isEmpty() && fileTags.isEmpty()) {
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
        logger.info("Dissociate Tag (" + tagName + ") from post (" + postId + ")");
        autoCleanUpTag(tag.get());
    }

    public Tag getOrCreateTag(String tagName) {
        Optional<Tag> optionalTag = findTagByName( tagName );
        Tag tag;
        if (optionalTag.isPresent()) {
            tag = optionalTag.get();
        } else {
            tag = new Tag(tagName);
            tag = saveTag(tag);
        }
        return tag;
    }

    public void associatePostTag(Long postId, String tagName) {
        Tag tag  = getOrCreateTag(tagName);
        logger.info("Associate Tag (" + tagName + ") to post (" + postId + ")");
        savePostTag(postId, tag.getId());
    }

    public void savePostTag(Long postId, Long tagId) {
        try {
            PostTag postTag = new PostTag(postId, tagId);
            postTagRepository.save(postTag);
        } catch(DataIntegrityViolationException e) {
            logger.error(
                String.format("Tag %s is already associated to file %s", tagId, postId), e
            );
        }
    }

    public void removePostTag(Long postId, Long tagId) {
        Optional<PostTag> postTag = postTagRepository.findPostTagByRelation(postId, tagId);
        postTag.ifPresent(tag -> postTagRepository.deleteById(tag.getId()));
    }

    public void updateFileTags(List<String> labelTags, Long fileId) {
        fileTagRepository.deleteFileTagsByFileId(fileId);
        if (labelTags != null) {
            for (String tagName : labelTags) {
                associateFileTag(fileId, tagName);
            }
        }
    }

    public void associateFileTag(Long fileId, String tagName) {
        Tag tag = getOrCreateTag(tagName);

        logger.info("Associate Tag (" + tagName + ") to file (" + fileId + ")");

        saveFileTag(fileId, tag.getId());
    }

    public void dissociateFileTag(Long fileId, String tagName) {
        Optional<Tag> tag;
        tag = findTagByName( tagName );
        Long tagId = tag.get().getId();
        removeFileTag(fileId, tagId);
        logger.info("Dissociate Tag (" + tagName + ") from file (" + fileId + ")");
        autoCleanUpTag(tag.get());
    }


    public void saveFileTag(Long fileId, Long tagId) {
        try {
            FileTag fileTag = new FileTag(fileId, tagId);
            fileTagRepository.save(fileTag);
        } catch(DataIntegrityViolationException e) {
            logger.error(
                String.format("Tag %s is already associated to file %s", tagId, fileId), e
            );
        }
    }

    public void removeFileTag(Long fileId, Long tagId) {
        Optional<FileTag> fileTag = fileTagRepository.findFileTagByRelation(fileId, tagId);
        fileTag.ifPresent(tag -> fileTagRepository.deleteById(tag.getId()));
    }

}
