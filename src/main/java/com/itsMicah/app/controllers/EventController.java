package com.itsMicah.app.controllers;

import com.itsMicah.app.domain.Event;
import com.itsMicah.app.services.EventService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

@RestController
@RequestMapping("/event")
class EventController {

    Logger logger = LoggerFactory.getLogger(EventController.class);

    EventService eventService;

    public EventController(EventService eventService) {
        this.eventService = eventService;
    }

    @PostMapping()
    @ResponseStatus(HttpStatus.CREATED)
    public Long createEvent(@Valid @RequestBody Event event) {
        event = eventService.saveEvent(event);
        return event.getId();
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.GET, produces = {"application/json"})
    @ResponseStatus(HttpStatus.OK)
    @ResponseBody
    public Event getEvent(@PathVariable Long id) {
        logger.debug("Get event by id", id);

        return eventService.getEvent(id);
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.PUT, produces = {"application/json"})
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @ResponseBody
    public void editEvent(@PathVariable Long id, @Valid @RequestBody Event event) {
        logger.debug("Edit event by id", id);

        Event storedEvent = eventService.getEvent(id);
        storedEvent.setTitle(event.getTitle());
        storedEvent.setCode(event.getCode());
        storedEvent.setDescription(event.getDescription());
        storedEvent.setStartDate(event.getStartDate());
        storedEvent.setEventBanner(event.getEventBanner());
        storedEvent.setEventProgram(event.getEventProgram());
        storedEvent.setEventSurvey(event.getEventSurvey());
        storedEvent.setRaffle(event.getRaffle());

        eventService.saveEvent(event);
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.DELETE, produces = {"application/json"})
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @ResponseBody
    public void deleteEvent(@PathVariable Long id) {
        logger.debug("Delete event by id", id);

        eventService.deleteEvent(id);
    }

    @GetMapping(params = { "page", "size" })
    public Page<Event> getAllEvents(@RequestParam(name = "page", defaultValue = "0", required = false) int page,
                                    @RequestParam(name = "size", defaultValue = "10", required = false) int size, UriComponentsBuilder uriBuilder,
                                    HttpServletResponse response) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Order.desc("createdAt")));
        return eventService.listAllByPage(pageable);
    }
}
