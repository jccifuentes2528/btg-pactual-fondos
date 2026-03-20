
# BTG Pactual Fondos: Gesti®Æn de Inversiones Inteligente

## ?? ?Qu®¶ es este proyecto?

Esta es una plataforma de **backend robusta** dise?ada para la gesti®Æn automatizada de fondos de inversi®Æn. Construida sobre **Java 21**, **Spring Boot 3.2 (WebFlux)** y **MongoDB**, la soluci®Æn utiliza una **arquitectura hexagonal con enfoque DDD (Domain-Driven Design)**. 

El objetivo principal es empoderar al cliente final, permiti®¶ndole suscribirse, cancelar y monitorear sus fondos de inversi®Æn de forma aut®Ænoma, segura y sin fricciones, eliminando la necesidad de intermediarios para operaciones b®¢sicas.

## ??? Arquitectura y Dise?o

Para garantizar la mantenibilidad y escalabilidad, hemos implementado una **Arquitectura Hexagonal**. Esto nos permite desacoplar la l®Ægica de negocio de las herramientas externas (bases de datos, APIs de mensajer®™a, etc.).


- ***Autenticacion JWT** con tres roles: CLIENTE, ASESOR, ADMIN
- ***Gestion de Fondos**: Suscripcion y cancelacion con validacion de saldo
- ***Historial de Transacciones**: Registro completo de todas las operaciones
- ***Notificaciones Configurables**: Email y SMS segun preferencia del usuario
- ***API REST Documentada**: Swagger/OpenAPI 3.0
- ***Seguridad**: Encriptacion BCrypt, JWT, CORS configurado
- ***Pruebas**: 90%+ cobertura con JUnit5, Mockito, TestContainers
- ***Infraestructura**: Docker, CloudFormation, AWS Lightsail ready

btg-pactual-fondos/
©¿©§©§ backend/
©¶   ©¿©§©§ src/main/java/com/btg/pactual/
©¶   ©¶   ©¿©§©§ domain/              # Capa de dominio (DDD)
©¶   ©¶   ©¶   ©¿©§©§ entity/          # Entidades
©¶   ©¶   ©¶   ©¿©§©§ valueobject/     # Value Objects
©¶   ©¶   ©¶   ©¿©§©§ port/            # Puertos (interfaces)
©¶   ©¶   ©¶   ©∏©§©§ exception/       # Excepciones de dominio
©¶   ©¶   ©¿©§©§ application/         # Capa de aplicacion
©¶   ©¶   ©¶   ©¿©§©§ dto/              # Data Transfer Objects
©¶   ©¶   ©¶   ©¿©§©§ mapper/          # Mappers
©¶   ©¶   ©¶   ©∏©§©§ service/         # Servicios de casos de uso
©¶   ©¶   ©¿©§©§ infrastructure/      # Capa de infraestructura
©¶   ©¶   ©¶   ©¿©§©§ persistence/     # Repositorios MongoDB
©¶   ©¶   ©¶   ©¿©§©§ security/        # JWT, Seguridad
©¶   ©¶   ©¶   ©¿©§©§ notification/    # Email, SMS
©¶   ©¶   ©¶   ©∏©§©§ exception/       # Manejo global de excepciones
©¶   ©¶   ©∏©§©§ presentation/        # Capa de presentacion
©¶   ©¶       ©¿©§©§ controller/      # Controladores REST
©¶   ©¶       ©∏©§©§ config/          # Configuracion (Swagger, CORS)
©¶   ©¿©§©§ pom.xml                  # Dependencias Maven
©¶   ©∏©§©§ Dockerfile               # Imagen Docker
©¿©§©§ docker-compose.yml           # Orquestacion de servicios
©¿©§©§ cloudformation/
©¶   ©∏©§©§ template.yaml            # Template AWS CloudFormation
©¿©§©§ lightsail-setup.sh           # Script de setup para Lightsail
©∏©§©§ README.md                    # Este archivo


## * Inicio Rapido

### Requisitos Previos

- Java 21+
- Maven 3.9+
- Docker y Docker Compose
- Git

### Desarrollo Local

