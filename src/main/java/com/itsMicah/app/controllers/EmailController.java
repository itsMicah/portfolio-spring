package com.itsMicah.app.controllers;

import com.itsMicah.app.domain.Email;
import com.itsMicah.app.dto.Subscribe;
import com.itsMicah.app.exceptions.EmailNotFoundException;
import com.itsMicah.app.services.EmailService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import java.util.Optional;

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

    @GetMapping("/all")
    public Page<Email> searchPosts(
            @RequestParam(name = "page", defaultValue = "0", required = false) int page,
            @RequestParam(name = "size", defaultValue = "10", required = false) int size, UriComponentsBuilder uriBuilder,
            HttpServletResponse response
    ) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Order.desc("createdAt")));
        return emailService.listAllByPage(pageable);
    }

    @PostMapping("/send/newsletter")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public Long sendEmail(@Valid @RequestBody Email email) {
        logger.info("Trying to send email: " + email.toString());

        Long id = emailService.saveEmail(email);
        emailService.sendNewsletter(email);
        return id;
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.GET, produces = {"application/json"})
    @ResponseStatus(HttpStatus.OK)
    @ResponseBody
    public Email getEmail(@PathVariable Long id) {
        Optional<Email> email = emailService.getEmail(id);
        if (! email.isPresent()) {
            throw new EmailNotFoundException(id);
        }
        return email.get();
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.DELETE, produces = {"application/json"})
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @ResponseBody
    public void deleteEmail(@PathVariable Long id) {
        emailService.deleteEmail(id);
    }

    @PostMapping("/subscribe")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void subscribe(@Valid @RequestBody Subscribe subscribe) {
        logger.debug("Trying to subscribe user");

        emailService.subscribeToMailGun(subscribe);
        emailService.sendWelcomeEmail(subscribe);
    }
}
