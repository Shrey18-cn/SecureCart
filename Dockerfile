FROM maven:3.9.9-eclipse-temurin-21 AS build

WORKDIR /app
COPY pom.xml .
COPY src ./src

RUN mvn clean package -DskipTests

FROM tomcat:10.1-jdk21-temurin-noble

RUN chown -R 1001:0 /usr/local/tomcat \
    && chmod -R g+rX /usr/local/tomcat

COPY --from=build /app/target/securecart.war /usr/local/tomcat/webapps/ROOT.war

USER 1001

EXPOSE 8080

CMD ["catalina.sh", "run"]