bash
# 1. Clonar repositorio
git clone https://github.com/user/btg-pactual-fondos.git
cd btg-pactual-fondos

# 2. Iniciar servicios con Docker Compose
docker-compose up -d

# 3. Esperar a que MongoDB este listo (30 segundos)
sleep 30

# 4. Acceder a la aplicacion
# Backend: http://localhost:8080/api
# Swagger UI: http://localhost:8080/api/swagger-ui.html
# MongoDB: localhost:27017


### Compilar y Ejecutar Localmente (en caso que docker Genere errores o para ejecutar local)

bash
# Compilar
cd backend
mvn clean package

# Ejecutar
java -jar target/btg-pactual-fondos-1.0.0.jar


##  Datos Iniciales ##

### Fondos Predefinidos

| ID | Nombre | Monto Minimo | Categoria |
|---|---|---|---|
| 1 | FPV_BTG_PACTUAL_RECAUDADORA | COP $75.000 | FPV |
| 2 | FPV_BTG_PACTUAL_ECOPETROL | COP $125.000 | FPV |
| 3 | DEUDAPRIVADA | COP $50.000 | FIC |
| 4 | FDO-ACCIONES | COP $250.000 | FIC |
| 5 | FPV_BTG_PACTUAL_DINAMICA | COP $100.000 | FPV |

### Usuarios de Prueba para crear 


Email: cliente@btg.com
Password: Client123!
Rol: CLIENTE
Saldo Inicial: COP $500.000

Email: asesor@btg.com
Password: Asesor123!
Rol: ASESOR

Email: admin@btg.com
Password: Admin123!
Rol: ADMIN

### Autenticacion

#### Registro de Usuario
bash
POST /api/v1/auth/register
Content-Type: application/json

{
  "email": "newuser@example.com",
  "password": "SecurePassword123!",
  "fullName": "John Doe",
  "phoneNumber": "+573001234567"
}


#### Login
bash
POST /api/v1/auth/login
Content-Type: application/json

{
  "email": "cliente@btg.com",
  "password": "Client123!"
}

# Response
{
  "accessToken": "eyJhbGciOiJIUzUxMiJ9...",
  "refreshToken": "eyJhbGciOiJIUzUxMiJ9...",
  "tokenType": "Bearer",
  "expiresIn": 86400,
  "user": {
    "id": "...",
    "email": "cliente@btg.com",
    "fullName": "Cliente Test",
    "role": "CLIENTE",
    "balance": 500000,
    "active": true
  }
}


#### Obtener Usuario Actual
bash
GET /api/v1/auth/me
Authorization: Bearer {accessToken}


### Fondos

#### Listar Todos los Fondos
bash
GET /api/v1/funds


#### Obtener Fondo por ID
bash
GET /api/v1/funds/{fundId}


#### Obtener Fondos por Categoria
bash
GET /api/v1/funds/category/{category}
# category: FPV, FIC


### Transacciones

#### Suscribirse a un Fondo
bash
POST /api/v1/transactions/subscribe
Authorization: Bearer {accessToken}
Content-Type: application/json

{
  "fundId": "507f1f77bcf86cd799439001",
  "notificationChannel": "EMAIL"  # EMAIL, SMS, BOTH, NONE
}

# Response
{
  "id": "...",
  "userId": "...",
  "fundId": "507f1f77bcf86cd799439001",
  "fundName": "FPV_BTG_PACTUAL_RECAUDADORA",
  "type": "SUSCRIPCION",
  "amount": 75000,
  "status": "COMPLETADA",
  "createdAt": "2026-03-19T22:30:00"
}


#### Cancelar Suscripcion
bash
DELETE /api/v1/transactions/{fundId}
Authorization: Bearer {accessToken}


#### Obtener Historial de Transacciones
bash
GET /api/v1/transactions/history
Authorization: Bearer {accessToken}


#### Obtener Transaccion por ID
bash
GET /api/v1/transactions/{transactionId}


##  Pruebas

### Ejecutar Todas las Pruebas
bash
cd backend
mvn test


### Ejecutar Pruebas con Cobertura
bash
mvn clean test jacoco:report
# Reporte disponible en: target/site/jacoco/index.html


### Pruebas Incluidas

