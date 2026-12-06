FROM eclipse-temurin:11-jre-jammy
WORKDIR /app
# New Relic Java agent + API (keep in sync with newrelic.version in pom.xml).
# Fetched here rather than by Maven, so a Build Intelligence cache hit can never leave them out.
ADD https://repo1.maven.org/maven2/com/newrelic/agent/java/newrelic-agent/9.6.0/newrelic-agent-9.6.0.jar /app/newrelic/newrelic.jar
ADD https://repo1.maven.org/maven2/com/newrelic/agent/java/newrelic-api/9.6.0/newrelic-api-9.6.0.jar /app/lib/newrelic-api-9.6.0.jar
COPY target/hello-world-canary.jar app.jar
EXPOSE 80
# The agent is attached only when the task definition provides a license key,
# so the same image still runs anywhere without New Relic.
ENTRYPOINT ["sh", "-c", "if [ -n \"$NEW_RELIC_LICENSE_KEY\" ]; then exec java -javaagent:/app/newrelic/newrelic.jar -jar app.jar; else exec java -jar app.jar; fi"]
