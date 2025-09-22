# Stage 1: Build the project
FROM maven:3.8.4-openjdk-17 AS build

WORKDIR /app

# Copy only pom.xml first to cache dependencies
COPY pom.xml .
RUN mvn dependency:go-offline 

# Copy source code
COPY src ./src

# Build the application and skip tests
RUN mvn clean package -DskipTests

# Stage 2: Run the application
FROM openjdk:17-jdk-slim

WORKDIR /app

# Copy the built JAR file from the previous stage
COPY --from=build /app/target/foodiesapi-0.0.1-SNAPSHOT.jar .

# Expose port 8080
EXPOSE 8080

# Run the application
ENTRYPOINT ["java", "-jar", "/app/foodiesapi-0.0.1-SNAPSHOT.jar"]
