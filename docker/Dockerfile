FROM registry.access.redhat.com/ubi10/openjdk-25:latest AS builder

USER root

WORKDIR /application

COPY target/*.jar app.jar
RUN java -Djarmode=tools -jar app.jar extract --layers --launcher

FROM registry.access.redhat.com/ubi10/ubi-minimal:latest

# Minimal installation, always with the latest security updates
RUN microdnf update -y && \
    microdnf install --setopt=install_weak_deps=0 --setopt=tsflags=nodocs java-25-openjdk-headless shadow-utils -y && \
    microdnf clean all && \
    rm -rf /var/cache/yum

WORKDIR /opt/app

RUN groupadd --system javauser && useradd -s /usr/sbin/nologin -g javauser -M javauser

COPY --from=builder --chown=javauser:javauser application/app/dependencies/ ./
COPY --from=builder --chown=javauser:javauser application/app/spring-boot-loader/ ./
COPY --from=builder --chown=javauser:javauser application/app/snapshot-dependencies/ ./
COPY --from=builder --chown=javauser:javauser application/app/application/ ./
COPY --chown=javauser:javauser target/spa ./BOOT-INF/classes/static

USER javauser

ENTRYPOINT ["java", "org.springframework.boot.loader.launch.JarLauncher"]
