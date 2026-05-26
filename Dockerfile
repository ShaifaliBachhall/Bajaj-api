# Build stage
FROM maven:3.8.4-openjdk-17-slim AS build
COPY src /home/app/src
COPY pom.xml /home/app
RUN mvn -f /home/app/pom.xml clean package -DskipTests

# Package stage
FROM openjdk:17-jdk-slim
COPY --from=build /home/app/target/bfhl-api-1.0.0.jar /usr/local/lib/bfhl-api.jar
EXPOSE 8080
ENTRYPOINT ["java","-jar","/usr/local/lib/bfhl-api.jar"]
