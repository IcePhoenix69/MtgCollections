FROM eclipse-temurin:21-jre-jammy
LABEL authors="m.ventura"
EXPOSE 8080
COPY build/libs/MtgCollections-0.0.1-SNAPSHOT.jar app.jar
ENTRYPOINT ["java","-jar","/app.jar"]