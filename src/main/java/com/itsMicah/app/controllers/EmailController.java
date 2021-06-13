package com.itsMicah.app.controllers;

import com.itsMicah.app.dto.Email;
import com.itsMicah.app.dto.Subscribe;
import com.itsMicah.app.services.EmailService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping("/email")
public class EmailController {

    Logger logger = LoggerFactory.getLogger(EmailController.class);

    EmailService emailService;

    public EmailController() { }

    @Autowired
    public EmailController(EmailService emailService) {
        this.emailService = emailService;
    }

    @PostMapping()
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void sendEmail(@Valid @RequestBody Email email) {
        logger.debug("Trying to send email", email);

        emailService.sendEmail(email);
    }

    @PostMapping("/subscribe")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void sendEmail(@Valid @RequestBody Subscribe subscribe) {
        logger.debug("Trying to subscribe user");

        emailService.subscribe(subscribe);
    }

}
