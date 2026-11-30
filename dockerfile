FROM eclipse-temurin:21-jre

WORKDIR /app

COPY easyway.jar app.jar

ENV SPRING_PROFILES_ACTIVE=demo

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]