- **Unit Tests**: 50+ pruebas de entidades, value objects y servicios
- **Integration Tests**: 15+ pruebas con TestContainers para MongoDB
- **Security Tests**: Validacion de JWT, roles y autenticacion
- **Contract Tests**: Validacion de DTOs y mappers

##  Despliegue

### Docker Local

bash
# Construir imagen
docker build -t btg-pactual-fondos:latest ./backend

# Ejecutar con docker-compose
docker-compose up -d

# Ver logs
docker-compose logs -f backend

# Detener servicios
docker-compose down


### AWS Lightsail

bash
# 1. Conectarse a la instancia Lightsail por SSH
ssh -i your-key.pem ubuntu@your-lightsail-ip

# 2. Ejecutar script de setup
curl -O https://raw.githubusercontent.com/user/btg-pactual-fondos/main/lightsail-setup.sh
chmod +x lightsail-setup.sh
./lightsail-setup.sh

# 3. Acceder a la aplicacion
# Backend: http://your-lightsail-ip:8080/api
# Swagger: http://your-lightsail-ip:8080/api/swagger-ui.html


### AWS CloudFormation

bash
# Crear stack
aws cloudformation create-stack \
  --stack-name btg-pactual-fondos \
  --template-body file://cloudformation/template.yaml \
  --parameters ParameterKey=KeyName,ParameterValue=your-key-pair

# Obtener outputs
aws cloudformation describe-stacks \
  --stack-name btg-pactual-fondos \
  --query 'Stacks[0].Outputs'

# Eliminar stack
aws cloudformation delete-stack --stack-name btg-pactual-fondos


##  Seguridad

### Autenticacion
- **JWT (JSON Web Tokens)** para autenticacion stateless
- **BCrypt** para encriptacion de contrase?as
- **Tokens con expiracion**: 24 horas (access), 7 dias (refresh)

### Autorizacion
- **Role-Based Access Control (RBAC)** con tres roles
- **CLIENTE**: Acceso a sus propios fondos y transacciones
- **ASESOR**: Acceso a informacion de clientes
- **ADMIN**: Acceso completo al sistema

### Validacion
- **CORS** configurado para desarrollo
- **Validacion de entrada** con Jakarta Validation
- **Manejo global de excepciones**
- **Encriptacion de datos sensibles**

## üìù Reglas de Negocio

1. **Saldo Inicial**: Cada cliente comienza con COP $500.000
2. **Monto Minimo por Fondo**: Cada fondo tiene un monto minimo especifico
3. **Suscripcion**: Se valida saldo disponible antes de suscribirse
4. **Cancelacion**: Se devuelve el monto de vinculacion al saldo del cliente
5. **Transacciones √önicas**: Cada transaccion tiene un ID unico
6. **Notificaciones**: Configurables por usuario (Email, SMS, Ambas, Ninguna)

### Logs
bash
# Ver logs en tiempo real
docker-compose logs -f backend

# Archivo de logs
docker exec btg-pactual-backend tail -f /app/logs/application.log


## Desarrollo
### Agregar Nueva Funcionalidad

1. **Definir en el Dominio**: Crear entidades y value objects
2. **Crear Puertos**: Definir interfaces en `domain/port/`
3. **Implementar Servicios**: Logica de negocio en `application/service/`
4. **Adaptar Infraestructura**: Implementar puertos en `infrastructure/`
5. **Exponer en API**: Crear controladores en `presentation/controller/`
6. **Escribir Pruebas**: Unit tests y integration tests

## üìö Documentacion

- **Swagger/OpenAPI**: http://localhost:8080/api/swagger-ui.html
- **JavaDoc**: Generar con `mvn javadoc:javadoc`
- **Architecture Decision Records**: Ver `docs/adr/`

## Troubleshooting

### MongoDB no inicia
bash
docker-compose down -v
docker-compose up -d


### Puerto 8080 en uso
bash
# Cambiar puerto en docker-compose.yml
# O liberar el puerto
lsof -ti:8080 | xargs kill -9


### Error de conexion a MongoDB
bash
# Verificar que MongoDB esta listo
docker-compose exec mongodb mongosh --eval "db.adminCommand('ping')"