FROM maven:3-amazoncorretto-25 AS build-env
WORKDIR /app
COPY --chown=gradle:gradle . .
RUN gradle clean build --no-daemon

FROM amazoncorretto:25-alpine
RUN mkdir -p /var/log/gc /app/tmp && chmod 777 /var/log/gc /app/tmp
WORKDIR /app
COPY --from=build-env /app/target/*.jar /app/service.jar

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