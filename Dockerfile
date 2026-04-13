FROM maven:3.9.9-eclipse-temurin-8 AS build
WORKDIR /build
COPY pom.xml .
COPY src ./src
RUN mvn -B -DskipTests clean package

FROM quay.io/wildfly/wildfly:26.1.3.Final-jdk11
COPY --from=build /build/target/ROOT.war /opt/jboss/wildfly/standalone/deployments/ROOT.war
