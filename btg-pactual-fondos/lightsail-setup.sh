#!/bin/bash

# BTG Pactual Fondos - AWS Lightsail Setup Script
# Este script configura e inicia la aplicación en AWS Lightsail

set -e

echo "=========================================="
echo "BTG Pactual Fondos - Lightsail Setup"
echo "=========================================="

# Actualizar sistema
echo "Actualizando sistema..."
sudo apt-get update
sudo apt-get upgrade -y

# Instalar Docker
echo "Instalando Docker..."
sudo apt-get install -y docker.io
sudo systemctl start docker
sudo systemctl enable docker
sudo usermod -aG docker $USER

# Instalar Docker Compose
echo "Instalando Docker Compose..."
sudo curl -L "https://github.com/docker/compose/releases/latest/download/docker-compose-$(uname -s)-$(uname -m)" -o /usr/local/bin/docker-compose
sudo chmod +x /usr/local/bin/docker-compose

# Instalar Git
echo "Instalando Git..."
sudo apt-get install -y git

# Crear directorio de aplicación
echo "Creando directorio de aplicación..."
mkdir -p /opt/btg-pactual
cd /opt/btg-pactual

# Clonar repositorio
echo "Clonando repositorio..."
git clone https://github.com/user/btg-pactual-fondos.git .

# Crear archivo .env
echo "Creando archivo de configuración..."
cat > .env << EOF
MONGODB_URI=mongodb://admin:admin123@mongodb:27017/btg-pactual?authSource=admin
SERVER_PORT=8080
JWT_SECRET=your-secret-key-change-in-production-min-32-chars
SPRING_PROFILES_ACTIVE=dev
EMAIL_NOTIFICATION_ENABLED=false
SMS_NOTIFICATION_ENABLED=false
EOF

# Iniciar servicios
echo "Iniciando servicios con Docker Compose..."
sudo docker-compose up -d

# Esperar a que los servicios estén listos
echo "Esperando a que los servicios estén listos..."
sleep 30

# Verificar estado
echo "Verificando estado de los servicios..."
sudo docker-compose ps

echo "=========================================="
echo "¡Instalación completada!"
echo "=========================================="
echo "Backend disponible en: http://localhost:8080/api"
echo "Swagger UI disponible en: http://localhost:8080/api/swagger-ui.html"
echo "MongoDB disponible en: localhost:27017"
echo ""
echo "Usuarios de prueba:"
echo "  Email: cliente@btg.com"
echo "  Password: Client123!"
echo ""
echo "Para ver los logs:"
echo "  sudo docker-compose logs -f backend"
echo ""
echo "Para detener los servicios:"
echo "  sudo docker-compose down"
