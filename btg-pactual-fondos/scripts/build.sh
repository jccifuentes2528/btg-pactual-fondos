#!/bin/bash

# Script de compilación para BTG Pactual Fondos

set -e

echo "=========================================="
echo "BTG Pactual Fondos - Build Script"
echo "=========================================="

cd backend

echo "Limpiando compilaciones anteriores..."
mvn clean

echo "Descargando dependencias..."
mvn dependency:resolve

echo "Compilando proyecto..."
mvn compile

echo "Ejecutando pruebas..."
mvn test

echo "Generando reporte de cobertura..."
mvn jacoco:report

echo "Empaquetando aplicación..."
mvn package -DskipTests

echo "=========================================="
echo "¡Compilación completada exitosamente!"
echo "=========================================="
echo "JAR disponible en: target/btg-pactual-fondos-1.0.0.jar"
echo "Reporte de cobertura: target/site/jacoco/index.html"
