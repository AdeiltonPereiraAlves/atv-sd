FROM maven:3.8.4-openjdk-11 AS build
WORKDIR /app

COPY proto /app/proto
RUN mvn -f /app/proto/pom.xml clean install

COPY sender /app/sender
RUN mvn -f /app/sender/pom.xml clean package

FROM openjdk:11-jre-slim
WORKDIR /app
COPY --from=build /app/sender/target/sender-1.0-SNAPSHOT.jar app.jar
CMD ["java", "-cp", "app.jar", "ifpb.grpc.Main"]
