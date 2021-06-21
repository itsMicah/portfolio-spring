package com.itsMicah.app.services;

import com.itsMicah.app.domain.Email;
import com.itsMicah.app.dto.Subscribe;
import com.itsMicah.app.repositories.EmailRepository;
import okhttp3.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Base64;
import java.util.Optional;

@Service
public class EmailService {

    EmailRepository emailRepository;

    String basicAuth = "api:" + System.getenv("MAILGUN");
    final String mailGunKey = Base64.getEncoder().encodeToString(basicAuth.getBytes());
    final String authorization = "Basic " + mailGunKey;
    final String from = "Micah <me@itsmicah.io>";
    final String to = "info@email.itsmicah.io";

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
                    .addHeader("Authorization", authorization);

            client.newCall(request.build()).execute();
        } catch (Exception error) {
            logger.error("Error adding subscriber", error);
        }
    }

    public void sendWelcomeEmail(Subscribe subscribe) {
        HttpUrl.Builder url = getMessageUrl();
        url.addQueryParameter("to", subscribe.getEmail());
        url.addQueryParameter("from", from);
        url.addQueryParameter("template", "welcome");
        url.addQueryParameter("subject", "You were subscribed to email updates from itsMicah.io");

        MultipartBody.Builder body = new MultipartBody.Builder().setType(MultipartBody.FORM);
        body.addFormDataPart("v:preheader", "You will now receive email updates from Micah!");
        body.addFormDataPart("v:imageUrl", "https://storage.googleapis.com/micerbeats-website/1624289275667-vibraphone-reds-1");

        sendWithMailGun(url, body);
    }

    public void sendNewsletter(Email email) {
        MultipartBody.Builder body = new MultipartBody.Builder().setType(MultipartBody.FORM);

        if (email.getTitle() != null) {
            body.addFormDataPart("v:title", email.getTitle());
        }

        if (email.getPreheader() != null) {
            body.addFormDataPart("v:preheader", email.getPreheader());
        }

        if (email.getButtonText() != null) {
            body.addFormDataPart("v:buttonText", email.getButtonText());
        }

        if (email.getButtonLink() != null) {
            body.addFormDataPart("v:buttonLink", email.getButtonLink());
        }

        if (email.getHeader() != null) {
            body.addFormDataPart("v:header", email.getHeader());
        }

        if (email.getSubtitle() != null) {
            body.addFormDataPart("v:subtitle", email.getSubtitle());
        }

        if (email.getImageUrl() != null) {
            body.addFormDataPart("v:imageUrl", email.getImageUrl());
        }

        HttpUrl.Builder url = getMessageUrl();
        url.addQueryParameter("to", to);
        url.addQueryParameter("from", from);
        url.addQueryParameter("template", "newsletter");
        url.addQueryParameter("subject", email.getSubject());

        sendWithMailGun(url, body);
    }

    private void sendWithMailGun(HttpUrl.Builder url, MultipartBody.Builder body) {
        try {
            OkHttpClient client = new OkHttpClient().newBuilder()
                    .build();

            Request.Builder request = new Request.Builder();
            request.url(url.build())
                    .method("POST", body.build())
                    .addHeader("Authorization", authorization);
            client.newCall(request.build()).execute();
            logger.info("Sent email to mailgun");
        } catch (Exception error) {
            logger.error("Error sending email through mailgun", error);
        }
    }

    private void sendWithMailGun(HttpUrl.Builder url) {
        try {
            OkHttpClient client = new OkHttpClient().newBuilder()
                    .build();

            Request.Builder request = new Request.Builder();
            request.url(url.build())
                    .method("POST", RequestBody.create("", null))
                    .addHeader("Authorization", authorization);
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
        return new HttpUrl.Builder()
                .scheme("https")
                .host("api.mailgun.net")
                .addPathSegment("v3")
                .addPathSegment("lists")
                .addPathSegment("info@email.itsmicah.io")
                .addPathSegment("members");
    }
}
