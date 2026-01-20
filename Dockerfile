FROM openjdk:17.0.2-jdk
 
WORKDIR /app
 
COPY target/project1doc-0.0.1.jar /app/NewMain.jar
 
ENTRYPOINT ["java","-jar","/app/NewMain.jar"]