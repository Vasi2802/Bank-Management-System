#base image for java
FROM eclipse-temurin:17-jdk

#info about who maintain
LABEL "org.opencontainers.image.authors"="eazybytes.com"

#Copy jar to the image
COPY target/accounts-0.0.1-SNAPSHOT.jar accounts-0.0.1-SNAPSHOT.jar

#execute application
ENTRYPOINT ["java","-jar","accounts-0.0.1-SNAPSHOT.jar"]

