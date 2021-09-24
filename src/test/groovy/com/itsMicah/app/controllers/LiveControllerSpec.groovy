package com.itsMicah.app.controllers

import com.itsMicah.app.domain.Event
import com.itsMicah.app.dto.LiveForm
import com.itsMicah.app.services.EventService;
import spock.lang.Specification;

class LiveControllerSpec extends Specification {

    LiveController liveController;
    LiveForm liveForm;
    Event event;

    def setup() {
        liveController = new LiveController()
        liveController.eventService = Mock(EventService)

        liveForm = new LiveForm()
        liveForm.code = 'TEST'
        liveForm.uuid = '123123123'

        event = new Event()
        event.code = liveForm.code
        event.uuid = liveForm.uuid
    }

    void "login to live event"() {
        when:
        def actual = liveController.liveLogin(liveForm)

        then:
        1 * liveController.eventService.getEventUuid(liveForm.code) >> liveForm.uuid
        actual == liveForm.uuid
    }

    void "get live event by code and token"() {
        when:
        def actual = liveController.getLive(liveForm)

        then:
        1 * liveController.eventService.getLive(liveForm.code, liveForm.uuid) >> event
        actual.code == event.code
        actual.uuid == event.uuid
    }
}
