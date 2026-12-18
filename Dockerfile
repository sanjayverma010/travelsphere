# Stage 1: Build application with Maven and Eclipse Temurin JDK 21
FROM eclipse-temurin:21-jdk-alpine AS builder

WORKDIR /build

# Copy Maven Wrapper & POM first for dependency caching
COPY pom.xml .
COPY .mvn .mvn
COPY mvnw .

RUN chmod +x mvnw
# Download dependencies
RUN ./mvnw dependency:go-offline -B || true

# Copy source code and frontend
COPY src ./src

# Package application (skipping tests during image assembly; verified in CI)
RUN ./mvnw clean package -DskipTests -B

# Stage 2: Minimal Production Runtime
FROM eclipse-temurin:21-jre-alpine AS runner

WORKDIR /app

# Add non-root system user for security
RUN addgroup -S travelsphere && adduser -S travelsphere -G travelsphere

# Copy built JAR from builder
COPY --from=builder /build/target/travelsphere-*.jar app.jar

RUN chown -R travelsphere:travelsphere /app
USER travelsphere

EXPOSE 8080

HEALTHCHECK --interval=30s --timeout=5s --start-period=25s --retries=3 \
  CMD wget -qO- http://localhost:8080/actuator/health || exit 1

ENV JAVA_OPTS="-XX:+UseG1GC -XX:MaxRAMPercentage=75.0 -Djava.security.egd=file:/dev/./urandom"
ENV SPRING_PROFILES_ACTIVE="prod"

ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar app.jar"]
