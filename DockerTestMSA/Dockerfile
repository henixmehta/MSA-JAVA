# Use OpenJDK 21 as the base image
FROM openjdk:21-jdk-slim

# Copy Payara Micro JAR to the container
COPY payara-micro.jar /opt/payara-micro.jar

# Copy your WAR file into the container
COPY DockerTest1/artifact/DockerTest1.war /opt/payara/DockerTest1.war

# Expose port 8080 for the container
EXPOSE 8080

# Command to run Payara Micro with your WAR file
CMD ["java", "-jar", "/opt/payara-micro.jar", "--deploy", "/opt/payara/DockerTest1.war"]
