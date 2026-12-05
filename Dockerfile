FROM eclipse-temurin:11-jre-jammy
WORKDIR /app
COPY target/hello-world-canary.jar app.jar
USER 10001
ENTRYPOINT ["java", "-jar", "app.jar"]
