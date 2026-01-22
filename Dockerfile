# Optional Dockerfile (Jib is preferred for reproducible small images)
FROM eclipse-temurin:21-jre-alpine AS runtime
RUN addgroup -S app && adduser -S app -G app
WORKDIR /app
COPY target/springboot-starter-template-0.0.1-SNAPSHOT.jar /app/app.jar
USER app
EXPOSE 8080
ENV JAVA_TOOL_OPTIONS="-XX:MaxRAMPercentage=75 -XX:+UseContainerSupport"
ENTRYPOINT ["java","-jar","/app/app.jar"]
