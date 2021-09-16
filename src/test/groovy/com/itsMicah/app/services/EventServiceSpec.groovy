package com.itsMicah.app.services

import com.itsMicah.app.domain.Event
import com.itsMicah.app.exceptions.EventNotFoundException
import com.itsMicah.app.repositories.EventRepository
import spock.lang.Specification

class EventServiceSpec extends Specification {

    EventService eventService

    Event eventA = new Event()

    def setup() {
        eventService = new EventService()

        eventA.id = 100
        eventA.title = "title"
        eventA.description = "description"
        eventA.code = "TEST_CODE"

        eventService.eventRepository = Mock(EventRepository)
    }

    void "save a event"() {
        when:
        Event actual = eventService.saveEvent(eventA)

        then:
        1 * eventService.eventRepository.save(_) >> eventA
        actual == eventA
    }

    void "get event by id"() {
        when:
        Event actual = eventService.getEvent(eventA.id)

        then:
        1 * eventService.eventRepository.findById(_) >> Optional.of(eventA)
        actual == eventA
    }

    void "get nonexistent event by id"() {
        when:
        Event actual = eventService.getEvent(eventA.id)

        then:
        1 * eventService.eventRepository.findById(_) >> Optional.empty()
        thrown EventNotFoundException
        ! actual
    }

    void "delete event by id"() {
        when:
        eventService.deleteEvent(eventA.id)

        then:
        1 * eventService.eventRepository.deleteById(_)
    }

}
