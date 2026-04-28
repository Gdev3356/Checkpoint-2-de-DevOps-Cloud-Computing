# Build
FROM maven:3.9-eclipse-temurin-21 AS builder
WORKDIR /app

COPY pom.xml .
RUN mvn dependency:go-offline

COPY src ./src
RUN mvn clean package -DskipTests

# Run
FROM eclipse-temurin:21-jre
WORKDIR /app

COPY --from=builder /app/target/*.jar app.jar

# Configurações de conexão baseadas no seu application.properties
# O host "mysql-db" deve ser o nome do container do banco na rede Docker
ENV SPRING_DATASOURCE_URL=jdbc:mysql://mysql-db:3306/db_check?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC
ENV SPRING_DATASOURCE_USERNAME=user_app
ENV SPRING_DATASOURCE_PASSWORD=@Fiap2tds2026

# Expõe a porta padrão da aplicação
EXPOSE 8080

# Comando para iniciar a aplicação
ENTRYPOINT ["java", "-jar", "app.jar"]
