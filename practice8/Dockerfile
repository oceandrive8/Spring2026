# ---- Stage 1: build on JDK 21 ----
FROM eclipse-temurin:21-jdk AS build
WORKDIR /workspace

# pom.xml and the Maven wrapper first: the dependency layer is cached
# and only rebuilt when pom.xml changes, not on every source edit
COPY mvnw pom.xml ./
COPY .mvn .mvn
RUN chmod +x mvnw && ./mvnw -B dependency:go-offline

COPY src src
# Tests are skipped: the Testcontainers tests need Docker, which isn't available inside a build
RUN ./mvnw -B -DskipTests package

# ---- Stage 2: run on JRE 21 ----
FROM eclipse-temurin:21-jre
WORKDIR /app

RUN groupadd --system app && useradd --system --gid app --no-create-home app

COPY --from=build /workspace/target/*.jar app.jar

USER app
EXPOSE 8080
ENTRYPOINT ["java", "-XX:MaxRAMPercentage=75", "-jar", "/app/app.jar"]