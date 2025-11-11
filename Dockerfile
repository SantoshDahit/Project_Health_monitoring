# 1단계: Gradle 빌드
FROM gradle:7.6.0-jdk17 AS builder

WORKDIR /app
COPY . .

# jar 생성 (test 제외)
RUN chmod +x ./gradlew
RUN ./gradlew build -x test

# 2단계: 실행 전용
FROM eclipse-temurin:17-jdk AS runtime

# 비-root 유저 생성 (보안 강화)
RUN apt-get update && apt-get upgrade -y && \
    groupadd -r appgroup && useradd -r -g appgroup appuser
USER appuser

WORKDIR /app

# 실행에 필요한 jar만 복사
COPY --from=builder /app/build/libs/*.jar app.jar

# Spring Boot 실행 명령
ENTRYPOINT ["java", "-jar", "-Dspring.profiles.active=dev", "-Djava.net.preferIPv4Stack=true", "app.jar"]