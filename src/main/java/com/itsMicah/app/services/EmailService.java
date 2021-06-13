package com.itsMicah.app.services;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.itsMicah.app.dto.Email;
import com.itsMicah.app.dto.Subscribe;
import com.itsMicah.app.exceptions.GenericErrorException;
import com.sendgrid.Method;
import com.sendgrid.Request;
import com.sendgrid.Response;
import com.sendgrid.SendGrid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.io.IOException;

@Service
public class EmailService {

    SendGrid sg = new SendGrid(System.getenv("SENDGRID_API_KEY"));

    final String templateId = "d-b32d06f973a24735824b80924ddc97a6";

    Logger logger = LoggerFactory.getLogger(EmailService.class);

    public JsonObject createEmailConfig(Email email) {
        JsonObject customArgs = new JsonObject();
        customArgs.addProperty("title", email.getTitle());
        customArgs.addProperty("preheader", email.getPreheader());
        customArgs.addProperty("header", email.getHeader());
        customArgs.addProperty("postPreview", email.getSubtitle());
        customArgs.addProperty("buttonLink", email.getButtonLink());
        customArgs.addProperty("buttonText", email.getButtonText());
        customArgs.addProperty("imageUrl", email.getImageUrl());

        JsonObject from = new JsonObject();
        from.addProperty("email", "bot@itsmicah.io");
        from.addProperty("name", "itsMicah");

        JsonArray to = new JsonArray();
        JsonObject recipient = new JsonObject();
        recipient.addProperty("email", "prescottmicah@gmail.com");
        to.add(recipient);

        JsonArray personalizations = new JsonArray();

        JsonObject personalization = new JsonObject();
        personalization.add("from", from);
        personalization.add("to", to);
        personalization.add("dynamic_template_data", customArgs);
        personalization.addProperty("subject", email.getSubject());

        personalizations.add(personalization);

        JsonObject body = new JsonObject();
        body.addProperty("template_id", templateId);
        body.add("from", from);
        body.add("personalizations", personalizations);
        body.addProperty("subject", email.getSubject());

        return body;
    }

    public void sendEmail(Email email) {
        try {
            Request request = new Request();
            request.setMethod(Method.POST);
            request.setEndpoint("mail/send");

            JsonObject body = createEmailConfig(email);

            request.setBody(body.toString());
            Response response = sg.api(request);
            logger.debug("Sendgrid response: " + response.getStatusCode());
//            System.out.println(response.getBody());
//            System.out.println(response.getHeaders());
        } catch (IOException error) {
            logger.error("Error sending email", error);
        }
    }

    public void subscribe(Subscribe subscribe) {
        try {
            Request request = new Request();
            request.setMethod(Method.PUT);
            request.setEndpoint("marketing/contacts");

            JsonObject body = new JsonObject();
            JsonArray contacts = new JsonArray();

            JsonObject newContact = new JsonObject();
            newContact.addProperty("email", subscribe.getEmail());

            contacts.add(newContact);
            body.add("contacts", contacts);

            request.setBody(body.toString());

            Response response = sg.api(request);
        } catch (IOException error) {
            logger.error("Error adding subscriber", error);
            throw new GenericErrorException(error);
        }
    }

}
