package com.itsMicah.app.services

import com.itsMicah.app.domain.Slide
import com.itsMicah.app.domain.Slideshow
import com.itsMicah.app.exceptions.SlideshowNotFoundException
import com.itsMicah.app.repositories.SlideshowRepository
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.data.domain.Sort;
import spock.lang.Specification


public class SlideshowServiceSpec extends Specification {

    SlideshowService slideshowService;

    Slideshow slideshow

    Slide slideA = new Slide()
    Slide slideB = new Slide()
    Slide slideC = new Slide()
    Slide slideD = new Slide()
    Slide slideE = new Slide()

    ArrayList<Slide> slides

    def setup() {
        slideshow = new Slideshow()
        slideshow.name = "Test Slideshow"

        slideA.id = 100
        slideA.location = "location 1"
        slideB.location = "location 2"
        slideC.location = "location 3"
        slideD.location = "location 4"
        slideE.location = "location 5"

        slides = [slideA, slideB, slideC, slideD, slideE]

        slideshowService = new SlideshowService();

        slideshowService.slideshowRepository = Mock(SlideshowRepository)
    }

    void "save a slideshow"() {
        when:
        Slideshow actual = slideshowService.saveSlideshow(slideshow)

        then:
        1 * slideshowService.slideshowRepository.save(_) >> slideshow
        actual == slideshow
    }

    void "get a slideshow"() {
        given:
        slideshow.id = 100

        when:
        Slideshow actual = slideshowService.getSlideshow(slideshow.id)

        then:
        1 * slideshowService.slideshowRepository.findById(_) >> Optional.of(slideshow)
        actual == slideshow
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

    void "get a slideshow by name"() {
        when:
        def actual = slideshowService.getSlideshowByName(slideshow.name)

        then:
        1 * slideshowService.slideshowRepository.findByName(_) >> Optional.of(slideshow)
        actual == slideshow
    }

}
