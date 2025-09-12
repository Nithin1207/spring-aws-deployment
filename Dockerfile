FROM amazoncorretto:21-alpine-jdk
COPY target/spring-boot-rest-0.0.1-SNAPSHOT.jar spring-boot-rest-0.0.1-SNAPSHOT.jar
EXPOSE 8080
ENTRYPOINT ["java","-jar","spring-boot-rest-0.0.1-SNAPSHOT.jar"]