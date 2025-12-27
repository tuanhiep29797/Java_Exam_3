FROM openjdk:26-ea-21-jdk-slim-trixie
LABEL authors="KaiSser"

RUN mkdir "/app"
ADD . /app
WORKDIR /app/src/
RUN javac -d ../classes Main.java

ENTRYPOINT ["java", "-cp", "../classes", "Main"]