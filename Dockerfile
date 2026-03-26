#FROM openjdk:21-ea-1-jdk-slim
#COPY target/*.jar app.jar
#EXPOSE 8080:8080
#ENTRYPOINT ["java", "-jar", "app.jar"]
# Build stage
FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /bank_rest
COPY pom.xml .
RUN mvn dependency:go-offline
COPY src ./src
RUN mvn clean package -DskipTests

# Runtime stage
FROM eclipse-temurin:21-jre
WORKDIR /bank_rest
COPY --from=build /bank_rest/target/*.jar app.jar
COPY --from=build /bank_rest/src/main/resources /app/
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]