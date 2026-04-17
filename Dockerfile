FROM openjdk:17-oracle
COPY target/leave-app-1.0.jar app.jar
ENTRYPOINT ["java", "-jar", "/app.jar"]
