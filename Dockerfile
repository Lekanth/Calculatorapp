# Step 1: Build the application
FROM maven:3.9.6-eclipse-temurin-21 AS build
COPY . .
RUN mvn clean package -DskipTests

# Step 2: Run the application
FROM eclipse-temurin:21-jre
COPY --from=build /target/appli-0.0.1-SNAPSHOT.jar appli.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "appli.jar"]