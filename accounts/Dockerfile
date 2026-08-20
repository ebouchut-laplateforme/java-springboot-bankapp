# Start with a base image containing Java runtime
FROM eclipse-temurin:17-jdk AS build

# Image maintainer
LABEL maintainer="Eric Bouchut"

# Add the application's jar to the container
COPY target/*.jar app.jar

# Document the port the application listens on
EXPOSE 8080

# Run the application
ENTRYPOINT ["java", "-jar" ,"/app.jar"]
