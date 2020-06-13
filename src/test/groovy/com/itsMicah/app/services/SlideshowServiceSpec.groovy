package com.itsMicah.app.services

import com.itsMicah.app.domain.Slideshow
import com.itsMicah.app.exceptions.SlideshowNotFoundException
import com.itsMicah.app.repositories.SlideshowRepository
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.data.domain.Sort;
import spock.lang.Specification


public class SlideshowServiceSpec extends Specification {

    SlideshowService slideshowService;

    def setup() {
        slideshowService = new SlideshowService();

        slideshowService.slideshowRepository = Mock(SlideshowRepository)
    }

    void "save a slideshow"() {
        given:
        Slideshow expected = new Slideshow()
        expected.name = "Test Slideshow"

        when:
        Slideshow actual = slideshowService.saveSlideshow(expected)

        then:
        1 * slideshowService.slideshowRepository.save(_) >> expected
        actual == expected
    }

    void "get a slideshow"() {
        given:
        Slideshow expected = new Slideshow()
        expected.id = 100
        expected.name = "Test Slideshow"

        when:
        Slideshow actual = slideshowService.getSlideshow(expected.id)

        then:
        1 * slideshowService.slideshowRepository.findById(_) >> Optional.of(expected)
        actual == expected
    }

    void "get nonexistent slideshow"() {
        when:
        Slideshow actual = slideshowService.getSlideshow(1000)

        then:
        1 * slideshowService.slideshowRepository.findById(_) >> Optional.empty()
        thrown SlideshowNotFoundException
        ! actual
    }

    void "delete a slideshow"() {
        given:
        Long id = 100

        when:
        slideshowService.deleteSlideshow(id)

        then:
        1 * slideshowService.slideshowRepository.deleteById(_)
    }

    void "get all slideshows with pagination"() {
        given:
        Pageable page = new Pageable() {
            @Override
            int getPageNumber() {
                return 0
            }

            @Override
            int getPageSize() {
                return 10
            }

            @Override
            long getOffset() {
                return 0
            }

            @Override
            Sort getSort() {
                return null
            }

            @Override
            Pageable next() {
                return null
            }

            @Override
            Pageable previousOrFirst() {
                return null
            }

            @Override
            Pageable first() {
                return null
            }

            @Override
            boolean hasPrevious() {
                return false
            }
        }

        when:
        slideshowService.listAllByPage(page)

        then:
        1 * slideshowService.slideshowRepository.findAll(_)
    }

}
