FROM maven:3.9.9-eclipse-temurin-21-alpine AS build
WORKDIR /workspace
COPY pom.xml .
COPY src ./src
RUN mvn -B -DskipTests package

FROM eclipse-temurin:21-jre-alpine
RUN apk upgrade --no-cache && addgroup -g 1001 -S appgroup && adduser -u 1001 -S appuser -G appgroup
WORKDIR /app
COPY --from=build /workspace/target/autopilot-springboot-demo-1.0.0.jar /app/app.jar
RUN chown -R 1001:1001 /app
USER 1001:1001
EXPOSE 8080
ENTRYPOINT ["java","-jar","/app/app.jar"]
