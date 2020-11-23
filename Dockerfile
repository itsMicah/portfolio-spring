FROM openjdk:8-jdk-alpine

VOLUME /tmp
COPY target/app.jar app.jar

RUN mkdir -p /data/upload/

ENV PORTFOLIO_UPLOAD_FOLDER /data/upload

EXPOSE 8080:8080

ENTRYPOINT ["java","-jar","/app.jar"]
