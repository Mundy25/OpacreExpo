## 1. Usamos una imagen de Java 21 (coincide con tu proyecto)
#FROM eclipse-temurin:21-jdk-alpine
#
#
#WORKDIR /app
#
#
#COPY target/modulo_produccion-0.0.1-SNAPSHOT.jar app.jar
#
#
#EXPOSE 8080
#
#
#ENTRYPOINT ["java", "-jar", "app.jar"]

FROM maven:3.9.6-eclipse-temurin-21 AS build
WORKDIR /app
COPY . .
RUN mvn clean package -DskipTests

FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
COPY --from=build /app/target/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]