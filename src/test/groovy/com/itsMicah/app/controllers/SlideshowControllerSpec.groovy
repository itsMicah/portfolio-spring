package com.itsMicah.app.controllers

import com.itsMicah.app.domain.Slideshow
import com.itsMicah.app.exceptions.SlideshowNotFoundException
import com.itsMicah.app.services.SlideService
import com.itsMicah.app.services.SlideshowService
import spock.lang.Specification

class SlideshowControllerSpec extends Specification {

    def slideshowController

    Slideshow slideshow

    def setup() {
        slideshow = new Slideshow()
        slideshow.id = 100
        slideshow.name = "test slideshow"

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
        slideshow.name = "updated slideshow"

        when:
        slideshowController.editSlideshow(id, updatedSlideshow)

        then:
        1 * slideshowController.slideshowService.getSlideshow(_) >> slideshow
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
}
