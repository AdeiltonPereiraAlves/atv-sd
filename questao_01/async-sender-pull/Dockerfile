FROM maven:3.8.4-openjdk-11 AS build
WORKDIR /app

# Copy shared library and install it
COPY async-share /app/async-share
RUN mvn -f /app/async-share/pom.xml clean install

# Copy application and build
COPY async-sender-pull /app/async-sender-pull
RUN mvn -f /app/async-sender-pull/pom.xml clean package

FROM openjdk:11-jre-slim
WORKDIR /app
COPY --from=build /app/async-sender-pull/target/async-sender-pull-1.0-SNAPSHOT.jar app.jar
CMD ["java", "-cp", "app.jar", "ifpb.Main"]
