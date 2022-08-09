FROM adoptopenjdk/openjdk11:alpine-jre

VOLUME /tmp
COPY target/app-0.0.1-SNAPSHOT.jar app.jar
COPY k8s/migrate.sh migrate.sh
COPY k8s/my.conf my.conf

RUN apk update
RUN apk upgrade
RUN apk add bash

ENV DB_USER=website-sql

ENV PORT=80
EXPOSE 80:8080

ENTRYPOINT ["java","-jar","/app.jar"]
