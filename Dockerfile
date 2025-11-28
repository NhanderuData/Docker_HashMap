FROM openjdk:17-jdk-slim AS builder
WORKDIR /app
COPY src/Main.java .
RUN javac Main.java
FROM openjdk:17-jdk-slim
WORKDIR /app
COPY --from=builder /app/Main.class .
CMD ["java", "Main"]