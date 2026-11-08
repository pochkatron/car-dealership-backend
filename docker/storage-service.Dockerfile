FROM eclipse-temurin:21-jre

WORKDIR /app

COPY storage-service/build/libs/storage-service.jar /app/storage-service.jar

EXPOSE 8082 9090

ENTRYPOINT ["java", "-jar", "/app/storage-service.jar"]
