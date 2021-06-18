package com.itsMicah.app.services;

import com.itsMicah.app.domain.Email;
import com.itsMicah.app.domain.Slideshow;
import com.itsMicah.app.dto.Subscribe;
import com.itsMicah.app.repositories.EmailRepository;
import okhttp3.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class EmailService {

    EmailRepository emailRepository;

    String mailGunKey = System.getenv("MAILGUN");

    Logger logger = LoggerFactory.getLogger(EmailService.class);

    EmailService(EmailRepository emailRepository) {
        this.emailRepository = emailRepository;
    }

    public Long saveEmail(Email email) {
        Email newEmail = this.emailRepository.save(email);
        return newEmail.getId();
    }

    public Optional<Email> getEmail(Long id) {
        return this.emailRepository.findById(id);
    }

    public void deleteEmail(Long id) {
        this.emailRepository.deleteById(id);
    }

    public Page<Email> listAllByPage(Pageable page) {
        return emailRepository.findAll(page);
    }

    public void subscribeToMailGun(Subscribe subscribe) {
        try {
            OkHttpClient client = new OkHttpClient().newBuilder()
                    .build();
            Request.Builder request = new Request.Builder();
            HttpUrl.Builder url = getSubscribersUrl();
            url.addQueryParameter("address", subscribe.getEmail());

            request.url(url.build()).post(RequestBody.create("", null))
                    .addHeader("Authorization", "Basic YXBpOjcwMzI5Y2FkZjE1YTkzNzhhOTQ5ZjViZjFlNTk4NmZjLTI0ZTJhYzY0LTRhOTI1ZmI5");

            client.newCall(request.build()).execute();
        } catch (Exception error) {
            logger.error("Error adding subscriber", error);
        }
    }

    public void sendWithMailGun(Email email) {
        try {
            OkHttpClient client = new OkHttpClient().newBuilder()
                    .build();
            MultipartBody.Builder body = new MultipartBody.Builder().setType(MultipartBody.FORM);
            body.addFormDataPart("v:title", email.getTitle());
            body.addFormDataPart("v:preheader", email.getPreheader());
            body.addFormDataPart("v:buttonText", email.getButtonText());
            body.addFormDataPart("v:buttonLink", email.getButtonLink());
            body.addFormDataPart("v:header", email.getHeader());
            body.addFormDataPart("v:subtitle", email.getSubtitle());
            body.addFormDataPart("v:imageUrl", email.getImageUrl());

            Request.Builder request = new Request.Builder();
            HttpUrl.Builder url = getMessageUrl();
            url.addQueryParameter("to", "info@email.itsmicah.io");
            url.addQueryParameter("from", "bot@itsmicah.io");
            url.addQueryParameter("template", "newsletter");
            url.addQueryParameter("subject", email.getSubject());

            request.url(url.build())
                    .method("POST", body.build())
                    .addHeader("Authorization", "Basic YXBpOjcwMzI5Y2FkZjE1YTkzNzhhOTQ5ZjViZjFlNTk4NmZjLTI0ZTJhYzY0LTRhOTI1ZmI5");
            client.newCall(request.build()).execute();
        } catch (Exception error) {
            logger.error("Error sending email through mailgun", error);
        }
    }

    private HttpUrl.Builder getBaseUrl() {
        return new HttpUrl.Builder()
                .scheme("https")
                .host("api.mailgun.net")
                .addPathSegment("v3")
                .addPathSegment("email.itsmicah.io");
    }

    private HttpUrl.Builder getMessageUrl() {
        return getBaseUrl().addPathSegment("messages");
    }

    private HttpUrl.Builder getSubscribersUrl() {
        return getBaseUrl().addPathSegment("members");
    }
}
