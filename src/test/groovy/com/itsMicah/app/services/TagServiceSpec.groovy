package com.itsMicah.app.services

import com.itsMicah.app.domain.Tag
import com.itsMicah.app.repositories.TagRepository
import spock.lang.Specification

class TagServiceSpec extends Specification {

    def tagService
    def tagRepository

    Tag tag
    Long tagId

    def setup() {
        tagService = new TagService()
        tagRepository = Mock(TagRepository)
        tagService.tagRepository = tagRepository

        tag = new Tag("Test Tag")
        tagId = 100
    }

    void "verify ability to save tag"() {
        when:
            tagService.saveTag(tag)

        then:
            1 * tagRepository.save(_)
    }

    void "verify ability to get tag by id"() {
        when:
        tagService.getTag(tagId)

        then:
        1 * tagRepository.findById(_) >> Optional.of(tag)
    }

    void "verify ability to get tag by name"() {
        when:
        tagService.findTagByName(tag.name)

        then:
        1 * tagRepository.findByName(_) >> tag
    }

    void "verify ability to delete tag by id"() {
        when:
        tagService.deleteTag(tagId)

        then:
        1 * tagRepository.deleteById(_)
    }

}