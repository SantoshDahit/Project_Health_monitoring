# 1단계: Gradle 빌드
FROM gradle:7.6-jdk17-alpine AS builder

WORKDIR /app
COPY . .

# jar 생성 (test 제외)
RUN gradle build -x test

# 2단계: 실행 전용
FROM eclipse-temurin:17-jdk AS runtime

#Redis 설치
RUN apt-get update && apt-get install -y redis-server && apt-get clean

# 비-root 유저 생성 (보안 강화)

RUN apt-get update && apt-get upgrade -y && \
    groupadd -r appgroup && useradd -r -g appgroup appuser
USER appuser

WORKDIR /app

# 실행에 필요한 jar만 복사
COPY --from=builder /app/build/libs/*.jar app.jar

# Redis + SpringBoot 동시 실행 스크립트
RUN echo '#!/bin/bash\n\
redis-server &\n\
sleep 3\n\
java -jar -Dspring.profiles.active=dev -Djava.net.preferIPv4Stack=true app.jar' > start.sh && chmod +x start.sh

ENTRYPOINT ["java", "-jar", "-Djava.net.preferIPv4Stack=true", "app.jar"]