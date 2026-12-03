
# Transferencias Bancarias — Spring Boot

API REST para la administración de cuentas bancarias y el procesamiento de transferencias monetarias, desarrollada con Java 8, Spring Boot y MySQL.

El proyecto implementa reglas de negocio bancarias, transacciones, control de concurrencia, idempotencia, seguridad, integración bancaria simulada y procesamiento masivo mediante Spring Batch.

![Java](https://img.shields.io/badge/Java-8-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-2.7.18-brightgreen)
![MySQL](https://img.shields.io/badge/MySQL-8.0-blue)
![Maven](https://img.shields.io/badge/Maven-3.9.16-red)
![Docker](https://img.shields.io/badge/Docker-Enabled-blue)
![Tests](https://img.shields.io/badge/Tests-77%20passed-success)
![Postman](https://img.shields.io/badge/Postman-20%20passed-orange)
![Version](https://img.shields.io/badge/Version-v0.6.0-blue)
![Status](https://img.shields.io/badge/Status-En%20desarrollo-yellow)

> Proyecto de portafolio y aprendizaje. No está destinado al procesamiento de operaciones bancarias reales.

---

## 1. Índice

- [Objetivo](#2-objetivo)
- [Funcionalidades](#3-funcionalidades)
- [Tecnologías](#4-tecnologías)
- [Arquitectura](#5-arquitectura)
- [Estructura del proyecto](#6-estructura-del-proyecto)
- [Modelo de datos](#7-modelo-de-datos)
- [Instalación](#8-instalación-y-configuración)
- [Ejecución](#9-ejecución-del-proyecto)
- [API REST](#10-api-rest)
- [Reglas de negocio](#11-reglas-de-negocio)
- [Transacciones](#12-transacciones-y-rollback)
- [Concurrencia](#13-control-de-concurrencia)
- [Idempotencia](#14-idempotencia)
- [Seguridad](#15-spring-security)
- [Integración bancaria](#16-integración-bancaria-simulada)
- [Spring Batch](#17-spring-batch)
- [Manejo de errores](#18-manejo-de-errores)
- [Pruebas automatizadas](#19-pruebas-automatizadas)
- [Postman](#20-pruebas-con-postman)
- [SQL](#21-consultas-y-auditoría-sql)
- [Buenas prácticas](#22-buenas-prácticas)
- [Solución de problemas](#23-solución-de-problemas)
- [Roadmap](#24-roadmap)
- [Versiones](#25-historial-de-versiones)
- [Glosario](#26-glosario)
- [Autoría](#27-autoría)

---

## 2. Objetivo

Desarrollar una aplicación backend que simule operaciones bancarias utilizando herramientas y prácticas comunes en el desarrollo profesional de software.

Los objetivos principales son:

- Construir servicios REST.
- Implementar una arquitectura por capas.
- Administrar cuentas bancarias.
- Procesar transferencias monetarias.
- Aplicar reglas de negocio.
- Garantizar la consistencia de los datos.
- Implementar transacciones y rollback.
- Evitar transferencias duplicadas.
- Controlar operaciones concurrentes.
- Proteger endpoints mediante autenticación y autorización.
- Simular la comunicación con un sistema bancario externo.
- Procesar operaciones masivas mediante archivos CSV.
- Implementar pruebas unitarias y de integración.
- Preparar la aplicación para herramientas de calidad y CI/CD.
- Integrar posteriormente una interfaz frontend con Open Cells.

---

## 3. Funcionalidades

### Administración de cuentas

- Registro de cuentas bancarias.
- Consulta de cuentas.
- Consulta de cuentas por identificador.
- Validación de datos obligatorios.
- Validación de números de cuenta únicos.
- Inicialización del saldo en cero.
- Restricción de creación de cuentas a administradores.

### Transferencias bancarias

- Transferencias entre cuentas existentes.
- Validación del importe.
- Validación de saldo disponible.
- Prevención de transferencias hacia la misma cuenta.
- Actualización del saldo de origen y destino.
- Registro de operaciones procesadas.
- Consulta del historial de transferencias.
- Prevención de operaciones duplicadas.
- Control de concurrencia.
- Integración bancaria simulada.

### Seguridad

- Autenticación HTTP Basic.
- Autorización basada en roles.
- Protección de endpoints.
- Contraseñas codificadas mediante BCrypt.
- Configuración de credenciales mediante variables de entorno.

### Procesamiento masivo

- Lectura de archivos CSV.
- Validación de registros.
- Procesamiento mediante Spring Batch.
- Omisión de registros inválidos.
- Registro de errores mediante logs.
- Recuperación de ejecuciones fallidas.
- Prevención de duplicados durante reprocesamientos.
- Consulta de resultados de ejecución.

### Calidad y pruebas

- Pruebas unitarias.
- Pruebas de integración.
- Pruebas de endpoints REST.
- Pruebas de seguridad.
- Pruebas de concurrencia.
- Pruebas de rollback.
- Pruebas de idempotencia.
- Pruebas de Spring Batch.
- Colección Postman.
- Auditoría SQL.

---

## 4. Tecnologías

| Tecnología | Versión | Propósito |
|---|---|---|
| Java | 8 | Lenguaje de programación |
| Spring Boot | 2.7.18 | Framework principal |
| Spring MVC | 5.3.x | Servicios REST |
| Spring Data JPA | 2.7.x | Acceso a datos |
| Hibernate | 5.6.x | ORM |
| Bean Validation | javax.validation | Validación de datos |
| Spring Security | 5.7.x | Seguridad |
| Spring Batch | 4.3.x | Procesamiento masivo |
| MySQL | 8.0 | Base de datos |
| Maven | 3.9.16 | Dependencias y compilación |
| Docker | Desktop | Contenedores |
| JUnit | 5 | Pruebas automatizadas |
| Mockito | Gestionada por Spring Boot | Simulación de dependencias |
| MockMvc | Gestionada por Spring Boot | Pruebas REST |
| Postman | 12.37.1 | Pruebas manuales de API |
| Git | 2.x | Control de versiones |
| GitHub | — | Repositorio remoto |
| IntelliJ IDEA | 2026.2 | Entorno de desarrollo |
| MySQL Workbench | — | Administración de base de datos |

### Tecnologías contempladas para próximas etapas

| Tecnología | Propósito | Estado |
|---|---|---|
| Open Cells | Arquitectura frontend | Pendiente |
| Lit | Componentes web | Pendiente |
| JavaScript | Lógica frontend | Pendiente |
| HTML5 | Estructura visual | Pendiente |
| CSS3 | Diseño y estilos | Pendiente |
| Web Components | Componentes reutilizables | Pendiente |
| Node.js | Entorno de herramientas frontend | Pendiente |
| npm | Gestión de dependencias frontend | Pendiente |
| JaCoCo | Cobertura de código | Pendiente |
| SonarQube | Calidad de código | Pendiente |
| Jenkins | Integración continua | Pendiente |

---

## 5. Arquitectura

El proyecto utiliza una arquitectura por capas para separar responsabilidades y facilitar el mantenimiento.

```mermaid
flowchart TD
    A[Cliente REST / Postman] --> B[Spring Security]
    B --> C[Controller]
    C --> D[DTO y validaciones]
    D --> E[Service / Coordinator]
    E --> F[Repository]
    E --> G[Conector bancario simulado]
    F --> H[(MySQL)]
    I[Spring Batch] --> E
```

### Controller

Recibe solicitudes HTTP, valida los datos de entrada y devuelve respuestas al cliente.

Anotaciones principales:

- `@RestController`
- `@RequestMapping`
- `@GetMapping`
- `@PostMapping`
- `@RequestBody`
- `@PathVariable`
- `@Valid`

### Service

Contiene las reglas de negocio de la aplicación.

Responsabilidades:

- Validar operaciones.
- Consultar cuentas.
- Verificar saldos.
- Procesar transferencias.
- Administrar transacciones.
- Convertir entidades a DTO.

### Coordinator

Coordina la ejecución de transferencias y la recuperación de operaciones concurrentes que utilizan la misma clave de idempotencia.

Permite consultar una transferencia existente después de que una transacción fallida haya terminado.

### Repository

Administra el acceso a la base de datos mediante Spring Data JPA.

Responsabilidades:

- Consultar registros.
- Persistir entidades.
- Ejecutar consultas personalizadas.
- Aplicar bloqueos de registros.

### Entity

Representa las tablas y relaciones de la base de datos mediante JPA.

### DTO

Data Transfer Object.

Permite separar la información recibida o enviada por la API de las entidades persistidas en la base de datos.

### Exception Handler

Centraliza el manejo de excepciones y permite devolver códigos HTTP adecuados.

### Integration

Define el contrato y la implementación simulada de comunicación con un sistema bancario externo.

### Batch

Administra la lectura, procesamiento y escritura de operaciones masivas.

---

## 6. Estructura del proyecto

Estructura funcional simplificada:

```text
transferencias-bancarias-springboot/
│
├── postman/
│   └── transferencias-bancarias.postman_collection.json
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/bancaria/
│   │   │       ├── batch/
│   │   │       ├── config/
│   │   │       ├── controller/
│   │   │       ├── dto/
│   │   │       ├── entity/
│   │   │       ├── exception/
│   │   │       ├── integration/
│   │   │       ├── repository/
│   │   │       └── service/
│   │   │
│   │   └── resources/
│   │       ├── batch/
│   │       │   └── transferencias.csv
│   │       ├── application.properties
│   │       └── application-dev.properties
│   │
│   └── test/
│       ├── java/
│       │   └── com/bancaria/
│       └── resources/
│           └── application-test.properties
│
├── .gitignore
├── pom.xml
└── README.md
```

### Componentes principales

| Componente | Responsabilidad |
|---|---|
| Cuenta | Representar una cuenta bancaria |
| Transferencia | Representar una operación bancaria |
| CuentaRequest | Recibir datos para crear cuentas |
| CuentaResponse | Devolver información de cuentas |
| TransferenciaRequest | Recibir datos de una transferencia |
| TransferenciaResponse | Devolver información de transferencias |
| CuentaController | Exponer endpoints de cuentas |
| TransferenciaController | Exponer endpoints de transferencias |
| CuentaService | Administrar cuentas |
| TransferenciaService | Procesar transferencias |
| TransferenciaCoordinator | Coordinar operaciones e idempotencia |
| IdempotenciaService | Consultar operaciones existentes |
| CuentaRepository | Acceder a cuentas |
| TransferenciaRepository | Acceder a transferencias |
| SecurityConfig | Configurar autenticación y autorización |
| GlobalExceptionHandler | Manejar excepciones |
| ConectorBancario | Definir contrato de integración |
| ConectorBancarioSimulado | Simular respuestas bancarias |
| TransferenciaCsv | Representar registros CSV |
| TransferenciaReader | Leer registros |
| TransferenciaProcessor | Validar y transformar registros |
| TransferenciaWriter | Procesar y persistir operaciones |
| BatchController | Exponer ejecución de lotes |

---

## 7. Modelo de datos

### Diagrama entidad-relación

```mermaid
erDiagram
    CUENTAS ||--o{ TRANSFERENCIAS : origen
    CUENTAS ||--o{ TRANSFERENCIAS : destino

    CUENTAS {
        BIGINT id PK
        VARCHAR numero_cuenta UK
        VARCHAR titular
        DECIMAL saldo
    }

    TRANSFERENCIAS {
        BIGINT id PK
        BIGINT cuenta_origen_id FK
        BIGINT cuenta_destino_id FK
        DECIMAL importe
        DATETIME fecha
        VARCHAR estado
        VARCHAR clave_idempotencia UK
        VARCHAR descripcion
    }
```

### Tabla cuentas

| Campo | Tipo | Descripción |
|---|---|---|
| id | BIGINT | Identificador principal |
| numero_cuenta | VARCHAR | Número de cuenta único |
| titular | VARCHAR | Titular de la cuenta |
| saldo | DECIMAL(15,2) | Saldo disponible |

### Tabla transferencias

| Campo | Tipo | Descripción |
|---|---|---|
| id | BIGINT | Identificador principal |
| cuenta_origen_id | BIGINT | Cuenta que envía dinero |
| cuenta_destino_id | BIGINT | Cuenta que recibe dinero |
| importe | DECIMAL(15,2) | Cantidad transferida |
| fecha | DATETIME(6) | Fecha de la operación |
| estado | VARCHAR(20) | Estado de la transferencia |
| clave_idempotencia | VARCHAR(100) | Identificador único de operación |
| descripcion | VARCHAR(255) | Descripción de la operación |

### Relaciones

Una cuenta puede participar en múltiples transferencias como origen o destino.

Cada transferencia se relaciona con dos cuentas mediante claves foráneas.

### Manejo de cantidades monetarias

Se utiliza:

```java
BigDecimal
```

En lugar de:

```java
double
float
```

Esto permite trabajar con cantidades decimales de manera precisa y evitar errores de representación de punto flotante.

Ejemplo:

```java
BigDecimal saldo = new BigDecimal("1000.00");
BigDecimal importe = new BigDecimal("100.00");

BigDecimal nuevoSaldo = saldo.subtract(importe);
```

Resultado:

```text
900.00
```

---

## 8. Instalación y configuración

### 8.1. Requisitos

- Java JDK 8.
- Apache Maven.
- Git.
- Docker Desktop.
- IntelliJ IDEA.
- MySQL Workbench.
- Postman.

### 8.2. Recursos oficiales

- Java: https://adoptium.net/
- Maven: https://maven.apache.org/download.cgi
- Git: https://git-scm.com/
- Docker: https://www.docker.com/products/docker-desktop/
- IntelliJ IDEA: https://www.jetbrains.com/idea/
- MySQL Workbench: https://dev.mysql.com/downloads/workbench/
- Postman: https://www.postman.com/downloads/

### 8.3. Verificar herramientas

Desde PowerShell:

```powershell
java -version
mvn -version
git --version
docker --version
```

Java y Maven deben estar configurados para utilizar JDK 8.

Ejemplo de configuración local:

```powershell
$env:JAVA_HOME = "C:\Program Files\Eclipse Adoptium\jdk-8.0.512.9-hotspot"

$env:MAVEN_HOME = "D:\Desarrollo\Herramientas\apache-maven-3.9.16"

$env:Path = "$env:JAVA_HOME\bin;$env:MAVEN_HOME\bin;$env:Path"

mvn -version
```

Las rutas deben adaptarse a cada equipo.

### 8.4. Clonar repositorio

```bash
git clone https://github.com/Carolineng1821/transferencias-bancarias-springboot.git
```

Ingresar al proyecto:

```bash
cd transferencias-bancarias-springboot
```

Abrir el proyecto en IntelliJ IDEA mediante el archivo `pom.xml`.

### 8.5. Descargar dependencias

```bash
mvn dependency:resolve
```

### 8.6. Configurar MySQL con Docker

Iniciar Docker Desktop.

Configurar las variables necesarias para crear el contenedor.

```powershell
$env:MYSQL_ROOT_PASSWORD = Read-Host "Contraseña root de MySQL" -MaskInput

$env:DB_PASSWORD = Read-Host "Contraseña del usuario de aplicación" -MaskInput
```

Crear el contenedor únicamente si todavía no existe:

```powershell
docker run --name transferencias-mysql `
    -p 127.0.0.1:3307:3306 `
    -e "MYSQL_ROOT_PASSWORD=$env:MYSQL_ROOT_PASSWORD" `
    -e "MYSQL_DATABASE=transferencias_bancarias" `
    -e "MYSQL_USER=transferencias_app" `
    -e "MYSQL_PASSWORD=$env:DB_PASSWORD" `
    -v transferencias-mysql-data:/var/lib/mysql `
    -d mysql:8.0
```

Verificar:

```powershell
docker ps
```

Consultar logs:

```powershell
docker logs --tail 30 transferencias-mysql
```

Esperar a que MySQL indique que está listo para recibir conexiones.

Si el contenedor ya existe:

```powershell
docker start transferencias-mysql
```

Las variables de inicialización de MySQL no cambian automáticamente las contraseñas de una base de datos previamente inicializada.

### 8.7. Conexión mediante MySQL Workbench

| Parámetro | Valor |
|---|---|
| Hostname | localhost |
| Port | 3307 |
| Username | transferencias_app |
| Password | Contraseña configurada |
| Default Schema | transferencias_bancarias |

### 8.8. Base de datos de pruebas

Ingresar a MySQL con un usuario administrador:

```powershell
docker exec -it transferencias-mysql mysql -u root -p
```

Crear el esquema independiente para pruebas:

```sql
CREATE DATABASE IF NOT EXISTS transferencias_bancarias_test;

GRANT ALL PRIVILEGES
ON transferencias_bancarias_test.*
TO 'transferencias_app'@'%';
```

Verificar:

```sql
SHOW DATABASES;
```

Bases de datos utilizadas:

| Base de datos | Propósito |
|---|---|
| transferencias_bancarias | Desarrollo |
| transferencias_bancarias_test | Pruebas automatizadas |

La separación evita que las pruebas eliminen o modifiquen información del ambiente de desarrollo.

### 8.9. Variables de entorno

Configurar las credenciales en PowerShell:

```powershell
$env:DB_PASSWORD = Read-Host "Contraseña MySQL" -MaskInput

$env:BANK_USER_PASSWORD = Read-Host "Contraseña usuario API" -MaskInput

$env:BANK_ADMIN_PASSWORD = Read-Host "Contraseña administrador API" -MaskInput
```

No almacenar contraseñas reales en GitHub.

Si la versión de PowerShell no admite `-MaskInput`, utilizar un mecanismo seguro compatible con el entorno.

### 8.10. Configuración general

Archivo:

```text
src/main/resources/application.properties
```

```properties
spring.application.name=transferencias-bancarias

spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

spring.jpa.open-in-view=false
spring.jpa.properties.hibernate.format_sql=true

server.port=8081

spring.batch.job.enabled=false
spring.batch.jdbc.initialize-schema=never
```

### 8.11. Perfil de desarrollo

Archivo:

```text
src/main/resources/application-dev.properties
```

```properties
spring.datasource.url=jdbc:mysql://localhost:3307/transferencias_bancarias
spring.datasource.username=transferencias_app
spring.datasource.password=${DB_PASSWORD}

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

spring.batch.jdbc.initialize-schema=always

server.address=127.0.0.1

bank.security.user-password=${BANK_USER_PASSWORD}
bank.security.admin-password=${BANK_ADMIN_PASSWORD}

bank.integration.scenario=NORMAL
```

### 8.12. Perfil de pruebas

Archivo:

```text
src/test/resources/application-test.properties
```

Configuración de referencia:

```properties
spring.datasource.url=jdbc:mysql://localhost:3307/transferencias_bancarias_test
spring.datasource.username=transferencias_app
spring.datasource.password=${DB_PASSWORD}

spring.jpa.hibernate.ddl-auto=create-drop
spring.jpa.show-sql=false

spring.batch.job.enabled=false
spring.batch.jdbc.initialize-schema=always

server.port=0

bank.security.user-password=usuario-test-123
bank.security.admin-password=admin-test-123

bank.integration.scenario=NORMAL
```

Las credenciales de seguridad de este perfil son exclusivamente valores de prueba.

**Advertencia:** `create-drop` crea y elimina tablas durante el ciclo de vida de las pruebas. Nunca debe utilizarse sobre una base de datos con información que deba conservarse.

---

## 9. Ejecución del proyecto

### 9.1. Iniciar Docker

```powershell
docker start transferencias-mysql
```

Verificar:

```powershell
docker ps
```

### 9.2. Ejecutar Spring Boot

Después de configurar las variables de entorno:

```powershell
mvn spring-boot:run "-Dspring-boot.run.profiles=dev"
```

URL base:

```text
http://localhost:8081
```

### 9.3. Compilar proyecto

```bash
mvn clean compile
```

### 9.4. Generar paquete

```bash
mvn clean package
```

### 9.5. Detener aplicación

Presionar:

```text
Ctrl + C
```

### 9.6. Detener MySQL

Cuando ya no se necesite:

```powershell
docker stop transferencias-mysql
```

---

## 10. API REST

### Endpoints disponibles

| Método | Endpoint | Descripción | Rol |
|---|---|---|---|
| GET | /cuentas | Listar cuentas | USER / ADMIN |
| GET | /cuentas/{id} | Consultar cuenta | USER / ADMIN |
| POST | /cuentas | Crear cuenta | ADMIN |
| GET | /transferencias | Listar transferencias | USER / ADMIN |
| GET | /transferencias/{id} | Consultar transferencia | USER / ADMIN |
| POST | /transferencias | Procesar transferencia | USER / ADMIN |
| POST | /batch/transferencias/ejecutar | Ejecutar lote | ADMIN |

### 10.1. Crear cuenta

```http
POST /cuentas
Content-Type: application/json
```

Autenticación: administrador.

Body:

```json
{
  "numeroCuenta": "1000000092",
  "titular": "Cuenta de ejemplo"
}
```

Respuesta de ejemplo:

```json
{
  "id": 6,
  "numeroCuenta": "1000000092",
  "titular": "Cuenta de ejemplo",
  "saldo": 0.00
}
```

Código HTTP:

```text
201 Created
```

La respuesta incluye un encabezado `Location` con la ubicación del recurso creado.

El saldo inicial es administrado por el backend y se establece en cero.

### 10.2. Listar cuentas

```http
GET /cuentas
```

Respuesta de ejemplo:

```json
[
  {
    "id": 1,
    "numeroCuenta": "1000000001",
    "titular": "Cuenta origen",
    "saldo": 1000.00
  },
  {
    "id": 2,
    "numeroCuenta": "1000000002",
    "titular": "Cuenta destino",
    "saldo": 500.00
  }
]
```

Código HTTP:

```text
200 OK
```

### 10.3. Consultar cuenta

```http
GET /cuentas/1
```

Resultados posibles:

- `200 OK`
- `404 Not Found`

### 10.4. Realizar transferencia

```http
POST /transferencias
Content-Type: application/json
```

Body:

```json
{
  "cuentaOrigenId": 1,
  "cuentaDestinoId": 2,
  "importe": 100.00,
  "claveIdempotencia": "TRF-EJEMPLO-001",
  "descripcion": "Transferencia de ejemplo"
}
```

Respuesta ilustrativa:

```json
{
  "id": 12,
  "cuentaOrigenId": 1,
  "cuentaDestinoId": 2,
  "importe": 100.00,
  "estado": "PROCESADA",
  "claveIdempotencia": "TRF-EJEMPLO-001",
  "descripcion": "Transferencia de ejemplo"
}
```

Los identificadores, fechas y demás valores de respuesta dependen de los registros existentes.

Código HTTP para una operación nueva:

```text
201 Created
```

Si se repite una operación con la misma clave y los mismos datos:

```text
200 OK
```

### 10.5. Listar transferencias

```http
GET /transferencias
```

Código HTTP:

```text
200 OK
```

### 10.6. Consultar transferencia

```http
GET /transferencias/12
```

Resultados posibles:

- `200 OK`
- `404 Not Found`

---

## 11. Reglas de negocio

### Cuentas

- El número de cuenta es obligatorio.
- El número de cuenta admite hasta 20 caracteres.
- El número de cuenta debe ser único.
- El titular es obligatorio.
- El titular admite hasta 100 caracteres.
- Las cuentas nuevas se registran con saldo cero.
- Solamente los administradores pueden registrar cuentas.

### Transferencias

- La cuenta de origen debe existir.
- La cuenta de destino debe existir.
- Ambas cuentas deben ser diferentes.
- El importe debe ser mayor a cero.
- El importe admite hasta dos decimales.
- La cuenta de origen debe contar con saldo suficiente.
- La clave de idempotencia es obligatoria.
- La clave de idempotencia admite hasta 100 caracteres.
- La descripción admite hasta 255 caracteres.
- La operación debe ser autorizada por el conector bancario simulado.
- Una transferencia válida modifica ambos saldos.
- Una transferencia rechazada no debe modificar los saldos.
- No deben registrarse operaciones duplicadas.

### Ejemplo de transferencia

Antes:

| Cuenta | Saldo |
|---|---:|
| Origen | 1000.00 |
| Destino | 500.00 |
| Total | 1500.00 |

Transferencia:

```text
100.00
```

Después:

| Cuenta | Saldo |
|---|---:|
| Origen | 900.00 |
| Destino | 600.00 |
| Total | 1500.00 |

El saldo total se conserva.

---

## 12. Transacciones y rollback

Las transferencias se ejecutan dentro de una transacción administrada por Spring.

```java
@Transactional
```

Esto permite que las operaciones relacionadas se ejecuten como una unidad de trabajo.

```mermaid
flowchart TD
    A[Iniciar transferencia] --> B[Validar datos]
    B --> C[Consultar y bloquear cuentas]
    C --> D[Validar saldo]
    D --> E[Validar conector bancario]
    E --> F[Descontar saldo origen]
    F --> G[Aumentar saldo destino]
    G --> H[Guardar transferencia]
    H --> I{Resultado}
    I -->|Correcto| J[Commit]
    I -->|Error| K[Rollback]
```

### Commit

Confirma los cambios realizados en la base de datos.

### Rollback

Revierte los cambios de una transacción cuando ocurre una excepción que provoca su cancelación.

Ejemplo:

1. Se descuenta dinero de la cuenta origen.
2. Se incrementa el saldo de la cuenta destino.
3. Ocurre un error al guardar la transferencia.
4. La transacción se revierte.
5. Ambas cuentas conservan sus saldos originales.

### Propiedades ACID

| Propiedad | Significado |
|---|---|
| Atomicidad | La operación se confirma completamente o se revierte |
| Consistencia | Se conservan las reglas de integridad |
| Aislamiento | Se controla la interacción entre transacciones concurrentes |
| Durabilidad | Los cambios confirmados permanecen almacenados |

---

## 13. Control de concurrencia

La concurrencia ocurre cuando varias solicitudes intentan operar simultáneamente sobre los mismos recursos.

Ejemplo:

Una cuenta dispone de 1000.00.

Dos solicitudes intentan transferir 800.00 al mismo tiempo.

Sin un control adecuado, ambas podrían consultar el saldo antes de que alguna lo modifique.

El proyecto utiliza bloqueo pesimista:

```java
@Lock(LockModeType.PESSIMISTIC_WRITE)
```

Consulta de referencia:

```java
@Lock(LockModeType.PESSIMISTIC_WRITE)
@Query("SELECT c FROM Cuenta c WHERE c.id = :id")
Optional<Cuenta> buscarPorIdConBloqueo(
        @Param("id") Long id
);
```

El bloqueo permite que una transacción espere mientras otra modifica el registro.

### Orden de bloqueo

Las cuentas se bloquean siguiendo un orden consistente basado en sus identificadores.

Esto reduce el riesgo de interbloqueos entre operaciones que afectan las mismas cuentas.

### Resultado esperado

| Solicitud | Resultado |
|---|---|
| Primera transferencia de 800.00 | 201 Created |
| Segunda transferencia de 800.00 | 409 Conflict |
| Saldo final de origen | 200.00 |

El proyecto incluye pruebas de concurrencia e integridad de datos.

---

## 14. Idempotencia

La idempotencia permite identificar solicitudes repetidas y evitar que una misma operación se ejecute más de una vez.

Se utiliza:

```json
{
  "claveIdempotencia": "TRF-EJEMPLO-001"
}
```

La base de datos mantiene una restricción única sobre la clave.

### Comportamiento

| Escenario | Resultado |
|---|---|
| Clave nueva y datos válidos | 201 Created |
| Misma clave y mismos datos | 200 OK |
| Misma clave y datos diferentes | 409 Conflict |

### Flujo

```mermaid
flowchart TD
    A[Solicitud de transferencia] --> B{Existe la clave}
    B -->|No| C[Procesar transferencia]
    C --> D[Guardar operación]
    D --> E[201 Created]
    B -->|Sí| F{Coinciden los datos}
    F -->|Sí| G[Devolver operación existente]
    G --> H[200 OK]
    F -->|No| I[409 Conflict]
```

Los datos comparados incluyen:

- Cuenta origen.
- Cuenta destino.
- Importe.
- Descripción.

### Concurrencia e idempotencia

La restricción única de MySQL protege contra inserciones duplicadas.

El coordinador permite recuperar una transferencia existente después de una colisión de integridad, consultando nuevamente la clave fuera de la transacción fallida.

Esto evita volver a descontar dinero cuando una solicitud es reenviada.

---

## 15. Spring Security

La aplicación utiliza autenticación HTTP Basic y autorización basada en roles.

### Usuarios

| Usuario | Rol |
|---|---|
| usuario | USER |
| admin | ADMIN |

Las contraseñas se configuran mediante:

```text
BANK_USER_PASSWORD
BANK_ADMIN_PASSWORD
```

### Permisos

| Operación | USER | ADMIN |
|---|---|---|
| Consultar cuentas | Sí | Sí |
| Crear cuentas | No | Sí |
| Consultar transferencias | Sí | Sí |
| Realizar transferencias | Sí | Sí |
| Ejecutar Spring Batch | No | Sí |

### BCrypt

Las contraseñas se codifican mediante:

```java
BCryptPasswordEncoder
```

BCrypt genera hashes de contraseñas para su comparación durante la autenticación.

### Autenticación

Permite comprobar la identidad del usuario.

### Autorización

Permite comprobar si el usuario tiene permisos para ejecutar una operación.

### Respuestas de seguridad

```text
401 Unauthorized
```

Credenciales ausentes o incorrectas.

```text
403 Forbidden
```

Usuario autenticado sin los permisos necesarios.

### Consideraciones de seguridad

La configuración actual está orientada a desarrollo y pruebas locales.

- Usuarios administrados en memoria.
- Autenticación HTTP Basic.
- Sesiones sin estado.
- CSRF deshabilitado en la configuración actual.
- Restricción de endpoints según roles.
- Credenciales externas al código fuente de desarrollo.

HTTP Basic no cifra las credenciales por sí mismo.

Para un ambiente productivo sería necesario implementar HTTPS, revisar CSRF y CORS, incorporar una estrategia de identidad apropiada, permisos por recurso y una administración segura de secretos.

---

## 16. Integración bancaria simulada

El proyecto incorpora un contrato para simular la comunicación con un sistema bancario externo.

### Contrato

```java
public interface ConectorBancario {

    ValidacionBancariaResponse validar(
            ValidacionBancariaRequest request
    );
}
```

### Implementación

```text
ConectorBancarioSimulado
```

La implementación permite validar operaciones sin depender de un servicio bancario real.

### Datos enviados

- Número de cuenta origen.
- Número de cuenta destino.
- Importe.
- Referencia de operación.

### Datos recibidos

- Indicador de autorización.
- Código de respuesta.
- Mensaje.
- Referencia de operación.

### Flujo

```mermaid
sequenceDiagram
    participant C as Cliente
    participant S as TransferenciaService
    participant B as Conector bancario
    participant D as MySQL

    C->>S: Solicitar transferencia
    S->>D: Consultar y bloquear cuentas
    S->>B: Validar operación
    B-->>S: Respuesta bancaria

    alt Operación autorizada
        S->>D: Actualizar saldos
        S->>D: Guardar transferencia
        S-->>C: 201 Created
    else Operación rechazada
        S-->>C: Respuesta de error
    end
```

### Escenarios simulados

| Escenario | Comportamiento | HTTP |
|---|---|---|
| NORMAL | Validación correcta | 201 |
| Rechazo bancario | Operación no autorizada | 422 |
| TIMEOUT | Tiempo de espera agotado | 504 |
| RESPUESTA_INVALIDA | Respuesta bancaria incorrecta | 502 |
| ERROR_INTEGRACION | Error de comunicación simulado | 502 |

### Configuración

```properties
bank.integration.scenario=NORMAL
```

### Límite simulado

El conector simulado rechaza operaciones superiores a 50,000.00 cuando la solicitud alcanza esta validación.

Este límite es una regla de simulación, no una normativa bancaria real.

La integración actual es local y no realiza conexiones con instituciones financieras externas.

---

## 17. Spring Batch

Spring Batch permite procesar grandes cantidades de registros mediante trabajos organizados en etapas.

### Componentes

| Componente | Función |
|---|---|
| Job | Representa el trabajo completo |
| Step | Representa una etapa del trabajo |
| ItemReader | Lee registros |
| ItemProcessor | Valida y transforma registros |
| ItemWriter | Procesa o persiste registros |
| JobLauncher | Inicia una ejecución |
| JobRepository | Administra metadatos |
| SkipListener | Registra información de elementos omitidos |
| JobParameters | Identifica una ejecución lógica |

### Arquitectura

```mermaid
flowchart LR
    A[Archivo CSV] --> B[ItemReader]
    B --> C[ItemProcessor]
    C --> D[ItemWriter]
    D --> E[TransferenciaCoordinator]
    E --> F[TransferenciaService]
    F --> G[(MySQL)]
    C --> H[SkipListener]
    D --> H
```

### Archivo de entrada

Ubicación:

```text
src/main/resources/batch/transferencias.csv
```

Contenido:

```csv
cuentaOrigenId,cuentaDestinoId,importe,claveIdempotencia,descripcion
1,2,100.00,BATCH-001,Pago de servicios
1,2,50.00,BATCH-002,Pago de internet
2,1,25.00,BATCH-003,Transferencia personal
```

Las cuentas deben existir y disponer del saldo necesario para procesar los registros.

### Reader

Utiliza `FlatFileItemReader` para leer el archivo CSV.

Responsabilidades:

- Leer registros delimitados por comas.
- Omitir el encabezado.
- Interpretar el archivo con UTF-8.
- Convertir registros a objetos `TransferenciaCsv`.

### Processor

Convierte cada registro CSV a un `TransferenciaRequest`.

Aplica las validaciones de Bean Validation antes de enviar la operación al Writer.

### Writer

Utiliza el coordinador de transferencias para reutilizar las reglas de negocio existentes.

Esto evita duplicar la lógica de transferencias entre la API REST y el procesamiento Batch.

### Configuración del Job

```text
transferenciaJob
```

### Configuración del Step

```text
transferenciaStep
```

### Tamaño del chunk

```text
chunk = 1
```

El procesamiento utiliza una unidad de trabajo por registro.

El Writer suspende la transacción del chunk para permitir que el servicio de transferencias administre su propia transacción.

La operación bancaria puede confirmarse antes de actualizar el checkpoint del Batch. Por ello, la idempotencia es necesaria para recuperar ejecuciones sin duplicar operaciones.

### Tolerancia a errores

El Step utiliza procesamiento tolerante a fallos.

```text
skipLimit = 10
```

Entre los errores contemplados para omisión se encuentran:

- Errores de lectura del CSV.
- Errores de validación.
- Cuentas inexistentes.
- Saldo insuficiente.
- Solicitudes inválidas.
- Operaciones rechazadas por el conector.

Los errores técnicos no contemplados para omisión pueden provocar que el Job termine con estado `FAILED`.

### Ejecución de lote

```http
POST /batch/transferencias/ejecutar?lote=LOTE-001
```

Autenticación: administrador.

No requiere Body.

Respuesta de ejemplo:

```json
{
  "ejecucionId": 1,
  "lote": "LOTE-001",
  "job": "transferenciaJob",
  "estado": "COMPLETED",
  "leidos": 3,
  "escritos": 3,
  "omitidos": 0
}
```

Código HTTP:

```text
200 OK
```

### Repetición de lote

Un lote completado no puede ejecutarse nuevamente utilizando los mismos parámetros identificadores.

```http
POST /batch/transferencias/ejecutar?lote=LOTE-001
```

Resultado esperado:

```text
409 Conflict
```

### Nuevo lote con operaciones existentes

Un nuevo identificador de lote puede procesar el mismo archivo CSV.

Las claves de idempotencia permiten recuperar operaciones existentes sin volver a modificar los saldos.

### Recuperación de errores

Cuando un Job termina con estado `FAILED`, puede reiniciarse utilizando los mismos parámetros, siempre que su estado y configuración permitan el reinicio.

La idempotencia evita duplicar las operaciones previamente confirmadas.

### Contadores

| Campo | Significado |
|---|---|
| leidos | Registros leídos correctamente |
| escritos | Elementos procesados por el Writer |
| omitidos | Total de elementos omitidos |

El contador de escritura puede incluir operaciones idempotentes que ya existían en la base de datos.

Los errores de lectura pueden contabilizarse como omisiones sin incrementar el contador de registros leídos correctamente.

Un Job puede terminar con estado `COMPLETED` y contener registros omitidos.

### Tablas de metadatos

Spring Batch utiliza tablas como:

```text
BATCH_JOB_INSTANCE
BATCH_JOB_EXECUTION
BATCH_JOB_EXECUTION_PARAMS
BATCH_JOB_EXECUTION_CONTEXT
BATCH_STEP_EXECUTION
BATCH_STEP_EXECUTION_CONTEXT
```

Estas tablas permiten consultar información sobre las ejecuciones y sus estados.

### Limitaciones actuales

- Archivo CSV de entrada fijo.
- Ejecución local y síncrona.
- Reader no diseñado para procesamiento paralelo.
- Errores omitidos registrados mediante logs.
- No existe todavía una tabla de registros rechazados.
- No se implementa coordinación distribuida entre múltiples instancias.

---

## 18. Manejo de errores

La aplicación utiliza un manejador global de excepciones:

```java
@RestControllerAdvice
```

Esto permite centralizar las respuestas de error.

### Códigos HTTP

| Código | Significado | Ejemplo |
|---|---|---|
| 200 | OK | Consulta o transferencia idempotente |
| 201 | Created | Cuenta o transferencia creada |
| 400 | Bad Request | Datos inválidos |
| 401 | Unauthorized | Credenciales incorrectas |
| 403 | Forbidden | Permisos insuficientes |
| 404 | Not Found | Recurso inexistente |
| 409 | Conflict | Saldo insuficiente o clave duplicada |
| 422 | Unprocessable Entity | Operación bancaria rechazada |
| 500 | Internal Server Error | Error técnico interno |
| 502 | Bad Gateway | Error de integración |
| 504 | Gateway Timeout | Tiempo de espera agotado |

### Excepciones de negocio

- RecursoNoEncontradoException.
- SaldoInsuficienteException.
- SolicitudInvalidaException.
- OperacionBancariaRechazadaException.
- IntegracionBancariaException.
- ConectorTimeoutException.
- RespuestaBancariaInvalidaException.

### Ejemplo de respuesta

```json
{
  "mensaje": "El lote no puede ejecutarse en su estado actual"
}
```

La estructura exacta de respuesta depende del tipo de error y del componente que lo genera.

### Validaciones DTO

Se utilizan anotaciones de Bean Validation como:

```java
@NotNull
@NotBlank
@Size
@DecimalMin
@Digits
```

Ejemplo de validaciones de longitud:

```java
@Size(max = 100, message = "Máximo 100 caracteres")
private String claveIdempotencia;

@Size(max = 255, message = "Máximo 255 caracteres")
private String descripcion;
```

Estas validaciones mantienen la longitud de los datos de entrada alineada con las restricciones de MySQL.

---

## 19. Pruebas automatizadas

El proyecto utiliza JUnit, Mockito, Spring Boot Test, MockMvc, Spring Security Test y Spring Batch Test.

### Pruebas unitarias

Permiten validar componentes individuales y reglas específicas de negocio.

### Pruebas de integración

Permiten comprobar la interacción entre componentes, Spring y MySQL.

### Pruebas REST

Utilizan MockMvc para ejecutar solicitudes HTTP simuladas sobre el contexto de Spring.

Validan:

- Códigos HTTP.
- Respuestas JSON.
- Encabezados.
- Autenticación.
- Autorización.
- Reglas de negocio.
- Persistencia de información.

### Distribución de pruebas

| Categoría | Cantidad |
|---|---:|
| Spring Batch | 25 |
| Integración bancaria | 10 |
| Spring Security REST | 8 |
| Transferencias, concurrencia e integridad | 13 |
| REST de cuentas | 7 |
| REST de transferencias | 14 |
| **Total** | **77** |

### Pruebas REST de cuentas

- Creación correcta de cuenta.
- Rechazo de cuenta duplicada.
- Consulta de cuenta existente.
- Consulta de cuenta inexistente.
- Rechazo de número de cuenta vacío.
- Rechazo de titular vacío.
- Rechazo de número de cuenta demasiado largo.

### Pruebas REST de transferencias

- Importe negativo.
- Importe cero.
- Importe con más de dos decimales.
- Transferencia hacia la misma cuenta.
- Cuenta destino inexistente.
- Saldo insuficiente.
- Clave de idempotencia vacía.
- Cuenta origen nula.
- Misma clave con importe diferente.
- Transferencia del saldo completo.
- Transferencia del importe mínimo.
- Consulta de transferencia inexistente.
- Clave de idempotencia demasiado larga.
- Descripción demasiado larga.

### Pruebas de Spring Batch

Incluyen:

- Lectura del CSV.
- Transformación de registros.
- Validación de datos.
- Escritura de operaciones.
- Autorización del administrador.
- Rechazo de solicitudes sin permisos.
- Procesamiento correcto de lotes.
- Prevención de duplicados.
- Repetición de lotes completados.
- Omisión de errores de lectura.
- Omisión de errores de validación.
- Omisión de operaciones rechazadas.
- Recuperación de lotes fallidos.

### Ejecutar todas las pruebas

Iniciar Docker Desktop y MySQL.

Configurar `DB_PASSWORD`.

Confirmar que el perfil de pruebas utiliza:

```text
transferencias_bancarias_test
```

Ejecutar:

```powershell
mvn clean test
```

### Resultado de la última regresión

Fecha: 3 de diciembre de 2026.

```text
[INFO] Results:
[INFO]
[INFO] Tests run: 77, Failures: 0, Errors: 0, Skipped: 0
[INFO]
[INFO] BUILD SUCCESS
[INFO] Total time: 41.352 s
```

| Indicador | Resultado |
|---|---:|
| Pruebas ejecutadas | 77 |
| Pruebas aprobadas | 77 |
| Fallos | 0 |
| Errores | 0 |
| Omitidas | 0 |
| Porcentaje de aprobación | 100% |

El porcentaje de aprobación no representa cobertura de código.

La medición de cobertura mediante JaCoCo se contempla para una etapa posterior.

### Ejecutar una clase específica

```powershell
mvn "-Dtest=CuentaControllerIntegrationTest" test
```

```powershell
mvn "-Dtest=TransferenciaControllerIntegrationTest" test
```

```powershell
mvn "-Dtest=TransferenciaBatchIntegrationTest" test
```

### Reportes

Maven Surefire genera reportes en:

```text
target/surefire-reports/
```

---

## 20. Pruebas con Postman

El proyecto incluye una colección Postman para ejecutar pruebas manuales de los endpoints.

### Archivo

```text
postman/transferencias-bancarias.postman_collection.json
```

### Estructura

```text
Transferencias Bancarias API
│
├── 01. Cuentas
│   ├── GET Listar cuentas
│   ├── GET Consultar cuenta por ID
│   └── POST Crear cuenta
│
├── 02. Transferencias
│   ├── GET Listar transferencias
│   ├── GET Consultar transferencia por ID
│   ├── POST Realizar transferencia
│   └── POST Repetir transferencia
│
├── 03. Validaciones
│   ├── POST Importe negativo
│   ├── POST Saldo insuficiente
│   ├── POST Misma cuenta
│   ├── POST Cuenta inexistente
│   ├── POST Clave duplicada con otros datos
│   ├── POST Clave demasiado larga
│   └── POST Descripción demasiado larga
│
├── 04. Seguridad
│   ├── GET Sin autenticación
│   ├── GET Credenciales incorrectas
│   └── POST Usuario sin permisos
│
└── 05. Spring Batch
    ├── POST Ejecutar lote
    ├── POST Repetir lote
    └── POST Ejecutar lote sin permisos
```

### Importar colección

1. Abrir Postman.
2. Seleccionar Import.
3. Seleccionar el archivo JSON de la colección.
4. Crear un entorno local.
5. Configurar las variables.
6. Seleccionar el entorno.
7. Iniciar MySQL y Spring Boot.
8. Ejecutar las solicitudes.

### Variables de entorno

| Variable | Valor |
|---|---|
| baseUrl | http://localhost:8081 |
| userUsername | usuario |
| userPassword | Contraseña local |
| adminUsername | admin |
| adminPassword | Contraseña local |
| lote | Identificador de lote de prueba |

### Autenticación

Seleccionar:

```text
Authorization > Basic Auth
```

Usuario normal:

```text
Username: {{userUsername}}
Password: {{userPassword}}
```

Administrador:

```text
Username: {{adminUsername}}
Password: {{adminPassword}}
```

Las solicitudes pueden heredar la autenticación de la colección o definir una autenticación propia.

No guardar contraseñas reales en la colección exportada.

### Resultados

| Carpeta | Solicitud | HTTP | Estado |
|---|---|---:|---|
| Cuentas | Listar cuentas | 200 | Aprobada |
| Cuentas | Consultar cuenta | 200 | Aprobada |
| Cuentas | Crear cuenta | 201 | Aprobada |
| Transferencias | Listar transferencias | 200 | Aprobada |
| Transferencias | Consultar transferencia | 200 | Aprobada |
| Transferencias | Realizar transferencia | 201 | Aprobada |
| Transferencias | Repetir transferencia | 200 | Aprobada |
| Validaciones | Importe negativo | 400 | Aprobada |
| Validaciones | Saldo insuficiente | 409 | Aprobada |
| Validaciones | Misma cuenta | 400 | Aprobada |
| Validaciones | Cuenta inexistente | 404 | Aprobada |
| Validaciones | Clave duplicada | 409 | Aprobada |
| Validaciones | Clave demasiado larga | 400 | Aprobada |
| Validaciones | Descripción demasiado larga | 400 | Aprobada |
| Seguridad | Sin autenticación | 401 | Aprobada |
| Seguridad | Credenciales incorrectas | 401 | Aprobada |
| Seguridad | Usuario sin permisos | 403 | Aprobada |
| Spring Batch | Ejecutar lote | 200 | Aprobada |
| Spring Batch | Repetir lote | 409 | Aprobada |
| Spring Batch | Ejecutar lote sin permisos | 403 | Aprobada |

Resultado de la ejecución manual del 3 de diciembre de 2026:

```text
20/20 solicitudes aprobadas.
```

### Consideraciones para repetir las pruebas

Las solicitudes de creación y transferencia modifican información de desarrollo.

Para una nueva ejecución independiente:

- Utilizar un número de cuenta nuevo.
- Utilizar una clave de idempotencia nueva.
- Conservar la misma clave entre las pruebas de repetición y conflicto.
- Utilizar un identificador de lote nuevo.
- Confirmar la existencia de las cuentas.
- Confirmar que existe saldo suficiente.
- Ajustar los identificadores de consulta según los datos existentes.

No se garantiza que la colección pueda repetirse indefinidamente sin preparar sus datos.

---

## 21. Consultas y auditoría SQL

### Seleccionar base de datos

```sql
USE transferencias_bancarias;
```

### Consultar cuentas

```sql
SELECT *
FROM cuentas
ORDER BY id;
```

### Consultar transferencias

```sql
SELECT *
FROM transferencias
ORDER BY fecha DESC;
```

### Consultar estructura

```sql
DESCRIBE cuentas;

DESCRIBE transferencias;
```

### Consultar transferencias con titulares

```sql
SELECT
    t.id,
    origen.titular AS cuenta_origen,
    destino.titular AS cuenta_destino,
    t.importe,
    t.estado,
    t.fecha,
    t.clave_idempotencia
FROM transferencias t
INNER JOIN cuentas origen
    ON t.cuenta_origen_id = origen.id
INNER JOIN cuentas destino
    ON t.cuenta_destino_id = destino.id
ORDER BY t.fecha DESC;
```

### Agrupar transferencias por cuenta origen

```sql
SELECT
    c.id,
    c.titular,
    COUNT(t.id) AS total_transferencias,
    COALESCE(SUM(t.importe), 0) AS total_enviado
FROM cuentas c
LEFT JOIN transferencias t
    ON c.id = t.cuenta_origen_id
GROUP BY c.id, c.titular
ORDER BY total_enviado DESC;
```

### Consultar saldo total

```sql
SELECT
    COUNT(*) AS total_cuentas,
    SUM(saldo) AS saldo_total
FROM cuentas;
```

### Consultar metadatos de Spring Batch

```sql
SELECT
    j.JOB_EXECUTION_ID,
    j.STATUS,
    s.STEP_NAME,
    s.READ_COUNT,
    s.WRITE_COUNT,
    s.READ_SKIP_COUNT,
    s.PROCESS_SKIP_COUNT,
    s.WRITE_SKIP_COUNT
FROM BATCH_JOB_EXECUTION j
INNER JOIN BATCH_STEP_EXECUTION s
    ON j.JOB_EXECUTION_ID = s.JOB_EXECUTION_ID
ORDER BY j.JOB_EXECUTION_ID DESC;
```

### Auditoría de integridad

```sql
SELECT 'Claves duplicadas' AS validacion,
       COUNT(*) AS errores
FROM (
    SELECT clave_idempotencia
    FROM transferencias
    GROUP BY clave_idempotencia
    HAVING COUNT(*) > 1
) duplicadas

UNION ALL

SELECT 'Saldos negativos', COUNT(*)
FROM cuentas
WHERE saldo < 0

UNION ALL

SELECT 'Transferencias invalidas', COUNT(*)
FROM transferencias
WHERE importe <= 0
   OR cuenta_origen_id = cuenta_destino_id

UNION ALL

SELECT 'Transferencias huerfanas', COUNT(*)
FROM transferencias t
LEFT JOIN cuentas o
    ON t.cuenta_origen_id = o.id
LEFT JOIN cuentas d
    ON t.cuenta_destino_id = d.id
WHERE o.id IS NULL OR d.id IS NULL;
```

### Resultado de auditoría

Fecha: 3 de diciembre de 2026.

| Validación | Errores |
|---|---:|
| Claves duplicadas | 0 |
| Saldos negativos | 0 |
| Transferencias inválidas | 0 |
| Transferencias huérfanas | 0 |

### Conservación de saldo

| Indicador | Antes de Postman | Después de Postman |
|---|---:|---:|
| Total de cuentas | 5 | 6 |
| Saldo total | 7000.00 | 7000.00 |

Se verificó que la creación de una cuenta adicional y las transferencias ejecutadas no modificaron el saldo agregado del sistema.

Estas consultas comprueban las condiciones específicas indicadas, no constituyen una auditoría bancaria completa.

### Resumen de comprobaciones

| Tipo | Aprobadas | Total |
|---|---:|---:|
| Pruebas automatizadas | 77 | 77 |
| Solicitudes Postman | 20 | 20 |
| Validaciones SQL | 4 | 4 |
| **Total** | **101** | **101** |

Algunos escenarios se comprueban mediante más de un mecanismo.

---

## 22. Buenas prácticas

### Programación orientada a objetos

- Encapsulamiento.
- Abstracción.
- Polimorfismo.
- Uso de interfaces.
- Separación de responsabilidades.

### Principios de diseño

- Arquitectura por capas.
- Inyección de dependencias mediante constructor.
- Separación de entidades y DTO.
- Reutilización de lógica de negocio.
- Manejo centralizado de excepciones.
- Configuración mediante perfiles.
- Uso de contratos de integración.

### Base de datos

- Uso de claves primarias.
- Uso de claves foráneas.
- Restricciones únicas.
- Relaciones entre entidades.
- Tipos decimales para importes.
- Transacciones.
- Bloqueo pesimista.
- Separación de ambientes.
- Consultas de auditoría.

### Seguridad

- Autenticación.
- Autorización por roles.
- BCrypt.
- Validación de entradas.
- Restricción de endpoints.
- Credenciales de desarrollo externas al repositorio.

### Pruebas

- Pruebas unitarias.
- Pruebas de integración.
- Pruebas de regresión.
- Validación de escenarios positivos y negativos.
- Verificación de efectos sobre la base de datos.
- Pruebas de concurrencia.
- Pruebas manuales mediante Postman.

### Control de versiones

- Commits descriptivos.
- Versionado mediante etiquetas.
- Revisión de cambios antes de publicar.
- Exclusión de archivos generados y secretos.

Ejemplos de convenciones:

```text
feat: implementar transferencias bancarias
fix: corregir validaciones de transferencia
test: agregar pruebas de integracion
docs: actualizar documentacion
refactor: mejorar estructura de servicios
```

### Limitaciones generales

El proyecto utiliza Java 8 y Spring Boot 2.7 por objetivos de aprendizaje y compatibilidad con tecnologías existentes.

Para un sistema productivo se requeriría, entre otras mejoras:

- Migrar a versiones con soporte de seguridad vigente.
- Implementar HTTPS.
- Incorporar autenticación e identidad apropiadas.
- Aplicar autorización por cuenta o recurso.
- Administrar secretos mediante mecanismos especializados.
- Incorporar migraciones versionadas de base de datos.
- Revisar la estrategia de integración con servicios externos.
- Implementar monitoreo y auditoría persistente.
- Realizar pruebas de carga y seguridad.
- Medir cobertura y calidad de código.

---

## 23. Solución de problemas

### Maven no reconocido

Error:

```text
mvn is not recognized
```

Verificar:

```powershell
$env:MAVEN_HOME
```

Agregar Maven al PATH:

```powershell
$env:Path = "$env:MAVEN_HOME\bin;$env:Path"
```

### Versión incorrecta de Java

Verificar:

```powershell
java -version
mvn -version
```

Confirmar que Maven utiliza Java 8.

### Contenedor duplicado

Error:

```text
The container name is already in use
```

Consultar contenedores:

```powershell
docker ps -a
```

Si el contenedor ya existe:

```powershell
docker start transferencias-mysql
```

No es necesario crear otro contenedor.

### MySQL no disponible

Verificar:

```powershell
docker ps
```

```powershell
docker logs --tail 30 transferencias-mysql
```

Confirmar que Docker Desktop está iniciado y que MySQL está disponible en el puerto 3307.

### Error de autenticación MySQL

Verificar que `DB_PASSWORD` esté configurada:

```powershell
if ([string]::IsNullOrWhiteSpace($env:DB_PASSWORD)) {
    "DB_PASSWORD NO CONFIGURADA"
} else {
    "DB_PASSWORD CONFIGURADA"
}
```

No imprimir contraseñas en la terminal.

### Failed to load ApplicationContext

Este error puede presentarse cuando Spring no logra inicializar su contexto.

Posibles causas:

- MySQL detenido.
- Docker Desktop detenido.
- Credenciales incorrectas.
- Variables de entorno ausentes.
- Configuración de pruebas incorrecta.

Consultar:

```text
target/surefire-reports/
```

Buscar la causa raíz:

```powershell
Get-ChildItem .\target\surefire-reports\*.txt |
Select-String -Pattern "Caused by:" |
Select-Object -First 15
```

#### Incidencia resuelta

Durante la regresión del 3 de diciembre de 2026 se obtuvieron inicialmente:

```text
Tests run: 77, Failures: 0, Errors: 51, Skipped: 0

BUILD FAILURE
```

Las pruebas de integración no pudieron inicializar el contexto de Spring porque Docker y MySQL no estaban disponibles.

Después de iniciar Docker y ejecutar nuevamente:

```powershell
mvn clean test
```

Resultado:

```text
Tests run: 77, Failures: 0, Errors: 0, Skipped: 0

BUILD SUCCESS
```

No fue necesario modificar la lógica de negocio.

### Postman devuelve 401

Verificar:

- Entorno seleccionado.
- Usuario correcto.
- Contraseña correcta.
- Variables locales configuradas.
- Tipo de autenticación Basic Auth.

### Postman devuelve 403

Verificar los permisos del usuario.

Un usuario con rol USER no puede crear cuentas ni ejecutar Spring Batch.

### Postman hereda credenciales incorrectas

Revisar:

```text
Authorization > Inherit auth from parent
```

Cambiar a Basic Auth en la carpeta o solicitud cuando sea necesario utilizar credenciales diferentes.

### Postman devuelve 409 al repetir pruebas

Verificar:

- Número de cuenta duplicado.
- Clave de idempotencia utilizada anteriormente.
- Datos diferentes para una clave existente.
- Saldo insuficiente.
- Lote previamente completado.

El código 409 puede representar un comportamiento esperado de las reglas de negocio.

---

## 24. Roadmap

### Backend Spring Boot

- [x] TRF-SB-01 — Configuración y arquitectura.
- [x] TRF-SB-02 — Spring Framework y API de cuentas.
- [x] TRF-SB-03 — Transferencias y transacciones.
- [x] TRF-SB-04 — Spring Security e integración simulada.
- [x] TRF-SB-05 — Spring Batch.
- [x] TRF-SB-06 — Pruebas automatizadas, Postman y SQL.

### Frontend Open Cells

- [ ] TRF-FE-01 — Configuración del entorno frontend.
- [ ] TRF-FE-02 — Arquitectura, navegación y canales.
- [ ] TRF-FE-03 — Pantalla de autenticación.
- [ ] TRF-FE-04 — Dashboard y administración de cuentas.
- [ ] TRF-FE-05 — Formulario y confirmación de transferencias.
- [ ] TRF-FE-06 — Historial y detalle de operaciones.
- [ ] TRF-FE-07 — Integración con backend y pruebas.
- [ ] TRF-FE-08 — Diseño responsivo y accesibilidad.

### Calidad de código

- [ ] TRF-SB-08 — Configuración de JaCoCo y SonarQube.
- [ ] Medición de cobertura.
- [ ] Análisis estático.
- [ ] Revisión de vulnerabilidades.
- [ ] Configuración de Quality Gate.
- [ ] Corrección de incidencias.

### Integración continua

- [ ] TRF-SB-09 — Jenkins CI/CD.
- [ ] Configuración de herramientas.
- [ ] Integración con GitHub.
- [ ] Creación de Jenkinsfile.
- [ ] Compilación automatizada.
- [ ] Ejecución de pruebas.
- [ ] Análisis SonarQube.
- [ ] Generación de artefactos.

### Integración y documentación final

- [ ] TRF-SB-07 — Integración final.
- [ ] Pruebas completas frontend y backend.
- [ ] Documentación de arquitectura.
- [ ] Manual de instalación.
- [ ] Manual ilustrado de desarrollo.
- [ ] Glosario técnico.
- [ ] Material de estudio para NotebookLM.
- [ ] Preparación de entrevista técnica.
- [ ] Publicación de versión final.

### Arquitectura objetivo

```mermaid
flowchart TD
    A[Frontend Open Cells] --> B[API REST Spring Boot]
    B --> C[Spring Security]
    C --> D[Servicios de negocio]
    D --> E[(MySQL)]
    D --> F[Integración bancaria simulada]
    G[Spring Batch] --> D
    H[GitHub] --> I[Jenkins]
    I --> J[Compilación y pruebas]
    J --> K[JaCoCo]
    K --> L[SonarQube]
    L --> M[Quality Gate]
    M --> N[Artefacto]
```

Los componentes frontend y CI/CD de este diagrama representan la arquitectura objetivo, no funcionalidades ya terminadas.

---

## 25. Historial de versiones

### v0.6.0 — Pruebas automatizadas, Postman y SQL

Fecha: 3 de diciembre de 2026.

- Incorporación de pruebas REST de cuentas.
- Incorporación de pruebas REST de transferencias.
- Validación de longitud de claves de idempotencia.
- Validación de longitud de descripciones.
- Pruebas de omisión de errores de lectura y validación Batch.
- Creación de colección Postman.
- Verificación de 20 solicitudes HTTP.
- Auditoría de integridad SQL.
- Verificación de conservación de saldos.
- Regresión general exitosa.

Resultados:

```text
77 pruebas automatizadas aprobadas.
20 solicitudes Postman aprobadas.
4 validaciones SQL aprobadas.
0 errores de integridad detectados.
```

### v0.5.0 — Spring Batch

Fecha: 2 de diciembre de 2026.

- Procesamiento masivo mediante CSV.
- Configuración de Job y Step.
- Implementación de Reader, Processor y Writer.
- Tolerancia a errores.
- Control de ejecución de lotes.
- Seguridad para administradores.
- Recuperación de ejecuciones fallidas.
- Idempotencia durante reprocesamientos.
- 55 pruebas automatizadas aprobadas.

### v0.4.0 — Seguridad e integración bancaria

Fecha: 1 de diciembre de 2026.

- Spring Security.
- Autenticación HTTP Basic.
- Roles USER y ADMIN.
- Codificación BCrypt.
- Integración bancaria simulada.
- Manejo de respuestas bancarias.
- Simulación de errores y timeout.
- 31 pruebas automatizadas aprobadas.

### v0.3.0 — Transferencias y transacciones

- Procesamiento de transferencias.
- Validación de saldo.
- Uso de BigDecimal.
- Transacciones.
- Rollback.
- Idempotencia.
- Bloqueo pesimista.
- Pruebas de concurrencia.
- Restricciones de integridad.

### Próximas versiones

Las siguientes versiones incorporarán progresivamente:

- Frontend Open Cells.
- Componentes reutilizables.
- Integración frontend y backend.
- Calidad de código.
- Cobertura.
- Jenkins CI/CD.
- Documentación final.

### Evolución de pruebas

| Versión | Pruebas automatizadas |
|---|---:|
| v0.4.0 | 31 |
| v0.5.0 | 55 |
| v0.6.0 | 77 |

---

## 26. Glosario

| Concepto | Descripción |
|---|---|
| API | Interfaz que permite la comunicación entre aplicaciones |
| REST | Estilo arquitectónico para sistemas distribuidos |
| HTTP | Protocolo de comunicación utilizado por la API |
| JSON | Formato de intercambio de datos |
| Endpoint | Dirección de acceso a una operación de la API |
| Controller | Componente que recibe solicitudes |
| Service | Componente que contiene reglas de negocio |
| Repository | Componente de acceso a datos |
| Entity | Objeto que representa información persistida |
| DTO | Objeto utilizado para transferir datos |
| ORM | Mapeo entre objetos y bases de datos relacionales |
| JPA | Especificación de persistencia Java |
| Hibernate | Implementación de ORM y JPA |
| Inyección de dependencias | Provisión externa de las dependencias de un objeto |
| IoC | Inversión del control de creación y administración de objetos |
| Bean | Objeto administrado por Spring |
| Validación | Comprobación de restricciones de entrada |
| BigDecimal | Tipo Java para operaciones decimales precisas |
| Transacción | Conjunto de operaciones ejecutadas como unidad |
| Commit | Confirmación de cambios |
| Rollback | Reversión de cambios |
| ACID | Propiedades de las transacciones |
| Concurrencia | Ejecución simultánea de operaciones |
| Bloqueo pesimista | Restricción temporal de acceso concurrente a registros |
| Idempotencia | Prevención de efectos adicionales al repetir una operación |
| Autenticación | Comprobación de identidad |
| Autorización | Comprobación de permisos |
| BCrypt | Algoritmo de hash para contraseñas |
| HTTP Basic | Mecanismo de autenticación HTTP |
| Job | Trabajo de procesamiento Batch |
| Step | Etapa de un trabajo Batch |
| Reader | Componente que lee registros |
| Processor | Componente que transforma o valida registros |
| Writer | Componente que procesa o escribe registros |
| Chunk | Grupo de elementos procesados como unidad |
| Skip | Omisión controlada de registros |
| JUnit | Framework de pruebas Java |
| Mockito | Herramienta para simular dependencias |
| MockMvc | Herramienta de pruebas de Spring MVC |
| Regresión | Verificación de funcionalidades después de cambios |
| SQL | Lenguaje de consulta de bases de datos |
| JOIN | Operación para relacionar tablas |
| GROUP BY | Agrupación de registros |
| Docker | Plataforma de contenedores |
| Maven | Herramienta de compilación y dependencias |
| Git | Sistema de control de versiones |
| CI/CD | Prácticas de integración y entrega continua |
| Jenkins | Herramienta de automatización |
| SonarQube | Plataforma de análisis de calidad de código |
| JaCoCo | Herramienta de medición de cobertura Java |
| Quality Gate | Conjunto de condiciones de calidad |
| Web Component | Componente web basado en estándares del navegador |
| Lit | Librería para desarrollar componentes web |
| Open Cells | Tecnología para construir aplicaciones frontend basadas en componentes |

---

## 27. Autoría

**Carolina Neri**

Desarrolladora de software.

Proyecto de portafolio enfocado en desarrollo backend, servicios REST, bases de datos, seguridad, pruebas automatizadas y tecnologías frontend.

### GitHub

https://github.com/Carolineng1821

### LinkedIn

https://www.linkedin.com/in/carolina-neri-497849116

### Repositorio

https://github.com/Carolineng1821/transferencias-bancarias-springboot

---

**Versión:** v0.6.0

**Última actualización:** 3 de diciembre de 2026.

**Estado:** En desarrollo.

**Próxima etapa:** Frontend con Open Cells, Lit, JavaScript y Web Components.
