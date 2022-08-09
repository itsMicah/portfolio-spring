package com.itsMicah.app.configs;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.amazonaws.auth.AWSStaticCredentialsProvider;
import com.amazonaws.auth.BasicAWSCredentials;
import com.amazonaws.client.builder.AwsClientBuilder.EndpointConfiguration;
import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.AmazonS3ClientBuilder;

@Configuration
public class SpacesConfig {

    private String doSpaceKey = "DO008D4YNWJDPUNURYF3";

    private String doSpaceSecret = "k3hVYPYq+KiYKRhW4wsztFJeFpv/6EJbDfIjShYyamU";

    private String doSpaceEndpoint = "https://nyc3.digitaloceanspaces.com";

    private String doSpaceRegion = "nyc3";

    @Bean
    public AmazonS3 getS3() {
        BasicAWSCredentials creds = new BasicAWSCredentials(doSpaceKey, doSpaceSecret);
        return AmazonS3ClientBuilder.standard()
                .withEndpointConfiguration(new EndpointConfiguration(doSpaceEndpoint, doSpaceRegion))
                .withCredentials(new AWSStaticCredentialsProvider(creds)).build();
    }

}
