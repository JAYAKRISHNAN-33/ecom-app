FROM eclipse-temurin:21-jdk

# Application folder inside container
WORKDIR /app

# Copy jar file
COPY target/*.jar app.jar

# Backend Port
EXPOSE 9090

# Start Spring Boot Application
ENTRYPOINT ["java","-jar","app.jar"]