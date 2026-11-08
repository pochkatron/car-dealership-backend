FROM eclipse-temurin:21-jre

WORKDIR /app

COPY order-service/build/libs/order-service.jar /app/order-service.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "/app/order-service.jar"]
