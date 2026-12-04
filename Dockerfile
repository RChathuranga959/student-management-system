# Stage 1: Build and test
FROM maven:3.9-eclipse-temurin-17-alpine AS build

WORKDIR /app

COPY pom.xml .
COPY src ./src

RUN mvn -B clean package

# Stage 2: Runtime
FROM eclipse-temurin:17-jre-noble

WORKDIR /app

RUN groupadd -r appgroup && \
    useradd -r -g appgroup appuser

COPY --from=build /app/target/student-management-1.0.0.jar app.jar

USER appuser

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
