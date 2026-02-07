FROM maven:3.9.9-eclipse-temurin-21 AS builder
WORKDIR /app

COPY pom.xml .
RUN mvn dependency:go-offline -B

COPY src ./src
RUN mvn clean package -DskipTests

FROM eclipse-temurin:21-jdk-alpine AS runner
VOLUME /tmp
ARG JAVA_OPTS
ENV JAVA_OPTS=$JAVA_OPTS
WORKDIR /app

# Copy the Spring Boot JAR (now executable)
COPY --from=builder /app/target/school-0.0.1-SNAPSHOT.jar ./app.jar

EXPOSE 5050
ENTRYPOINT ["sh", "-c", "exec java $JAVA_OPTS -jar app.jar"]
