package com.itsMicah.app.controllers

import com.itsMicah.app.domain.Event
import com.itsMicah.app.exceptions.EventNotFoundException
import com.itsMicah.app.services.EventService
import spock.lang.Specification

class EventControllerSpec extends Specification {

    EventController eventController

    Event eventA = new Event()

    def setup() {
        eventA.id = 100
        eventA.title = "location 1"
        eventA.description = "location hahahaha"
        eventA.code = "the code"

        eventController = new EventController()

        eventController.eventService = Mock(EventService)
    }

    void "create event"() {
        when:
        def actual = eventController.createEvent(eventA)

        then:
        1 * eventController.eventService.saveEvent(_) >> eventA
        actual == eventA.id
    }

    void "get event by id"() {
        when:
        def actual = eventController.getEvent(eventA.id)

        then:
        1 * eventController.eventService.getEvent(_) >> eventA
        actual == eventA
    }

    void "get nonexistent event by id"() {
        when:
        def actual = eventController.getEvent(eventA.id)

        then:
        1 * eventController.eventService.getEvent(_) >> { throw new EventNotFoundException(eventA.id) }
        thrown(EventNotFoundException)
        ! actual
    }

    void "edit event by id"() {
        when:
        eventController.editEvent(eventA.id, eventA)

        then:
        1 * eventController.eventService.getEvent(_) >> eventA
        1 * eventController.eventService.saveEvent(_)
    }

    void "delete event by id"() {
        when:
        eventController.deleteEvent(eventA.id)

        then:
        1 * eventController.eventService.deleteEvent(eventA.id)
    }

}
