# 1. Java 17 이미지를 베이스로 사용
FROM openjdk:17-jdk-slim

# 2. JAR 파일 복사
ARG JAR_FILE=build/libs/*.jar
COPY ${JAR_FILE} app.jar

# 3. 포트 개방
EXPOSE 8080

# 4. 실행 명령어
ENTRYPOINT ["java", "-jar", "/app.jar"]
