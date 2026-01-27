FROM maven:3.8.4-openjdk-11 AS build
WORKDIR /app

# Copy shared library and install it
COPY async-share /app/async-share
RUN mvn -f /app/async-share/pom.xml clean install

# Copy application and build
COPY async-serverapp /app/async-serverapp
RUN mvn -f /app/async-serverapp/pom.xml clean package

FROM openjdk:11-jre-slim
WORKDIR /app
COPY --from=build /app/async-serverapp/target/async-serverapp-1.0-SNAPSHOT.jar app.jar
CMD ["java", "-cp", "app.jar", "ifpb.Main"]
