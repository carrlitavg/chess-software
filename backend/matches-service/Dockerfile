FROM maven:3-eclipse-temurin-27 AS build
WORKDIR /chess-software
COPY . .
RUN mvn -q -pl backend/matches-service -am package -DskipTests

FROM eclipse-temurin:27-jre
COPY --from=build /chess-software/backend/matches-service/target/app.jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]
