# Dockerfile vulnerable para IaC
FROM openjdk:8-jdk-alpine

# Vulnerabilidad: uso de usuario root
USER root

# Vulnerabilidad: copia todo el contexto (puede incluir secretos)
COPY . /app
WORKDIR /app

# Vulnerabilidad: expone todos los puertos
EXPOSE 8080 80 443

# Vulnerabilidad: sin variables de entorno seguras
ENV DB_USER=sa
ENV DB_PASS=

# Vulnerabilidad: sin verificación de integridad de dependencias
RUN apk add --no-cache maven

CMD ["sh", "-c", "mvn clean package && java -jar target/inventario-vulnerable-1.0-SNAPSHOT.war"]

