package com.itsMicah.app.services

import com.itsMicah.app.domain.Slide
import com.itsMicah.app.exceptions.SlideNotFoundException
import com.itsMicah.app.repositories.SlideRepository
import spock.lang.Specification

class SlideServiceSpec extends Specification {

    SlideService slideService

    Slide slideA = new Slide()

    def setup() {
        slideService = new SlideService()

        slideA.id = 100
        slideA.location = "location 1"

        slideService.slideRepository = Mock(SlideRepository)
    }

    void "save a slide"() {
        when:
        Slide actual = slideService.saveSlide(slideA)

        then:
        1 * slideService.slideRepository.save(_) >> slideA
        actual == slideA
    }

    void "get slide by id"() {
        when:
        Slide actual = slideService.getSlide(slideA.id)

        then:
        1 * slideService.slideRepository.findById(_) >> Optional.of(slideA)
        actual == slideA
    }

    void "get nonexistent slide by id"() {
        when:
        Slide actual = slideService.getSlide(slideA.id)

        then:
        1 * slideService.slideRepository.findById(_) >> Optional.empty()
        thrown SlideNotFoundException
        ! actual
    }

    void "delete slide by id"() {
        when:
        slideService.deleteSlide(slideA.id)

        then:
        1 * slideService.slideRepository.deleteById(_)
    }

}
