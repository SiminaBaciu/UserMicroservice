FROM eclipse-temurin:17-jre-alpine

WORKDIR /app
COPY target/DS2023_30441_Baciu_Simina_Assignment_1-1.0-SNAPSHOT.jar app.jar

EXPOSE 8081
ENTRYPOINT ["java", "-jar", "app.jar"]
