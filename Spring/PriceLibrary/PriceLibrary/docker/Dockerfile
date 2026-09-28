#FROM openjdk:17
FROM eclipse-temurin:17-jre

ARG APP_JAR=*app.jar

COPY ${APP_JAR} app.jar

ENTRYPOINT ["java","-jar","app.jar"]

EXPOSE 8080