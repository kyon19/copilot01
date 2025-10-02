#!/bin/zsh
# Script para compilar y empaquetar el proyecto Java web vulnerable

set -e

# 1. Crear carpeta lib y descargar dependencias si no existen
mkdir -p lib
if [[ ! -f lib/h2.jar ]]; then
  echo "Descargando H2..."
  curl -L -o lib/h2.jar https://repo1.maven.org/maven2/com/h2database/h2/2.2.224/h2-2.2.224.jar
fi
if [[ ! -f lib/servlet-api.jar ]]; then
  echo "Descargando Servlet API..."
  curl -L -o lib/servlet-api.jar https://repo1.maven.org/maven2/jakarta/servlet/jakarta.servlet-api/5.0.0/jakarta.servlet-api-5.0.0.jar
fi

# 2. Compilar los servlets
mkdir -p build
javac -cp "lib/*" -d build src/*.java

# 3. Copiar clases compiladas a la estructura del WAR
mkdir -p webapp/WEB-INF/classes
cp -r build/* webapp/WEB-INF/classes/

# 4. Empaquetar el WAR
cd webapp
jar -cvf ../copilotjetbarins01.war *
cd ..

echo "\nWAR generado: copilotjetbarins01.war"
echo "Copia este archivo a la carpeta webapps de Tomcat y arranca el servidor."

