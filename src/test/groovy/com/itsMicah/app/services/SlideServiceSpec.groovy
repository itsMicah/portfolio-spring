package com.itsMicah.app.services

import com.itsMicah.app.domain.Slide
import com.itsMicah.app.exceptions.SlideNotFoundException
import com.itsMicah.app.repositories.SlideRepository
import spock.lang.Specification

class SlideServiceSpec extends Specification {

    SlideService slideService
    Slide slide

    def setup() {
        slideService = new SlideService()

        slide = new Slide()
        slide.location = 'test location'
        slide.id = 100

        slideService.slideRepository = Mock(SlideRepository)
    }

    void "save a slide"() {
        when:
        Slide actual = slideService.saveSlide(slide)

        then:
        1 * slideService.slideRepository.save(_) >> slide
        actual == slide
    }

    void "get slide by id"() {
        when:
        Slide actual = slideService.getSlide(slide.id)

        then:
        1 * slideService.slideRepository.findById(_) >> Optional.of(slide)
        actual == slide
    }

    void "get nonexistent slide by id"() {
        when:
        Slide actual = slideService.getSlide(slide.id)

        then:
        1 * slideService.slideRepository.findById(_) >> Optional.empty()
        thrown SlideNotFoundException
        ! actual
    }

    void "delete slide by id"() {
        when:
        slideService.deleteSlide(slide.id)

        then:
        1 * slideService.slideRepository.deleteById(_)
    }



}
