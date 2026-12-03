FROM amazoncorretto:25-alpine AS build-env
WORKDIR /app

COPY gradlew settings.gradle build.gradle ./
COPY gradle ./gradle
COPY application/build.gradle ./application/build.gradle
COPY entities/src/build.gradle ./entities/build.gradle
COPY repository/build.gradle ./repository/build.gradle
COPY usecases/build.gradle ./usecases/build.gradle
COPY web/build.gradle ./web/build.gradle

RUN chmod +x ./gradlew && ./gradlew dependencies --no-daemon || true

COPY application/src ./application/src
COPY entities/src ./entities/src
COPY repository/src ./repository/src
COPY usecases/src ./usecases/src
COPY web/src ./web/src

RUN ./gradlew :application:bootJar --no-daemon

FROM amazoncorretto:25-alpine
RUN mkdir -p /var/log/gc /app/tmp && chmod 777 /var/log/gc /app/tmp
WORKDIR /app

COPY --from=build-env /app/application/build/libs/application-1.0.0.jar /app/service.jar
ENV TZ=America/Sao_Paulo
ENV JAVA_OPTS="-Xms256m \
-Xmx512m \
-XX:MaxDirectMemorySize=128m \
-XX:MaxMetaspaceSize=256m \
-XX:NativeMemoryTracking=summary \
-XX:+UnlockExperimentalVMOptions \
-XX:+UseCompactObjectHeaders \
-XX:+UnlockDiagnosticVMOptions \
-XX:+UseG1GC \
-XX:+AlwaysPreTouch \
-XX:+UseStringDeduplication \
-XX:MaxGCPauseMillis=200 \
-XX:+UseContainerSupport \
-Djava.io.tmpdir=/app/tmp \
-XX:+HeapDumpOnOutOfMemoryError \
-XX:+ExitOnOutOfMemoryError \
-Xlog:gc*:file=/var/log/gc/gc.log:time,uptime,level,tags:filecount=5,filesize=10M"

EXPOSE 8080
ENTRYPOINT ["sh", "-c", "exec java $JAVA_OPTS -Djava.security.egd=file:/dev/./urandom -jar /app/service.jar"]

ARG BUILDID
ARG COMMIT
ARG BRANCH

ENV BUILD_ID=${BUILDID}
ENV COMMIT_SHA=${COMMIT}
ENV COMMIT_BRANCH=${BRANCH}