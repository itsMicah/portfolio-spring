package com.itsMicah.app.controllers;

import com.itsMicah.app.services.EmailService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/")
public class BaseController {

    Logger logger = LoggerFactory.getLogger(BaseController.class);

    EmailService emailService;

    public BaseController() { }

    @Autowired
    public BaseController(EmailService emailService) {
        this.emailService = emailService;
    }

    @GetMapping("/")
    @ResponseStatus(HttpStatus.OK)
    public boolean healthcheck() {
        logger.info("Health check is good brah");
        return true;
    }
}
