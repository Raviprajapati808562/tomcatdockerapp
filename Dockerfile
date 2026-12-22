FROM tomcat:11-jdk17

RUN rm -rf /usr/local/tomcat/webapps/*

COPY target/Car-API-App.war \
     /usr/local/tomcat/webapps/CarApiA.war

EXPOSE 8080