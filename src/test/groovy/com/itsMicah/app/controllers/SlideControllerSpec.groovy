package com.itsMicah.app.controllers

import com.itsMicah.app.domain.Slide
import com.itsMicah.app.exceptions.SlideNotFoundException
import com.itsMicah.app.services.SlideService
import spock.lang.Specification

class SlideControllerSpec extends Specification {

    SlideController slideController

    Slide slideA = new Slide()
    Slide slideB = new Slide()
    Slide slideC = new Slide()
    Slide slideD = new Slide()
    Slide slideE = new Slide()
    def setup() {
        slideA.id = 100
        slideA.location = "location 1"
        slideB.location = "location 2"
        slideC.location = "location 3"
        slideD.location = "location 4"
        slideE.location = "location 5"

        slideController = new SlideController()

        slideController.slideService = Mock(SlideService)
    }

    void "create slide"() {
        when:
        def actual = slideController.createSlide(slideA)

        then:
        1 * slideController.slideService.saveSlide(_) >> slideA
        actual == slideA.id
    }

    void "get slide by id"() {
        when:
        def actual = slideController.getSlide(slideA.id)

        then:
        1 * slideController.slideService.getSlide(_) >> slideA
        actual == slideA
    }

    void "get nonexistent slide by id"() {
        when:
        def actual = slideController.getSlide(slideA.id)

        then:
        1 * slideController.slideService.getSlide(_) >> { throw new SlideNotFoundException(slideA.id) }
        thrown(SlideNotFoundException)
        ! actual
    }

    void "edit slide by id"() {
        when:
        slideController.editSlide(slideA.id, slideB)

        then:
        1 * slideController.slideService.getSlide(_) >> slideA
        1 * slideController.slideService.saveSlide(_)
    }

    void "delete slide by id"() {
        when:
        slideController.deleteSlide(slideA.id)

        then:
        1 * slideController.slideService.deleteSlide(slideA.id)
    }

}
