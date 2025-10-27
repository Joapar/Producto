# Imagen base con Java 17 
FROM openjdk:17-jdk-slim

ARG JAR_FILE=target/proyecto_docker-0.0.1-SNAPSHOT.jar

# Copia el JAR al contenedor 
COPY ${JAR_FILE} proyecto.jar

# Puerto del servidor 
EXPOSE 8080

# Ejecutar la app 
ENTRYPOINT ["java", "-jar", "proyecto.jar"]