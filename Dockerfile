FROM openjdk:26-oraclelinux8
ADD target/student-app-0.0.1-SNAPSHOT.jar /student-app-0.0.1-SNAPSHOT.jar
ENTRYPOINT ["java","-jar","/student-app-0.0.1-SNAPSHOT.jar"]