package com.itsMicah.app.controllers

import com.itsMicah.app.domain.Slide
import com.itsMicah.app.domain.Slideshow
import com.itsMicah.app.exceptions.SlideshowNotFoundException
import com.itsMicah.app.services.SlideService
import com.itsMicah.app.services.SlideshowService
import spock.lang.Specification

class SlideshowControllerSpec extends Specification {

    def slideshowController

    Slideshow slideshow

    Slide slideA = new Slide()
    Slide slideB = new Slide()
    Slide slideC = new Slide()
    Slide slideD = new Slide()
    Slide slideE = new Slide()

    def setup() {
        slideshow = new Slideshow()
        slideshow.id = 100
        slideshow.name = "test slideshow"

        slideA.location = "location 1"
        slideB.location = "location 2"
        slideC.location = "location 3"
        slideD.location = "location 4"
        slideE.location = "location 5"

        slideshowController = new SlideshowController()

        slideshowController.slideService = Mock(SlideService)
        slideshowController.slideshowService = Mock(SlideshowService)
    }

    void "create a slideshow"() {
        when:
        Long actualId = slideshowController.createSlideshow(slideshow)

        then:
        1 * slideshowController.slideshowService.saveSlideshow(_) >> slideshow
        actualId == slideshow.id
    }

    void "edit slideshow"() {
        given:
        Slideshow updatedSlideshow = new Slideshow()
        Long id = 101
        updatedSlideshow.id = id
        updatedSlideshow.name = "updated slideshow"
        updatedSlideshow.slideIds = [1,2,3,4]
        def slides = [
                slideA,
                slideB,
                slideC,
                slideD,
                slideE,
        ]
        updatedSlideshow.slides = slides

        when:
        slideshowController.editSlideshow(id, updatedSlideshow)ss

        then:
        1 * slideshowController.slideshowService.getSlideshow(_) >> slideshow
        1 * slideshowController.slideshowService.setSlides(_) >> { Slideshow _slideshow ->
            slideshow.setSlideIds(updatedSlideshow.getSlideIds())
            slideshow.setSlides(updatedSlideshow.getSlides())
            _slideshow.slides == slideshow.slides
            _slideshow.slideIds == slideshow.slideIds
            _slideshow.name == updatedSlideshow.name
            return _slideshow
        }
        1 * slideshowController.slideshowService.saveSlideshow(_)
    }

    void "delete slideshow"() {
        given:
        Long id = 101

        when:
        slideshowController.deleteSlideshow(id)

        then:
        1 * slideshowController.slideshowService.deleteSlideshow(id)
    }

    void "get slideshow by name"() {
        when:
        def actual = slideshowController.getSlideshowByName(slideshow.name)

        then:
        1 * slideshowController.slideshowService.getSlideshowByName(_) >> slideshow
        actual == slideshow
    }
}
