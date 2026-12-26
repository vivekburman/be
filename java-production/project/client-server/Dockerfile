# Multi-stage build: the `build` stage carries a full JDK and Maven (and
# every dependency jar Maven downloads) just to produce one artifact, the
# fat jar; none of that belongs in the image that actually runs in
# production. `COPY --from=build` takes only the one file the final stage
# needs, so the runtime image ships a JRE (no compiler, no build tool) and
# nothing else -- smaller, and a smaller attack surface.
FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app

# Copying just the POM first and resolving dependencies before the source
# ever enters the image lets Docker cache that (often slow) layer: it's
# only re-run when pom.xml itself changes, not on every source edit.
COPY pom.xml .
RUN mvn -B dependency:go-offline

COPY src ./src
RUN mvn -B -q package -DskipTests

FROM eclipse-temurin:17-jre AS runtime
WORKDIR /app
COPY --from=build /app/target/task-api-*.jar app.jar

EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
