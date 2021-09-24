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

    void "get event by uuid"() {
        given:
        def code = '12345'

        when:
        def actual = eventService.getEventUuid(code)

        then:
        eventService.eventRepository.getEventByCode(code) >> Optional.of(eventA)
        actual == eventA.uuid
    }

    void "get non-existent event by uuid"() {
        given:
        def code = '12345'

        when:
        eventService.getEventUuid(code)

        then:
        eventService.eventRepository.getEventByCode(code) >> Optional.empty()
        thrown(EventNotFoundException)
    }

    void "get event by code and uuid"() {
        when:
        def actual = eventService.getLive(eventA.code, eventA.uuid)

        then:
        eventService.eventRepository.getEventByCodeAndUuid(*_) >> Optional.of(eventA)
        actual.uuid == eventA.uuid
        actual.code == eventA.code
    }

    void "get non-existent event by code and uuid"() {
        when:
        eventService.getLive('TEST', '1235132')

        then:
        eventService.eventRepository.getEventByCodeAndUuid(*_) >> Optional.empty()
        thrown(EventNotFoundException)
    }
}
