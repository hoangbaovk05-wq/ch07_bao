FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn -B clean package

FROM tomcat:9.0-jdk17-temurin
COPY --from=build /app/target/ROOT.war /usr/local/tomcat/webapps/ROOT.war
RUN sed -i '0,/<Connector port="8080"/s//<Connector address="0.0.0.0" port="${port}"/' "$CATALINA_HOME/conf/server.xml"
EXPOSE 8080
CMD ["sh", "-c", "export CATALINA_OPTS=\"$CATALINA_OPTS -Dport=${PORT:-8080}\"; exec catalina.sh run"]
