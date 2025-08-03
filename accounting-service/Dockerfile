FROM openjdk:17-jdk-slim
COPY target/accounting-service-*.jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]

# Stage 1: Build the Spring Boot app
FROM maven:3.9-eclipse-temurin-17 AS builder
COPY . /build
WORKDIR /build
RUN mvn clean package -DskipTests

# Stage 2: Build final image
FROM eclipse-temurin:17-jdk

# Download APM agent
ENV APM_AGENT_VERSION=1.46.0
RUN curl -L -o elastic-apm-agent.jar https://search.maven.org/remotecontent?filepath=co/elastic/apm/elastic-apm-agent/${APM_AGENT_VERSION}/elastic-apm-agent-${APM_AGENT_VERSION}.jar

# Copy Spring Boot app JAR
COPY --from=builder /build/target/*.jar app.jar

# Set up JVM options
ENV JAVA_TOOL_OPTIONS="-javaagent:/elastic-apm-agent.jar \
  -Delastic.apm.server_urls=http://apm-server:8200 \
  -Delastic.apm.service_name=accounting-service \
  -Delastic.apm.environment=local \
  -Delastic.apm.application_packages=vn.com.huylq.accountingservice"

ENTRYPOINT ["java", "-jar", "app.jar"]
