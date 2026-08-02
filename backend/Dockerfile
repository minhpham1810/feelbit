# ---- Build stage ----
FROM gradle:8.10-jdk21 AS build
WORKDIR /app

# Cache dependencies first
COPY build.gradle settings.gradle ./
RUN gradle dependencies --no-daemon || true

COPY src ./src
RUN gradle bootJar --no-daemon -x test

# ---- Run stage ----
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app

RUN addgroup -S feelbit && adduser -S feelbit -G feelbit
USER feelbit

COPY --from=build /app/build/libs/*.jar app.jar

EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
